package com.disney.id.android.validation;

import androidx.annotation.Keep;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.PasswordScore;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u0013\u0014B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\tH\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/validation/PasswordValidation;", C4Constants.LogDomain.DEFAULT, "()V", "MAX_PASSWORD_LENGTH", C4Constants.LogDomain.DEFAULT, "MIN_PASSWORD_LENGTH", "regex", "Lkotlin/text/Regex;", "getEntropy", C4Constants.LogDomain.DEFAULT, "str", C4Constants.LogDomain.DEFAULT, "getEntropyReport", "Lcom/disney/id/android/validation/PasswordValidation$EntropyReport;", "password", "getReportScore", "bitsOfEntropy", "getScore", "Lcom/disney/id/android/PasswordScore;", "EntropyReport", "ErrorReport", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nPasswordValidation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasswordValidation.kt\ncom/disney/id/android/validation/PasswordValidation\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1174#2,2:95\n1855#3,2:97\n*S KotlinDebug\n*F\n+ 1 PasswordValidation.kt\ncom/disney/id/android/validation/PasswordValidation\n*L\n74#1:95,2\n77#1:97,2\n*E\n"})
public final class PasswordValidation {
    private static final int MAX_PASSWORD_LENGTH = 256;
    private static final int MIN_PASSWORD_LENGTH = 6;

    @NotNull
    public static final PasswordValidation INSTANCE = new PasswordValidation();

    @NotNull
    private static final Regex regex = new Regex(ArraysKt.joinToString$default(new String[]{"[^ 0-9!@#$%^&*\"'()+,\\-./:;\\\\<=>?\\[\\]_`{|}~][ 0-9!@#$%^&*\"'()+,\\-./:;\\\\<=>?\\[\\]_`{|}~]", "[ 0-9!@#$%^&*\"'()+,\\-./:;\\\\<=>?\\[\\]_`{|}~][^ 0-9!@#$%^&*\"'()+,\\-./:;\\\\<=>?\\[\\]_`{|}~]"}, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));

    @Keep
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\bHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/id/android/validation/PasswordValidation$EntropyReport;", C4Constants.LogDomain.DEFAULT, "input", C4Constants.LogDomain.DEFAULT, "entropy", C4Constants.LogDomain.DEFAULT, "bitsOfEntropy", "score", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;DDI)V", "getBitsOfEntropy", "()D", "getEntropy", "getInput", "()Ljava/lang/String;", "getScore", "()I", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class EntropyReport {
        private final double bitsOfEntropy;
        private final double entropy;

        @NotNull
        private final String input;
        private final int score;

        public EntropyReport(@NotNull String str, double d, double d2, int i) {
            Intrinsics.checkNotNullParameter(str, "input");
            this.input = str;
            this.entropy = d;
            this.bitsOfEntropy = d2;
            this.score = i;
        }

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

        @NotNull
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

        @NotNull
        public final EntropyReport copy(@NotNull String input, double entropy, double bitsOfEntropy, int score) {
            Intrinsics.checkNotNullParameter(input, "input");
            return new EntropyReport(input, entropy, bitsOfEntropy, score);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EntropyReport)) {
                return false;
            }
            EntropyReport entropyReport = (EntropyReport) other;
            return Intrinsics.areEqual(this.input, entropyReport.input) && Double.compare(this.entropy, entropyReport.entropy) == 0 && Double.compare(this.bitsOfEntropy, entropyReport.bitsOfEntropy) == 0 && this.score == entropyReport.score;
        }

        public final double getBitsOfEntropy() {
            return this.bitsOfEntropy;
        }

        public final double getEntropy() {
            return this.entropy;
        }

        @NotNull
        public final String getInput() {
            return this.input;
        }

        public final int getScore() {
            return this.score;
        }

        public int hashCode() {
            return (((((this.input.hashCode() * 31) + Double.hashCode(this.entropy)) * 31) + Double.hashCode(this.bitsOfEntropy)) * 31) + Integer.hashCode(this.score);
        }

        @NotNull
        public String toString() {
            return "EntropyReport(input=" + this.input + ", entropy=" + this.entropy + ", bitsOfEntropy=" + this.bitsOfEntropy + ", score=" + this.score + ")";
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/disney/id/android/validation/PasswordValidation$ErrorReport;", C4Constants.LogDomain.DEFAULT, "password", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;)V", "invalidValuePasswordMissingExpectedChars", C4Constants.LogDomain.DEFAULT, "getInvalidValuePasswordMissingExpectedChars$OneID_release", "()Z", "invalidValuePasswordTooLong", "getInvalidValuePasswordTooLong$OneID_release", "invalidValuePasswordTooShort", "getInvalidValuePasswordTooShort$OneID_release", "missingValue", "getMissingValue$OneID_release", "getPassword", "()Ljava/lang/String;", "component1", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class ErrorReport {
        private final boolean invalidValuePasswordMissingExpectedChars;
        private final boolean invalidValuePasswordTooLong;
        private final boolean invalidValuePasswordTooShort;
        private final boolean missingValue;

        @NotNull
        private final String password;

        public ErrorReport(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "password");
            this.password = str;
            this.missingValue = str.length() == 0;
            this.invalidValuePasswordTooShort = str.length() < 6;
            this.invalidValuePasswordTooLong = str.length() >= 256;
            this.invalidValuePasswordMissingExpectedChars = !PasswordValidation.regex.containsMatchIn(str);
        }

        public static /* synthetic */ ErrorReport copy$default(ErrorReport errorReport, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = errorReport.password;
            }
            return errorReport.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        @NotNull
        public final ErrorReport copy(@NotNull String password) {
            Intrinsics.checkNotNullParameter(password, "password");
            return new ErrorReport(password);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorReport) && Intrinsics.areEqual(this.password, ((ErrorReport) other).password);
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

        @NotNull
        public final String getPassword() {
            return this.password;
        }

        public int hashCode() {
            return this.password.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorReport(password=" + this.password + ")";
        }
    }

    private PasswordValidation() {
    }

    private final double getEntropy(String str) {
        double length = str.length();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            Character chValueOf = Character.valueOf(cCharAt);
            Integer num = (Integer) linkedHashMap.get(Character.valueOf(cCharAt));
            linkedHashMap.put(chValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        }
        double dLog = 0.0d;
        for (Character ch : linkedHashMap.keySet()) {
            ch.charValue();
            Integer num2 = (Integer) linkedHashMap.get(ch);
            double dIntValue = (num2 != null ? num2.intValue() : 0.0d) / length;
            dLog -= (dIntValue * Math.log(dIntValue)) / Math.log(2.0d);
        }
        return dLog;
    }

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

    @NotNull
    public final EntropyReport getEntropyReport(@NotNull String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        double entropy = getEntropy(password);
        double length = entropy * ((double) password.length());
        return new EntropyReport(password, entropy, length, getReportScore(length));
    }

    @NotNull
    public final PasswordScore getScore(@NotNull String password) {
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
}
