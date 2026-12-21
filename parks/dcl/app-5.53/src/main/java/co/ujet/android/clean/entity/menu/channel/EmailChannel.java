package co.ujet.android.clean.entity.menu.channel;

import android.util.Patterns;
import co.ujet.android.commons.libs.uson.SerializedName;
import co.ujet.android.data.constant.EmailDeflectionType;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0083D¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\bR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006¨\u0006\u0011"}, d2 = {"Lco/ujet/android/clean/entity/menu/channel/EmailChannel;", "Lco/ujet/android/clean/entity/menu/channel/Channel;", "<init>", "()V", "", "email", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "setEmail", "(Ljava/lang/String;)V", "", "recaptchaEnabled", "Ljava/lang/Boolean;", "instructionMessage", "i", "deflectionType", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class EmailChannel extends Channel {

    @SerializedName("deflection_type")
    private final String deflectionType;

    @SerializedName("email")
    private String email;

    @SerializedName("instruction_message")
    private final String instructionMessage;

    @SerializedName("recaptcha_enabled")
    private final Boolean recaptchaEnabled = Boolean.FALSE;

    @Override // co.ujet.android.clean.entity.menu.channel.Channel
    /* JADX INFO: renamed from: d */
    public final boolean getIsEnabled() {
        String str = this.email;
        return super.getIsEnabled() && str != null && str.length() != 0 && Patterns.EMAIL_ADDRESS.matcher(str).matches();
    }

    public final EmailDeflectionType g() {
        String str = this.deflectionType;
        for (EmailDeflectionType emailDeflectionType : EmailDeflectionType.values()) {
            if (emailDeflectionType.a.equals(str)) {
                return emailDeflectionType;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getInstructionMessage() {
        return this.instructionMessage;
    }
}
