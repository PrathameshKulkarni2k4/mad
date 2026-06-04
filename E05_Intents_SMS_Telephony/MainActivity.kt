btnCall.setOnClickListener {
    val number = etPhone.text.toString().trim()
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number"))
    startActivity(intent)
}
btnSms.setOnClickListener {
    val number  = etPhone.text.toString().trim()
    val message = etSmsMessage.text.toString()
    val intent  = Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:$number"))
    intent.putExtra("sms_body", message)
    startActivity(intent)
}
