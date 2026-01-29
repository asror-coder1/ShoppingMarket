package asror_uz;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.ArrayList;
import java.util.List;

public class MyBotService {

//    language --> tillar

    public SendMessage language(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDF0D Iltimos, o‘zingizga qulay tilni tanlang:" + "\uD83D\uDC47");


        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDDFA\uD83C\uDDFF O'zbekcha");
        button.setCallbackData("uzbektiliId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDDFA\uD83C\uDDFF Ўзбекча");
        button.setCallbackData("lotintiliId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDDF7\uD83C\uDDFA Русский");
        button.setCallbackData("rustiliId");
        row.add(button);
        rowList.add(row);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDDEC\uD83C\uDDE7 English");
        button.setCallbackData("englishtiliId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;

    }

//    Telefon raqamni yuborish

    public SendMessage shareContact(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Iltimos telefon raqamingizni yuboring (Namuna: +998999999999) \uD83D\uDCF2");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83D\uDCF2 Mening raqamimni yuborish");
        button.setRequestContact(true);
        row.add(button);
        rowList.add(row);


        replyKeyboardMarkup.setKeyboard(rowList);
        replyKeyboardMarkup.setResizeKeyboard(true);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }

//    Fasllar turiga qarab kiyimlar

    public SendMessage faslKiyim(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83E\uDDE5 Qaysi fasl kiyimlarini ko‘rmoqchisiz?");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83C\uDF38 Bahoriy kiyimlar");
        row.add(button);
        rowList.add(row);

        KeyboardButton button1 = new KeyboardButton();
        button1.setText("☀\uFE0F Yozgi kiyimlar");
        row.add(button1);

        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("\uD83C\uDF42 Kuzgi kiyimlar");
        row1.add(button2);
        rowList.add(row1);


        KeyboardButton button3 = new KeyboardButton();
        button3.setText("❄\uFE0F Qishki kiyimlar");
        row1.add(button3);

        // 5-qator: Admin paneli
        KeyboardRow row2 = new KeyboardRow();
        KeyboardButton button4 = new KeyboardButton();
        button4.setText("🛠️ Admin paneli");
        row2.add(button4);
        rowList.add(row2);

        // 6-qator: Biz bilan bog‘lanish
        KeyboardButton button5 = new KeyboardButton();
        button5.setText("📞 Biz bilan bog‘lanish");
        row2.add(button5);


        // 7-qator: Orqaga
        KeyboardRow rowBack = new KeyboardRow();
        KeyboardButton buttonBack = new KeyboardButton();
        buttonBack.setText("⬅️ Orqaga");
        rowBack.add(buttonBack);
        rowList.add(rowBack);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }

//    Bahoriy kiyim bosilganda

    public SendMessage bahoriyKiyim(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDF38\uD83C\uDF3F BAHORIY KIYIMLAR BO‘LIMI \uD83C\uDF3F\uD83C\uDF38");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83E\uDDE2 Kepkalar ");
        row.add(button);
        rowList.add(row);

        KeyboardButton button1 = new KeyboardButton();
        button1.setText("\uD83D\uDC55 Futbolkalar");
        row.add(button1);

        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("\uD83D\uDC56 Shimlar");
        row1.add(button2);
        rowList.add(row1);

        KeyboardButton button3 = new KeyboardButton();
        button3.setText("\uD83E\uDDE5 Dvoykalar");
        row1.add(button3);

        KeyboardRow row2 = new KeyboardRow();
        KeyboardButton button4 = new KeyboardButton();
        button4.setText("\uD83D\uDC54 Ko‘ylaklar");
        row2.add(button4);
        rowList.add(row2);

        KeyboardButton button5 = new KeyboardButton();
        button5.setText("\uD83D\uDC5F Yengil krossovkalar");
        row2.add(button5);

        KeyboardRow row3 = new KeyboardRow();
        KeyboardButton button6 = new KeyboardButton();
        button6.setText("\uD83E\uDE73 Shortiklar");
        row3.add(button6);
        rowList.add(row3);

        KeyboardRow row4 = new KeyboardRow();
        KeyboardButton button7 = new KeyboardButton();
        button7.setText("\uD83C\uDFE0 Bosh menyu");
        row4.add(button7);
        rowList.add(row4);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }


//    Yozlik kiyimlar bosilganda

    public SendMessage yozlikKiyim(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("☀️🌴 YOZLIK KIYIMLAR BO‘LIMI 🌴☀️");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        // 1-qator
        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("🧢 Kepkalar");
        row.add(button);

        KeyboardButton button1 = new KeyboardButton();
        button1.setText("👕 Futbolkalar");
        row.add(button1);
        rowList.add(row);

        // 2-qator
        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("👖 Shimlar");
        row1.add(button2);

        KeyboardButton button3 = new KeyboardButton();
        button3.setText("🧥 Dvoykalar");
        row1.add(button3);
        rowList.add(row1);

        // 3-qator
        KeyboardRow row2 = new KeyboardRow();
        KeyboardButton button4 = new KeyboardButton();
        button4.setText("👔 Ko‘ylaklar");
        row2.add(button4);

        KeyboardButton button5 = new KeyboardButton();
        button5.setText("👟 Yengil krossovkalar");
        row2.add(button5);
        rowList.add(row2);

        // 4-qator
        KeyboardRow row3 = new KeyboardRow();
        KeyboardButton button6 = new KeyboardButton();
        button6.setText("🩳 Shortiklar");
        row3.add(button6);
        rowList.add(row3);

        // 5-qator (Bosh menyuga qaytish)
        KeyboardRow row4 = new KeyboardRow();
        KeyboardButton button7 = new KeyboardButton();
        button7.setText("🏠 Bosh menyu");
        row4.add(button7);
        rowList.add(row4);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);

        return sendMessage;
    }


//    KUzli kiyimlar bosilganda

    public SendMessage kuzlikKiyim(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("🍁 KUZLIK KIYIMLAR BO‘LIMI 🍁");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        // 1-qator
        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("🧢 Kepkalar / Shapka");
        row.add(button);

        KeyboardButton button1 = new KeyboardButton();
        button1.setText("👕 Futbolkalar");
        row.add(button1);
        rowList.add(row);

        // 2-qator
        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("👖 Uzun shimlar");
        row1.add(button2);

        KeyboardButton button3 = new KeyboardButton();
        button3.setText("🧥 Issiq dvoykalar");
        row1.add(button3);
        rowList.add(row1);

        // 3-qator
        KeyboardRow row2 = new KeyboardRow();
        KeyboardButton button4 = new KeyboardButton();
        button4.setText("👔 Ko‘ylaklar");
        row2.add(button4);

        // 4-qator
        KeyboardRow row3 = new KeyboardRow();
        KeyboardButton button6 = new KeyboardButton();
        button6.setText("🧣 Sharflar");
        row3.add(button6);

        KeyboardButton button7 = new KeyboardButton();
        button7.setText("🧤 Qo‘lqoplar");
        row3.add(button7);
        rowList.add(row3);

        // 5-qator
        KeyboardRow row4 = new KeyboardRow();
        KeyboardButton button8 = new KeyboardButton();
        button8.setText("👢 Botinkalar");
        row4.add(button8);
        rowList.add(row4);

        // 6-qator (Bosh menyuga qaytish)
        KeyboardRow row5 = new KeyboardRow();
        KeyboardButton button9 = new KeyboardButton();
        button9.setText("🏠 Bosh menyu");
        row5.add(button9);
        rowList.add(row5);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);

        return sendMessage;
    }


//    qishki kiyimlar bosilganda

    public SendMessage qishlikKiyim(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("❄️🏔️ QISHLIK KIYIMLAR BO‘LIMI 🏔️❄️");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        // 1-qator
        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("🧥 Qalin kurtkalar / Palto");
        row.add(button);

        KeyboardButton button1 = new KeyboardButton();
        button1.setText("👕 Futbolkalar / Termal kiyimlar");
        row.add(button1);
        rowList.add(row);

        // 2-qator
        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("👖 Uzun shimlar / Issiq shimlar");
        row1.add(button2);

        KeyboardButton button3 = new KeyboardButton();
        button3.setText("🧶 Kardiganlar / Svitshotlar");
        row1.add(button3);
        rowList.add(row1);

        // 3-qator
        KeyboardRow row2 = new KeyboardRow();
        KeyboardButton button4 = new KeyboardButton();
        button4.setText("🧣 Sharflar");
        row2.add(button4);

        KeyboardButton button5 = new KeyboardButton();
        button5.setText("🧤 Qo‘lqoplar");
        row2.add(button5);
        rowList.add(row2);

        // 4-qator
        KeyboardRow row3 = new KeyboardRow();
        KeyboardButton button6 = new KeyboardButton();
        button6.setText("👢 Botinkalar / Qishki oyoq kiyimlar");
        row3.add(button6);
        rowList.add(row3);

        // 5-qator (Bosh menyuga qaytish)
        KeyboardRow row4 = new KeyboardRow();
        KeyboardButton button7 = new KeyboardButton();
        button7.setText("🏠 Bosh menyu");
        row4.add(button7);
        rowList.add(row4);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);

        return sendMessage;
    }


//    Admen paneli

    public SendMessage adminPanel(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);

        // Admin info matni
        String adminInfo = "🛠️ *ADMIN PANELI*\n\n" +
                "👤 Admin: Asror\n" +
                "📱 Telefon: +998901234567\n" +
                "💬 Telegram: @asror_username\n\n" +
                "⚠️ Ushbu bo‘lim faqat adminlar uchun.\n" +
                "Pastdagi menyu orqali botni boshqarishingiz mumkin 👇";

        sendMessage.setText(adminInfo);
        sendMessage.setParseMode("Markdown"); // Bold va emoji ishlashi uchun

        // Reply Keyboard
        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setOneTimeKeyboard(false);

        List<KeyboardRow> rowList = new ArrayList<>();

        // 1-qator
        KeyboardRow row1 = new KeyboardRow();
        row1.add(new KeyboardButton("📊 Statistika"));
        row1.add(new KeyboardButton("💰 Daromad / Buyurtmalar"));
        rowList.add(row1);

        // 2-qator
        KeyboardRow row2 = new KeyboardRow();
        row2.add(new KeyboardButton("🛒 Mahsulot qo‘shish"));
        row2.add(new KeyboardButton("✏️ Mahsulot tahrirlash"));
        rowList.add(row2);

        // 3-qator
        KeyboardRow row3 = new KeyboardRow();
        row3.add(new KeyboardButton("📝 Buyurtmalar ro‘yxati"));
        row3.add(new KeyboardButton("⚙️ Bot sozlamalari"));
        rowList.add(row3);

        // 4-qator
        KeyboardRow row4 = new KeyboardRow();
        row4.add(new KeyboardButton("🔙 Orqaga"));
        rowList.add(row4);

        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);

        return sendMessage;
    }


}
