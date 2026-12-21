package com.adobe.marketing.mobile.aepcomposeui;

import androidx.compose.ui.text.font.FontWeight;
import kotlin.Metadata;

/* JADX INFO: compiled from: AepUIConstants.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\b\tB\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/AepUIConstants;", "", "()V", "DISMISS_BUTTON_SIZE", "", "LOG_TAG", "", "TEXT_MAX_LINES", "InteractionID", "SmallImageCard", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AepUIConstants {
    public static final int $stable = 0;
    public static final int DISMISS_BUTTON_SIZE = 13;
    public static final AepUIConstants INSTANCE = new AepUIConstants();
    public static final String LOG_TAG = "AepComposeUI";
    public static final int TEXT_MAX_LINES = 3;

    private AepUIConstants() {
    }

    /* JADX INFO: compiled from: AepUIConstants.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/AepUIConstants$InteractionID;", "", "()V", "CARD_CLICKED", "", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class InteractionID {
        public static final int $stable = 0;
        public static final String CARD_CLICKED = "Card clicked";
        public static final InteractionID INSTANCE = new InteractionID();

        private InteractionID() {
        }
    }

    /* JADX INFO: compiled from: AepUIConstants.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/AepUIConstants$SmallImageCard;", "", "()V", "DefaultStyle", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class SmallImageCard {
        public static final SmallImageCard INSTANCE = new SmallImageCard();

        /* JADX INFO: compiled from: AepUIConstants.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u000e\u0010\u000b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0006R\u000e\u0010\u0010\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/AepUIConstants$SmallImageCard$DefaultStyle;", "", "()V", "BODY_FONT_WEIGHT", "Landroidx/compose/ui/text/font/FontWeight;", "getBODY_FONT_WEIGHT", "()Landroidx/compose/ui/text/font/FontWeight;", "BODY_TEXT_SIZE", "", "BUTTON_FONT_WEIGHT", "getBUTTON_FONT_WEIGHT", "BUTTON_TEXT_SIZE", "IMAGE_WIDTH", "SPACING", "TITLE_FONT_WEIGHT", "getTITLE_FONT_WEIGHT", "TITLE_TEXT_SIZE", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class DefaultStyle {
            private static final FontWeight BODY_FONT_WEIGHT;
            public static final int BODY_TEXT_SIZE = 13;
            private static final FontWeight BUTTON_FONT_WEIGHT;
            public static final int BUTTON_TEXT_SIZE = 13;
            public static final int IMAGE_WIDTH = 100;
            public static final DefaultStyle INSTANCE = new DefaultStyle();
            public static final int SPACING = 8;
            private static final FontWeight TITLE_FONT_WEIGHT;
            public static final int TITLE_TEXT_SIZE = 15;

            private DefaultStyle() {
            }

            static {
                FontWeight.Companion companion = FontWeight.Companion;
                TITLE_FONT_WEIGHT = companion.getMedium();
                BODY_FONT_WEIGHT = companion.getNormal();
                BUTTON_FONT_WEIGHT = companion.getNormal();
            }

            public final FontWeight getTITLE_FONT_WEIGHT() {
                return TITLE_FONT_WEIGHT;
            }

            public final FontWeight getBODY_FONT_WEIGHT() {
                return BODY_FONT_WEIGHT;
            }

            public final FontWeight getBUTTON_FONT_WEIGHT() {
                return BUTTON_FONT_WEIGHT;
            }
        }

        private SmallImageCard() {
        }
    }
}
