package co.ujet.android.data.repository;

import android.content.SharedPreferences;
import co.ujet.android.api.request.SurveyRequest;
import co.ujet.android.commons.libs.uson.Uson;
import co.ujet.android.data.model.Call;
import co.ujet.android.data.model.Chat;
import co.ujet.android.data.model.Communication;
import co.ujet.android.data.model.CsatSetting;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/data/repository/RateRepository;", "", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class RateRepository {
    public final SharedPreferences a;
    public final Uson b;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004¨\u0006\u000f"}, d2 = {"Lco/ujet/android/data/repository/RateRepository$Companion;", "", "", "CALL_TARGET_KEY", "Ljava/lang/String;", "CHAT_TARGET_KEY", "DID_RATE_KEY", "FEEDBACK_KEY", "IS_SURVEY_UNANSWERED_KEY", "POST_SESSION_OPT_IN_REQUIRED_KEY", "POST_SESSION_REQUIRED_KEY", "RATABLE_KEY", "RATING_KEY", "SURVEY_ANSWERS_REQUEST", "SURVEY_SIGN_OFF_TEXT", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public RateRepository(SharedPreferences sharedPreferences, Uson uson) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "preferenceManager");
        Intrinsics.checkNotNullParameter(uson, "uson");
        this.a = sharedPreferences;
        this.b = uson;
    }

    public final void a() {
        this.a.edit().remove("co.ujet.android.rate.call").remove("co.ujet.android.rate.chat").remove("co.ujet.android.rate.possible").remove("co.ujet.android.rate.already_rate").remove("co.ujet.android.survey.unanswered").remove("co.ujet.android.survey.answers").remove("co.ujet.android.survey.sign_off_text").remove("co.ujet.android.post_session.required").remove("co.ujet.android.post_session.opt_in_required").apply();
    }

    public final boolean b() {
        Communication communicationC;
        CsatSetting csatSettingC;
        return (!this.a.getBoolean("co.ujet.android.rate.possible", false) || this.a.getBoolean("co.ujet.android.rate.already_rate", false) || (communicationC = c()) == null || (csatSettingC = communicationC.c()) == null || !csatSettingC.a()) ? false : true;
    }

    public final Communication c() {
        Call call = (Call) this.b.fromJson(this.a.getString("co.ujet.android.rate.call", null), Call.class);
        if (call != null) {
            return call;
        }
        Chat chat = (Chat) this.b.fromJson(this.a.getString("co.ujet.android.rate.chat", null), Chat.class);
        if (chat != null) {
            return chat;
        }
        return null;
    }

    public final void d() {
        this.a.edit().putBoolean("co.ujet.android.survey.unanswered", true).apply();
    }

    public final void a(String str) {
        this.a.edit().putString("co.ujet.android.rate.feedback", str).apply();
    }

    public final void c(boolean z) {
        this.a.edit().putBoolean("co.ujet.android.rate.possible", z).apply();
    }

    public final void a(boolean z) {
        this.a.edit().putBoolean("co.ujet.android.post_session.opt_in_required", z).apply();
    }

    public final void a(Call call) {
        this.a.edit().remove("co.ujet.android.rate.chat").remove("co.ujet.android.rate.possible").remove("co.ujet.android.rate.already_rate").putBoolean("co.ujet.android.rate.possible", true).putString("co.ujet.android.rate.call", this.b.toJson(call, Call.class)).apply();
    }

    public final void b(boolean z) {
        this.a.edit().putBoolean("co.ujet.android.post_session.required", z).apply();
    }

    public final void a(Chat chat) {
        this.a.edit().remove("co.ujet.android.rate.call").remove("co.ujet.android.rate.possible").remove("co.ujet.android.rate.already_rate").putBoolean("co.ujet.android.rate.possible", true).putString("co.ujet.android.rate.chat", this.b.toJson(chat, Chat.class)).apply();
    }

    public final void b(String str) {
        this.a.edit().putString("co.ujet.android.survey.sign_off_text", str).apply();
    }

    public final void a(int i) {
        this.a.edit().putInt("co.ujet.android.rate.rating", i).apply();
    }

    public final void b(Call call) {
        this.a.edit().remove("co.ujet.android.rate.chat").putString("co.ujet.android.rate.call", this.b.toJson(call, Call.class)).apply();
    }

    public final void a(SurveyRequest surveyRequest) {
        this.a.edit().putString("co.ujet.android.survey.answers", this.b.toJson(surveyRequest, SurveyRequest.class)).apply();
    }

    public final void b(Chat chat) {
        this.a.edit().remove("co.ujet.android.rate.call").putString("co.ujet.android.rate.chat", this.b.toJson(chat, Chat.class)).apply();
    }
}
