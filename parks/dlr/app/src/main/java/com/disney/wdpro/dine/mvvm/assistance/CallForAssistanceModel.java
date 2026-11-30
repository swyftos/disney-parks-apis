package com.disney.wdpro.dine.mvvm.assistance;

import android.text.SpannableString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceModel;", "", "title", "", "description", "callText", "callPhoneNumberText", "Landroid/text/SpannableString;", "policyText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/text/SpannableString;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getCallText", "getCallPhoneNumberText", "()Landroid/text/SpannableString;", "getPolicyText", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CallForAssistanceModel {

    @Nullable
    private final SpannableString callPhoneNumberText;

    @NotNull
    private final String callText;

    @NotNull
    private final String description;

    @NotNull
    private final String policyText;

    @NotNull
    private final String title;

    public CallForAssistanceModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable SpannableString spannableString, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "description");
        Intrinsics.checkNotNullParameter(str3, "callText");
        Intrinsics.checkNotNullParameter(str4, "policyText");
        this.title = str;
        this.description = str2;
        this.callText = str3;
        this.callPhoneNumberText = spannableString;
        this.policyText = str4;
    }

    @Nullable
    public final SpannableString getCallPhoneNumberText() {
        return this.callPhoneNumberText;
    }

    @NotNull
    public final String getCallText() {
        return this.callText;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getPolicyText() {
        return this.policyText;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public /* synthetic */ CallForAssistanceModel(String str, String str2, String str3, SpannableString spannableString, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? null : spannableString, (i & 16) != 0 ? "" : str4);
    }
}
