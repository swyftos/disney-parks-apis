package com.disney.id.android.validation;

import Ua.p;
import androidx.annotation.Keep;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: PasswordValidation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\b\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/disney/id/android/validation/PasswordValidation;", "", "<init>", "()V", "LUa/p;", "b", "LUa/p;", "regex", "EntropyReport", "ErrorReport", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class PasswordValidation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PasswordValidation f26070a = new PasswordValidation();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final p regex = new p(C4416j.V(new String[]{"[^ 0-9!@#$%^&*\"'()+,\\-./:;\\\\<=>?\\[\\]_`{|}~][ 0-9!@#$%^&*\"'()+,\\-./:;\\\\<=>?\\[\\]_`{|}~]", "[ 0-9!@#$%^&*\"'()+,\\-./:;\\\\<=>?\\[\\]_`{|}~][^ 0-9!@#$%^&*\"'()+,\\-./:;\\\\<=>?\\[\\]_`{|}~]"}, "|", null, null, 0, null, null, 62, null));

    /* JADX INFO: compiled from: PasswordValidation.kt */
    @Keep
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\bHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/id/android/validation/PasswordValidation$EntropyReport;", "", "input", "", "entropy", "", "bitsOfEntropy", "score", "", "(Ljava/lang/String;DDI)V", "getBitsOfEntropy", "()D", "getEntropy", "getInput", "()Ljava/lang/String;", "getScore", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final /* data */ class EntropyReport {
        private final double bitsOfEntropy;
        private final double entropy;
        private final String input;
        private final int score;

        public EntropyReport(String input, double d10, double d11, int i10) {
            C4448t.f(input, "input");
            this.input = input;
            this.entropy = d10;
            this.bitsOfEntropy = d11;
            this.score = i10;
        }

        public static /* synthetic */ EntropyReport copy$default(EntropyReport entropyReport, String str, double d10, double d11, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = entropyReport.input;
            }
            if ((i11 & 2) != 0) {
                d10 = entropyReport.entropy;
            }
            if ((i11 & 4) != 0) {
                d11 = entropyReport.bitsOfEntropy;
            }
            if ((i11 & 8) != 0) {
                i10 = entropyReport.score;
            }
            int i12 = i10;
            return entropyReport.copy(str, d10, d11, i12);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInput() {
            return this.input;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getEntropy() {
            return this.entropy;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getBitsOfEntropy() {
            return this.bitsOfEntropy;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getScore() {
            return this.score;
        }

        public final EntropyReport copy(String input, double entropy, double bitsOfEntropy, int score) {
            C4448t.f(input, "input");
            return new EntropyReport(input, entropy, bitsOfEntropy, score);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EntropyReport)) {
                return false;
            }
            EntropyReport entropyReport = (EntropyReport) other;
            return C4448t.a(this.input, entropyReport.input) && Double.compare(this.entropy, entropyReport.entropy) == 0 && Double.compare(this.bitsOfEntropy, entropyReport.bitsOfEntropy) == 0 && this.score == entropyReport.score;
        }

        public final double getBitsOfEntropy() {
            return this.bitsOfEntropy;
        }

        public final double getEntropy() {
            return this.entropy;
        }

        public final String getInput() {
            return this.input;
        }

        public final int getScore() {
            return this.score;
        }

        public int hashCode() {
            return (((((this.input.hashCode() * 31) + Double.hashCode(this.entropy)) * 31) + Double.hashCode(this.bitsOfEntropy)) * 31) + Integer.hashCode(this.score);
        }

        public String toString() {
            return "EntropyReport(input=" + this.input + ", entropy=" + this.entropy + ", bitsOfEntropy=" + this.bitsOfEntropy + ", score=" + this.score + ")";
        }
    }

    /* JADX INFO: compiled from: PasswordValidation.kt */
    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/disney/id/android/validation/PasswordValidation$ErrorReport;", "", "password", "", "(Ljava/lang/String;)V", "invalidValuePasswordMissingExpectedChars", "", "getInvalidValuePasswordMissingExpectedChars$OneID_release", "()Z", "invalidValuePasswordTooLong", "getInvalidValuePasswordTooLong$OneID_release", "invalidValuePasswordTooShort", "getInvalidValuePasswordTooShort$OneID_release", "missingValue", "getMissingValue$OneID_release", "getPassword", "()Ljava/lang/String;", "component1", "copy", "equals", "other", "hashCode", "", "toString", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final /* data */ class ErrorReport {
        private final boolean invalidValuePasswordMissingExpectedChars;
        private final boolean invalidValuePasswordTooLong;
        private final boolean invalidValuePasswordTooShort;
        private final boolean missingValue;
        private final String password;

        public ErrorReport(String password) {
            C4448t.f(password, "password");
            this.password = password;
            this.missingValue = password.length() == 0;
            this.invalidValuePasswordTooShort = password.length() < 6;
            this.invalidValuePasswordTooLong = password.length() >= 256;
            this.invalidValuePasswordMissingExpectedChars = !PasswordValidation.regex.b(password);
        }

        public static /* synthetic */ ErrorReport copy$default(ErrorReport errorReport, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = errorReport.password;
            }
            return errorReport.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        public final ErrorReport copy(String password) {
            C4448t.f(password, "password");
            return new ErrorReport(password);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorReport) && C4448t.a(this.password, ((ErrorReport) other).password);
        }

        /* JADX INFO: renamed from: getInvalidValuePasswordMissingExpectedChars$OneID_release, reason: from getter */
        public final boolean getInvalidValuePasswordMissingExpectedChars() {
            return this.invalidValuePasswordMissingExpectedChars;
        }

        /* JADX INFO: renamed from: getInvalidValuePasswordTooLong$OneID_release, reason: from getter */
        public final boolean getInvalidValuePasswordTooLong() {
            return this.invalidValuePasswordTooLong;
        }

        /* JADX INFO: renamed from: getInvalidValuePasswordTooShort$OneID_release, reason: from getter */
        public final boolean getInvalidValuePasswordTooShort() {
            return this.invalidValuePasswordTooShort;
        }

        /* JADX INFO: renamed from: getMissingValue$OneID_release, reason: from getter */
        public final boolean getMissingValue() {
            return this.missingValue;
        }

        public final String getPassword() {
            return this.password;
        }

        public int hashCode() {
            return this.password.hashCode();
        }

        public String toString() {
            return "ErrorReport(password=" + this.password + ")";
        }
    }

    private PasswordValidation() {
    }
}
