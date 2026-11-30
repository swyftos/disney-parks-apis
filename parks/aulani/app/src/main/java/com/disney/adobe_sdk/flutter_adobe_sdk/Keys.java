package com.disney.adobe_sdk.flutter_adobe_sdk;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Keys.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/adobe_sdk/flutter_adobe_sdk/Keys;", "", "<init>", "()V", "Companion", "flutter_adobe_sdk_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class Keys {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String CHANNEL_ID_ADOBE_SDK = "flutter_adobe_sdk";
    private static final String APP_ID = "appId";
    private static final String DATA_SET_IDENTIFIER = "dataSetIdentifier";
    private static final String ACS_SUBSCRIBED_LISTS = "acsSubscribedLists";
    private static final String LINKAGE_FIELDS = "linkageFields";
    private static final String PII = SignalConstants.EventDataKeys.Signal.RULES_RESPONSE_CONSEQUENCE_TYPE_PII;
    private static final String SWID = "swid";
    private static final String IS_LOGGED_IN = "isLoggedIn";
    private static final String FIRE_BASE_TOKEN = "fireBaseToken";

    public static final String getACS_SUBSCRIBED_LISTS() {
        return INSTANCE.getACS_SUBSCRIBED_LISTS();
    }

    public static final String getAPP_ID() {
        return INSTANCE.getAPP_ID();
    }

    public static final String getCHANNEL_ID_ADOBE_SDK() {
        return INSTANCE.getCHANNEL_ID_ADOBE_SDK();
    }

    public static final String getDATA_SET_IDENTIFIER() {
        return INSTANCE.getDATA_SET_IDENTIFIER();
    }

    public static final String getFIRE_BASE_TOKEN() {
        return INSTANCE.getFIRE_BASE_TOKEN();
    }

    public static final String getIS_LOGGED_IN() {
        return INSTANCE.getIS_LOGGED_IN();
    }

    public static final String getLINKAGE_FIELDS() {
        return INSTANCE.getLINKAGE_FIELDS();
    }

    public static final String getPII() {
        return INSTANCE.getPII();
    }

    public static final String getSWID() {
        return INSTANCE.getSWID();
    }

    /* JADX INFO: compiled from: Keys.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u001a\u0010\bR\u001c\u0010\u001b\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u001d\u0010\bR\u001c\u0010\u001e\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b \u0010\b¨\u0006!"}, d2 = {"Lcom/disney/adobe_sdk/flutter_adobe_sdk/Keys$Companion;", "", "<init>", "()V", "CHANNEL_ID_ADOBE_SDK", "", "getCHANNEL_ID_ADOBE_SDK$annotations", "getCHANNEL_ID_ADOBE_SDK", "()Ljava/lang/String;", "APP_ID", "getAPP_ID$annotations", "getAPP_ID", "DATA_SET_IDENTIFIER", "getDATA_SET_IDENTIFIER$annotations", "getDATA_SET_IDENTIFIER", "ACS_SUBSCRIBED_LISTS", "getACS_SUBSCRIBED_LISTS$annotations", "getACS_SUBSCRIBED_LISTS", "LINKAGE_FIELDS", "getLINKAGE_FIELDS$annotations", "getLINKAGE_FIELDS", "PII", "getPII$annotations", "getPII", "SWID", "getSWID$annotations", "getSWID", "IS_LOGGED_IN", "getIS_LOGGED_IN$annotations", "getIS_LOGGED_IN", "FIRE_BASE_TOKEN", "getFIRE_BASE_TOKEN$annotations", "getFIRE_BASE_TOKEN", "flutter_adobe_sdk_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getACS_SUBSCRIBED_LISTS$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getAPP_ID$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getCHANNEL_ID_ADOBE_SDK$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getDATA_SET_IDENTIFIER$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getFIRE_BASE_TOKEN$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getIS_LOGGED_IN$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getLINKAGE_FIELDS$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getPII$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getSWID$annotations() {
        }

        private Companion() {
        }

        public final String getCHANNEL_ID_ADOBE_SDK() {
            return Keys.CHANNEL_ID_ADOBE_SDK;
        }

        public final String getAPP_ID() {
            return Keys.APP_ID;
        }

        public final String getDATA_SET_IDENTIFIER() {
            return Keys.DATA_SET_IDENTIFIER;
        }

        public final String getACS_SUBSCRIBED_LISTS() {
            return Keys.ACS_SUBSCRIBED_LISTS;
        }

        public final String getLINKAGE_FIELDS() {
            return Keys.LINKAGE_FIELDS;
        }

        public final String getPII() {
            return Keys.PII;
        }

        public final String getSWID() {
            return Keys.SWID;
        }

        public final String getIS_LOGGED_IN() {
            return Keys.IS_LOGGED_IN;
        }

        public final String getFIRE_BASE_TOKEN() {
            return Keys.FIRE_BASE_TOKEN;
        }
    }
}
