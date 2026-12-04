package com.disney.id.android;

import androidx.annotation.Keep;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: LightboxData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003Jm\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R!\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/disney/id/android/LightboxData;", "", "cancelled", "", "accountCreated", "didReauth", "didLogout", "updateProfileDelta", "", "", "newslettersResult", "Lcom/disney/id/android/NewslettersResult;", "emailVerificationErrorCode", "accountDeleted", "(ZZZZLjava/util/Map;Lcom/disney/id/android/NewslettersResult;Ljava/lang/String;Z)V", "getAccountCreated", "()Z", "getAccountDeleted", "getCancelled", "getDidLogout", "getDidReauth", "getEmailVerificationErrorCode", "()Ljava/lang/String;", "getNewslettersResult", "()Lcom/disney/id/android/NewslettersResult;", "getUpdateProfileDelta", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class LightboxData {
    private final boolean accountCreated;
    private final boolean accountDeleted;
    private final boolean cancelled;
    private final boolean didLogout;
    private final boolean didReauth;
    private final String emailVerificationErrorCode;
    private final NewslettersResult newslettersResult;
    private final Map<String, Object> updateProfileDelta;

    public LightboxData(boolean z4, boolean z5, boolean z6, boolean z7, Map<String, ? extends Object> map, NewslettersResult newslettersResult, String str, boolean z8) {
        this.cancelled = z4;
        this.accountCreated = z5;
        this.didReauth = z6;
        this.didLogout = z7;
        this.updateProfileDelta = map;
        this.newslettersResult = newslettersResult;
        this.emailVerificationErrorCode = str;
        this.accountDeleted = z8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LightboxData copy$default(LightboxData lightboxData, boolean z4, boolean z5, boolean z6, boolean z7, Map map, NewslettersResult newslettersResult, String str, boolean z8, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z4 = lightboxData.cancelled;
        }
        if ((i5 & 2) != 0) {
            z5 = lightboxData.accountCreated;
        }
        if ((i5 & 4) != 0) {
            z6 = lightboxData.didReauth;
        }
        if ((i5 & 8) != 0) {
            z7 = lightboxData.didLogout;
        }
        if ((i5 & 16) != 0) {
            map = lightboxData.updateProfileDelta;
        }
        if ((i5 & 32) != 0) {
            newslettersResult = lightboxData.newslettersResult;
        }
        if ((i5 & 64) != 0) {
            str = lightboxData.emailVerificationErrorCode;
        }
        if ((i5 & 128) != 0) {
            z8 = lightboxData.accountDeleted;
        }
        String str2 = str;
        boolean z9 = z8;
        Map map2 = map;
        NewslettersResult newslettersResult2 = newslettersResult;
        return lightboxData.copy(z4, z5, z6, z7, map2, newslettersResult2, str2, z9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getCancelled() {
        return this.cancelled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAccountCreated() {
        return this.accountCreated;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getDidReauth() {
        return this.didReauth;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getDidLogout() {
        return this.didLogout;
    }

    public final Map<String, Object> component5() {
        return this.updateProfileDelta;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final NewslettersResult getNewslettersResult() {
        return this.newslettersResult;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEmailVerificationErrorCode() {
        return this.emailVerificationErrorCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getAccountDeleted() {
        return this.accountDeleted;
    }

    public final LightboxData copy(boolean cancelled, boolean accountCreated, boolean didReauth, boolean didLogout, Map<String, ? extends Object> updateProfileDelta, NewslettersResult newslettersResult, String emailVerificationErrorCode, boolean accountDeleted) {
        return new LightboxData(cancelled, accountCreated, didReauth, didLogout, updateProfileDelta, newslettersResult, emailVerificationErrorCode, accountDeleted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LightboxData)) {
            return false;
        }
        LightboxData lightboxData = (LightboxData) other;
        return this.cancelled == lightboxData.cancelled && this.accountCreated == lightboxData.accountCreated && this.didReauth == lightboxData.didReauth && this.didLogout == lightboxData.didLogout && kotlin.jvm.internal.t.a(this.updateProfileDelta, lightboxData.updateProfileDelta) && kotlin.jvm.internal.t.a(this.newslettersResult, lightboxData.newslettersResult) && kotlin.jvm.internal.t.a(this.emailVerificationErrorCode, lightboxData.emailVerificationErrorCode) && this.accountDeleted == lightboxData.accountDeleted;
    }

    public final boolean getAccountCreated() {
        return this.accountCreated;
    }

    public final boolean getAccountDeleted() {
        return this.accountDeleted;
    }

    public final boolean getCancelled() {
        return this.cancelled;
    }

    public final boolean getDidLogout() {
        return this.didLogout;
    }

    public final boolean getDidReauth() {
        return this.didReauth;
    }

    public final String getEmailVerificationErrorCode() {
        return this.emailVerificationErrorCode;
    }

    public final NewslettersResult getNewslettersResult() {
        return this.newslettersResult;
    }

    public final Map<String, Object> getUpdateProfileDelta() {
        return this.updateProfileDelta;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    public int hashCode() {
        boolean z4 = this.cancelled;
        ?? r5 = z4;
        if (z4) {
            r5 = 1;
        }
        int i5 = r5 * 31;
        boolean z5 = this.accountCreated;
        ?? r6 = z5;
        if (z5) {
            r6 = 1;
        }
        int i6 = (i5 + r6) * 31;
        boolean z6 = this.didReauth;
        ?? r7 = z6;
        if (z6) {
            r7 = 1;
        }
        int i7 = (i6 + r7) * 31;
        boolean z7 = this.didLogout;
        ?? r8 = z7;
        if (z7) {
            r8 = 1;
        }
        int i8 = (i7 + r8) * 31;
        Map<String, Object> map = this.updateProfileDelta;
        int iHashCode = (i8 + (map == null ? 0 : map.hashCode())) * 31;
        NewslettersResult newslettersResult = this.newslettersResult;
        int iHashCode2 = (iHashCode + (newslettersResult == null ? 0 : newslettersResult.hashCode())) * 31;
        String str = this.emailVerificationErrorCode;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        boolean z8 = this.accountDeleted;
        return iHashCode3 + (z8 ? 1 : z8);
    }

    public String toString() {
        return "LightboxData(cancelled=" + this.cancelled + ", accountCreated=" + this.accountCreated + ", didReauth=" + this.didReauth + ", didLogout=" + this.didLogout + ", updateProfileDelta=" + this.updateProfileDelta + ", newslettersResult=" + this.newslettersResult + ", emailVerificationErrorCode=" + this.emailVerificationErrorCode + ", accountDeleted=" + this.accountDeleted + ")";
    }

    public /* synthetic */ LightboxData(boolean z4, boolean z5, boolean z6, boolean z7, Map map, NewslettersResult newslettersResult, String str, boolean z8, int i5, kotlin.jvm.internal.k kVar) {
        this(z4, z5, z6, z7, (i5 & 16) != 0 ? null : map, (i5 & 32) != 0 ? null : newslettersResult, (i5 & 64) != 0 ? null : str, (i5 & 128) != 0 ? false : z8);
    }
}
