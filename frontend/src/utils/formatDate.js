/**
 * 日期时间格式化工具
 * 统一的时间显示格式，供列表页面等场景复用。
 *
 * 用法：
 *   import { formatDate } from '@/utils/formatDate'
 *   formatDate('2024-01-01T12:00:00')  =>  2024/01/01 12:00
 */

/**
 * 将日期格式化为本地可读字符串（默认精确到分钟）
 * @param {string|Date} dateValue - 日期字符串或 Date 对象
 * @returns {string} 格式化后的字符串，空值返回 '-'
 */
export function formatDate(dateValue) {
  if (!dateValue) return '-'
  const date = dateValue instanceof Date ? dateValue : new Date(dateValue)
  return date.toLocaleString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit'
  })
}

/**
 * 仅格式化日期部分
 */
export function formatDateOnly(dateValue) {
  if (!dateValue) return '-'
  const date = dateValue instanceof Date ? dateValue : new Date(dateValue)
  return date.toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit'
  })
}
