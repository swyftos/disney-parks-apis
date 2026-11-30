package com.disney.id.android.validation;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.PasswordScore;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PasswordValidation.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u0013\u0014B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\tH\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/validation/PasswordValidation;", "", "()V", "MAX_PASSWORD_LENGTH", "", "MIN_PASSWORD_LENGTH", "regex", "Lkotlin/text/Regex;", "getEntropy", "", "str", "", "getEntropyReport", "Lcom/disney/id/android/validation/PasswordValidation$EntropyReport;", "password", "getReportScore", "bitsOfEntropy", "getScore", "Lcom/disney/id/android/PasswordScore;", "EntropyReport", "ErrorReport", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class PasswordValidation {
    private static final int MAX_PASSWORD_LENGTH = 256;
    private static final int MIN_PASSWORD_LENGTH = 6;
    public static final PasswordValidation INSTANCE = new PasswordValidation();
    private static final Regex regex = new Regex(ArraysKt.joinToString$default(new String[]{"[^ 0-9!@#$%^&*\"'()+,\\-./:;\\\\<=>?\\[\\]_`{|}~][ 0-9!@#$%^&*\"'()+,\\-./:;\\\\<=>?\\[\\]_`{|}~]", "[ 0-9!@#$%^&*\"'()+,\\-./:;\\\\<=>?\\[\\]_`{|}~][^ 0-9!@#$%^&*\"'()+,\\-./:;\\\\<=>?\\[\\]_`{|}~]"}, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));

    private final int getReportScore(double bitsOfEntropy) {
        if (bitsOfEntropy >= 35.0d) {
            return 6;
        }
        if (bitsOfEntropy >= 30.0d && bitsOfEntropy < 35.0d) {
            return 5;
        }
        if (bitsOfEntropy >= 25.0d && bitsOfEntropy < 30.0d) {
            return 4;
        }
        if (bitsOfEntropy < 20.0d || bitsOfEntropy >= 25.0d) {
            return (bitsOfEntropy < 15.0d || bitsOfEntropy >= 20.0d) ? 1 : 2;
        }
        return 3;
    }

    private PasswordValidation() {
    }

    /* JADX INFO: compiled from: PasswordValidation.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/disney/id/android/validation/PasswordValidation$ErrorReport;", "", "password", "", "(Ljava/lang/String;)V", "invalidValuePasswordMissingExpectedChars", "", "getInvalidValuePasswordMissingExpectedChars$OneID_release", "()Z", "invalidValuePasswordTooLong", "getInvalidValuePasswordTooLong$OneID_release", "invalidValuePasswordTooShort", "getInvalidValuePasswordTooShort$OneID_release", "missingValue", "getMissingValue$OneID_release", "getPassword", "()Ljava/lang/String;", "component1", "copy", "equals", "other", "hashCode", "", "toString", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class ErrorReport {
        private final boolean invalidValuePasswordMissingExpectedChars;
        private final boolean invalidValuePasswordTooLong;
        private final boolean invalidValuePasswordTooShort;
        private final boolean missingValue;
        private final String password;

        public static /* synthetic */ ErrorReport copy$default(ErrorReport errorReport, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = errorReport.password;
            }
            return errorReport.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        public final ErrorReport copy(String password) {
            Intrinsics.checkNotNullParameter(password, "password");
            return new ErrorReport(password);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorReport) && Intrinsics.areEqual(this.password, ((ErrorReport) other).password);
        }

        public int hashCode() {
            return this.password.hashCode();
        }

        public String toString() {
            return "ErrorReport(password=" + this.password + ")";
        }

        public ErrorReport(String str) {
            Intrinsics.checkNotNullParameter(str, "password");
            this.password = str;
            this.missingValue = str.length() == 0;
            this.invalidValuePasswordTooShort = str.length() < 6;
            this.invalidValuePasswordTooLong = str.length() >= 256;
            this.invalidValuePasswordMissingExpectedChars = !PasswordValidation.regex.containsMatchIn(str);
        }

        public final String getPassword() {
            return this.password;
        }

        /* JADX INFO: renamed from: getMissingValue$OneID_release, reason: from getter */
        public final boolean getMissingValue() {
            return this.missingValue;
        }

        /* JADX INFO: renamed from: getInvalidValuePasswordTooShort$OneID_release, reason: from getter */
        public final boolean getInvalidValuePasswordTooShort() {
            return this.invalidValuePasswordTooShort;
        }

        /* JADX INFO: renamed from: getInvalidValuePasswordTooLong$OneID_release, reason: from getter */
        public final boolean getInvalidValuePasswordTooLong() {
            return this.invalidValuePasswordTooLong;
        }

        /* JADX INFO: renamed from: getInvalidValuePasswordMissingExpectedChars$OneID_release, reason: from getter */
        public final boolean getInvalidValuePasswordMissingExpectedChars() {
            return this.invalidValuePasswordMissingExpectedChars;
        }
    }

    public final PasswordScore getScore(String password) {
        int iMax;
        Intrinsics.checkNotNullParameter(password, "password");
        String string = StringsKt.trim(password).toString();
        ErrorReport errorReport = new ErrorReport(string);
        if (errorReport.getInvalidValuePasswordTooLong()) {
            iMax = 7;
        } else if (errorReport.getMissingValue()) {
            iMax = 0;
        } else if (errorReport.getInvalidValuePasswordTooShort() && errorReport.getInvalidValuePasswordMissingExpectedChars()) {
            iMax = 1;
        } else {
            iMax = (errorReport.getInvalidValuePasswordTooShort() || errorReport.getInvalidValuePasswordMissingExpectedChars()) ? 2 : Math.max(3, getEntropyReport(string).getScore());
        }
        return new PasswordScore(iMax, errorReport);
    }

    /* JADX INFO: compiled from: PasswordValidation.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\bHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/id/android/validation/PasswordValidation$EntropyReport;", "", "input", "", "entropy", "", "bitsOfEntropy", "score", "", "(Ljava/lang/String;DDI)V", "getBitsOfEntropy", "()D", "getEntropy", "getInput", "()Ljava/lang/String;", "getScore", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class EntropyReport {
        private final double bitsOfEntropy;
        private final double entropy;
        private final String input;
        private final int score;

        public static /* synthetic */ EntropyReport copy$default(EntropyReport entropyReport, String str, double d, double d2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = entropyReport.input;
            }
            if ((i2 & 2) != 0) {
                d = entropyReport.entropy;
            }
            if ((i2 & 4) != 0) {
                d2 = entropyReport.bitsOfEntropy;
            }
            if ((i2 & 8) != 0) {
                i = entropyReport.score;
            }
            int i3 = i;
            return entropyReport.copy(str, d, d2, i3);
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
            Intrinsics.checkNotNullParameter(input, "input");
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
            return Intrinsics.areEqual(this.input, entropyReport.input) && Double.compare(this.entropy, entropyReport.entropy) == 0 && Double.compare(this.bitsOfEntropy, entropyReport.bitsOfEntropy) == 0 && this.score == entropyReport.score;
        }

        public int hashCode() {
            return (((((this.input.hashCode() * 31) + Double.hashCode(this.entropy)) * 31) + Double.hashCode(this.bitsOfEntropy)) * 31) + Integer.hashCode(this.score);
        }

        public String toString() {
            return "EntropyReport(input=" + this.input + ", entropy=" + this.entropy + ", bitsOfEntropy=" + this.bitsOfEntropy + ", score=" + this.score + ")";
        }

        public EntropyReport(String str, double d, double d2, int i) {
            Intrinsics.checkNotNullParameter(str, "input");
            this.input = str;
            this.entropy = d;
            this.bitsOfEntropy = d2;
            this.score = i;
        }

        public final String getInput() {
            return this.input;
        }

        public final double getEntropy() {
            return this.entropy;
        }

        public final double getBitsOfEntropy() {
            return this.bitsOfEntropy;
        }

        public final int getScore() {
            return this.score;
        }
    }

    public final EntropyReport getEntropyReport(String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        double entropy = getEntropy(password);
        double length = entropy * ((double) password.length());
        return new EntropyReport(password, entropy, length, getReportScore(length));
    }

    private final double getEntropy(String str) {
        double length = str.length();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = str;
        for (int i = 0; i < str2.length(); i++) {
            char cCharAt = str2.charAt(i);
            Character chValueOf = Character.valueOf(cCharAt);
            Integer num = (Integer) linkedHashMap.get(Character.valueOf(cCharAt));
            linkedHashMap.put(chValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        }
        Iterator it = linkedHashMap.keySet().iterator();
        double dLog = 0.0d;
        while (it.hasNext()) {
            Integer num2 = (Integer) linkedHashMap.get(Character.valueOf(((Character) it.next()).charValue()));
            double dIntValue = (num2 != null ? num2.intValue() : 0.0d) / length;
            dLog -= (dIntValue * Math.log(dIntValue)) / Math.log(2.0d);
        }
        return dLog;
    }
}
