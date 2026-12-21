package co.ujet.android.clean.entity.company;

import co.ujet.android.common.util.Predicate;
import co.ujet.android.commons.libs.uson.SerializedName;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class Company {
    public transient Language[] a;

    @SerializedName("after_hours")
    private AfterHoursSetting afterHoursSetting;

    @SerializedName("chat_settings")
    private ChatSettings chatSettings;

    @SerializedName("phone_number_threshold")
    private Double fallbackNumberThreshold;

    @SerializedName("faq_settings")
    private FaqSetting faqSetting;

    @SerializedName("email_enhancement_enabled")
    private boolean isEmailEnhancementEnabled;

    @SerializedName("languages")
    private Language[] languages;

    @SerializedName("display_name")
    private String name;

    @SerializedName("phone_number")
    private String phoneNumber;

    @SerializedName("prevent_direct_pstn_call")
    private boolean preventDirectPstnCall;

    @SerializedName("support_email")
    private String supportEmail;

    @SerializedName("pstn_fallback_enabled")
    private boolean isPstnFallbackEnabled = true;

    @SerializedName("action_tracking_enabled")
    private boolean isActionTrackingEnabled = true;

    /* JADX INFO: renamed from: co.ujet.android.clean.entity.company.Company$1, reason: invalid class name */
    class AnonymousClass1 implements Predicate<Language> {
        @Override // co.ujet.android.common.util.Predicate
        public final boolean a(Object obj) {
            return ((Language) obj).b();
        }
    }

    public final AfterHoursSetting a() {
        return this.afterHoursSetting;
    }

    public final ChatSettings b() {
        return this.chatSettings;
    }

    public final Language[] c() {
        if (this.a == null) {
            Language[] languageArr = this.languages;
            ArrayList arrayList = new ArrayList();
            for (Language language : languageArr) {
                if (language.b()) {
                    arrayList.add(language);
                }
            }
            this.a = (Language[]) arrayList.toArray(new Language[0]);
        }
        return this.a;
    }

    public final Double d() {
        return this.fallbackNumberThreshold;
    }

    public final FaqSetting e() {
        return this.faqSetting;
    }

    public final String f() {
        return this.name;
    }

    public final String g() {
        return this.phoneNumber;
    }

    public final String h() {
        return this.supportEmail;
    }

    public final boolean i() {
        return this.isActionTrackingEnabled;
    }

    public final boolean j() {
        return this.isEmailEnhancementEnabled;
    }

    public final boolean k() {
        return this.preventDirectPstnCall;
    }

    public final boolean l() {
        return this.isPstnFallbackEnabled;
    }
}
