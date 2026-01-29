package asror_uz;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.DeleteMessage;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.Contact;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class MyBot extends TelegramLongPollingBot {
    MyBotService myBotService = new MyBotService();

    @Override

    public void onUpdateReceived(Update update) {

        if (update.hasMessage()) {
            Long chatId = update.getMessage().getChatId();

            // 📌 1️⃣ Foydalanuvchidan text olish
            if (update.getMessage().hasText()) {
                String text = update.getMessage().getText();
                String firstName = update.getMessage().getChat().getFirstName();
                String lastName = update.getMessage().getChat().getLastName();

                System.out.println("Firstname : " + firstName + "\nLastname : " + lastName +
                        "\nChatID : " + chatId + "\nText : " + text);

                // /start tugmasi bosilganda → til tanlash menyusi
                if (text.equals("/start")) {
                    try {
                        execute(myBotService.language(chatId));
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }
                }


//                Ortga qaytish buttoni bosilsa

                if (text.equals("⬅️ Orqaga")) {
                    try {
                        execute(myBotService.language(chatId));
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }
                }

//                bahoriy kiyimlar bosilsa

                if (text.equals("\uD83C\uDF38 Bahoriy kiyimlar")) {
                    try {
                        execute(myBotService.bahoriyKiyim(chatId));
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }
                }

//                yozgi kiyimlar bosilganda

                if (text.equals("☀\uFE0F Yozgi kiyimlar")){
                    try {
                        execute(myBotService.yozlikKiyim(chatId));
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }
                }

//                kuzgi kiyimlar bosilganda

                if (text.equals("\uD83C\uDF42 Kuzgi kiyimlar")){
                    try {
                        execute(myBotService.kuzlikKiyim(chatId));
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }
                }

//                qishki kiyimlar bosilganda

                if (text.equals("❄\uFE0F Qishki kiyimlar")){
                    try {
                        execute(myBotService.qishlikKiyim(chatId));
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }
                }

//                admen paneli

                if (text.equals("🛠️ Admin paneli")){
                    try {
                        execute(myBotService.adminPanel(chatId));
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }
                }

                if (text.equals("\uD83C\uDFE0 Bosh menyu")) {
                    try {
                        execute(myBotService.faslKiyim(chatId));
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }
                }

            }

            // 📌 2️⃣ Foydalanuvchi kontakt yuborgan bo‘lsa → fasl keyboardi chiqadi
            if (update.getMessage().hasContact()) {
                Contact contact = update.getMessage().getContact();
                String phoneNumber = contact.getPhoneNumber();

                try {
                    // Raqam qabul qilindi
                    execute(new SendMessage(chatId.toString(),
                            "Rahmat! Sizning raqamingiz: " + phoneNumber));

                    // Fasl menyusi
                    execute(myBotService.faslKiyim(chatId));

                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        // 📌 3️⃣ CallbackQuery → til tanlash
        if (update.hasCallbackQuery()) {
            CallbackQuery callbackQuery = update.getCallbackQuery();
            String data = callbackQuery.getData();
            Long chatId = callbackQuery.getMessage().getChatId();


            if (data.equals("uzbektiliId")) {
                try {
                    execute(myBotService.shareContact(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            // Shu yerga boshqa tillar qo‘shish mumkin


//
////            if (data.equals("\uD83D\uDC68 Эркак")) {
////
////                DeleteMessage deleteMessage = new DeleteMessage();
////                deleteMessage.setChatId(chatId1);
////                deleteMessage.setMessageId(messageId);
////
////                try {
////                    execute(deleteMessage);
////                    execute(myBotServiceCyrillic.ayolErkakCyr(chatId1));
////                } catch (TelegramApiException e) {
////                    e.printStackTrace();
////                }
////            }
//
//            if (data.equals("⬅️ Orqaga")){
//                DeleteMessage deleteMessage = new DeleteMessage();
//                deleteMessage.setChatId(chatId);
//                deleteMessage.setMessageId();
//            }


        }

    }

    @Override
    public String getBotUsername() {
        return "uz_shopping_market_bot";
    }

    @Override
    public String getBotToken() {
        return "8388435431:AAFSmIwrBBUANbbnqpJh1hZArs2s67YoD7M";
    }
}
