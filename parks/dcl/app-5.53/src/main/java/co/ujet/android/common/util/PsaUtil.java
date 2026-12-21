package co.ujet.android.common.util;

import android.content.Context;
import android.content.SharedPreferences;
import co.ujet.android.smartaction.data.SmartActionType;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/common/util/PsaUtil;", "", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class PsaUtil {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0004¨\u0006\r"}, d2 = {"Lco/ujet/android/common/util/PsaUtil$Companion;", "", "", "CHANNEL_CONFIG_KEY", "Ljava/lang/String;", "DEFLECTION_TYPE_CONFIG_KEY", "EMAIL_CONFIG_KEY", "EMAIL_TITLE_CONFIG_KEY", "ENABLED_SMART_ACTIONS_KEY", "MENU_ID_CONFIG_KEY", "SHARED_PREFERENCE_KEY", "SKIP_ENABLED_KEY", "VOICE_MAIL_REASON_CONFIG_KEY", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nPsaUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PsaUtil.kt\nco/ujet/android/common/util/PsaUtil$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,98:1\n13346#2,2:99\n*S KotlinDebug\n*F\n+ 1 PsaUtil.kt\nco/ujet/android/common/util/PsaUtil$Companion\n*L\n79#1:99,2\n*E\n"})
    public static final class Companion {
        public static void a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            b(context).edit().clear().apply();
        }

        public static SharedPreferences b(Context context) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("co.ujet.android.preferences.psa.config", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
            return sharedPreferences;
        }

        public static String c(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences = context.getSharedPreferences("co.ujet.android.preferences.psa.config", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
            return sharedPreferences.getString("deflection_type", null);
        }

        public static String d(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return b(context).getString("email", null);
        }

        public static String e(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return b(context).getString("email_title", null);
        }

        public static ArrayList f(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences = context.getSharedPreferences("co.ujet.android.preferences.psa.config", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
            ArrayList arrayList = new ArrayList();
            Set<String> stringSet = sharedPreferences.getStringSet("enbled_smart_actions", SetsKt.emptySet());
            if (stringSet != null) {
                for (SmartActionType smartActionType : SmartActionType.values()) {
                    if (stringSet.contains(smartActionType.name())) {
                        arrayList.add(smartActionType);
                    }
                }
            }
            return arrayList;
        }

        public static void a(Context context, String str, int i, String str2, String str3, String str4, String str5, boolean z, Set set) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(set, "enabledSmartActions");
            SharedPreferences sharedPreferences = context.getSharedPreferences("co.ujet.android.preferences.psa.config", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
            sharedPreferences.edit().putString("channel_selected", str).putInt("menu_id", i).putString("voice_mail_reason", str2).putString("email", str4).putString("email_title", str5).putString("deflection_type", str3).putBoolean("skip_enabled", z).putStringSet("enbled_smart_actions", set).apply();
        }
    }
}
