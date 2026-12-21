package com.disney.id.android;

import android.content.Context;
import com.disney.id.android.lightbox.LightboxActivity;
import p144kotlin.Metadata;

/* JADX INFO: renamed from: com.disney.id.android.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneIDBiometricSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/id/android/b;", "", "", "d", "()Z", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;)Z", "Lcom/disney/id/android/lightbox/LightboxActivity;", "lightboxActivity", "", "stateKeyToUse", "conversationID", "c", "(Lcom/disney/id/android/lightbox/LightboxActivity;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "plainText", "a", "(Lcom/disney/id/android/lightbox/LightboxActivity;Ljava/lang/String;)Ljava/lang/String;", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public interface InterfaceC2533b {
    String a(LightboxActivity lightboxActivity, String plainText);

    boolean b(Context context);

    String c(LightboxActivity lightboxActivity, String stateKeyToUse, String conversationID);

    boolean d();
}
