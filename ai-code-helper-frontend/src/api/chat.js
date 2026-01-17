import axios from 'axios'

const API_BASE_URL = 'http://localhost:8124/api'

/**
 * 通过 SSE 方式调用聊天接口
 * @param {number} memoryId - 会话ID
 * @param {string} message - 用户消息
 * @param {Function} onMessage - 接收消息的回调函数
 * @param {Function} onError - 错误回调函数
 * @param {Function} onComplete - 完成回调函数
 */
export function chatStream(memoryId, message, onMessage, onError, onComplete) {
  const eventSource = new EventSource(
    `${API_BASE_URL}/ai/chat?memoryId=${memoryId}&message=${encodeURIComponent(message)}`
  )

  eventSource.onmessage = (event) => {
    if (event.data) {
      onMessage(event.data)
    }
  }

  eventSource.onerror = (error) => {
    // 如果连接状态为CLOSED，说明流正常结束
    if (eventSource.readyState === EventSource.CLOSED) {
      eventSource.close()
      if (onComplete) {
        onComplete()
      }
    } else {
      // 真正的错误
      eventSource.close()
      if (onError) {
        onError(error)
      }
    }
  }

  // 监听结束事件（如果有的话）
  eventSource.addEventListener('end', () => {
    eventSource.close()
    if (onComplete) {
      onComplete()
    }
  })

  return eventSource
}