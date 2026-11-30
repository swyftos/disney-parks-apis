package com.disney.wdpro.eservices_ui.commons.utils;

import com.disney.wdpro.eservices_ui.commons.dto.Constants;
import com.disney.wdpro.eservices_ui.commons.manager.impl.ResortStaticContentRepositoryImpl;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001:\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils;", "", "<init>", "()V", "SCALE", "Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$Scale;", "getSCALE", "()Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$Scale;", "SCALE_UNITS", "", "Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$ScaleUnit;", "getSCALE_UNITS", "()[Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$ScaleUnit;", "ScaleUnit", "Scale", "AbstractProcessor", "UnitProcessor", "TensProcessor", "HundredProcessor", "CompositeBigProcessor", "DefaultProcessor", "CurrencyProcessor", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NumberToWordsUtils {

    @NotNull
    public static final NumberToWordsUtils INSTANCE = new NumberToWordsUtils();

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0010\u0006\n\u0002\b\u0002\b&\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\bJ\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$AbstractProcessor;", "", "<init>", "()V", "getName", "", "value", "", "", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class AbstractProcessor {

        @NotNull
        public static final String EMPTY_STRING = "";
        public static final int NO_VALUE = -1;

        @NotNull
        public static final String SEPARATOR = " ";

        @NotNull
        public final String getName(long value) {
            return getName(String.valueOf(value));
        }

        @NotNull
        public abstract String getName(@Nullable String value);

        @NotNull
        public final String getName(double value) {
            return getName(String.valueOf(value));
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$CompositeBigProcessor;", "Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$AbstractProcessor;", "exponent", "", "<init>", "(I)V", "hundredProcessor", "Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$HundredProcessor;", "lowProcessor", "partDivider", CreditCardViewModel.SESSION_TOKEN, "", "getToken", "()Ljava/lang/String;", "highProcessor", "getHighProcessor", "()Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$AbstractProcessor;", "getName", "value", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CompositeBigProcessor extends AbstractProcessor {

        @NotNull
        private final HundredProcessor hundredProcessor;

        @NotNull
        private AbstractProcessor lowProcessor;
        private final int partDivider;

        public CompositeBigProcessor(int i) {
            HundredProcessor hundredProcessor = new HundredProcessor();
            this.hundredProcessor = hundredProcessor;
            this.lowProcessor = i > 3 ? new CompositeBigProcessor(i - 3) : hundredProcessor;
            this.partDivider = i;
        }

        private final AbstractProcessor getHighProcessor() {
            return this.hundredProcessor;
        }

        private final String getToken() {
            return NumberToWordsUtils.INSTANCE.getSCALE().getName(this.partDivider);
        }

        @Override // com.disney.wdpro.eservices_ui.commons.utils.NumberToWordsUtils.AbstractProcessor
        @NotNull
        public String getName(@Nullable String value) {
            String strSubstring;
            if (value == null) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            if (value.length() < this.partDivider) {
                strSubstring = "";
            } else {
                int length = value.length() - this.partDivider;
                strSubstring = value.substring(0, length);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                value = value.substring(length);
                Intrinsics.checkNotNullExpressionValue(value, "substring(...)");
            }
            String name = getHighProcessor().getName(strSubstring);
            String name2 = this.lowProcessor.getName(value);
            if (!Intrinsics.areEqual("", name)) {
                sb.append(name);
                sb.append(" ");
                sb.append(getToken());
                if (!Intrinsics.areEqual("", name2)) {
                    sb.append(" ");
                }
            }
            if (!Intrinsics.areEqual("", name2)) {
                sb.append(name2);
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$HundredProcessor;", "Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$AbstractProcessor;", "<init>", "()V", "exponent", "", "unitProcessor", "Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$UnitProcessor;", "tensProcessor", "Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$TensProcessor;", "getName", "", "value", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HundredProcessor extends AbstractProcessor {
        private final int exponent = 2;

        @NotNull
        private final UnitProcessor unitProcessor = new UnitProcessor();

        @NotNull
        private final TensProcessor tensProcessor = new TensProcessor();

        @Override // com.disney.wdpro.eservices_ui.commons.utils.NumberToWordsUtils.AbstractProcessor
        @NotNull
        public String getName(@Nullable String value) {
            int iIntValue;
            if (value == null) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            if (Intrinsics.areEqual("", value)) {
                iIntValue = 0;
            } else if (value.length() > 4) {
                String strSubstring = value.substring(value.length() - 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                Integer numValueOf = Integer.valueOf(strSubstring, 10);
                Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(...)");
                iIntValue = numValueOf.intValue();
            } else {
                Integer numValueOf2 = Integer.valueOf(value, 10);
                Intrinsics.checkNotNullExpressionValue(numValueOf2, "valueOf(...)");
                iIntValue = numValueOf2.intValue();
            }
            int i = iIntValue % ResortStaticContentRepositoryImpl.SECONDS_IN_MILLISECONDS;
            if (i >= 100) {
                sb.append(this.unitProcessor.getName(((long) i) / 100));
                sb.append(" ");
                sb.append(NumberToWordsUtils.INSTANCE.getSCALE().getName(this.exponent));
            }
            String name = this.tensProcessor.getName(((long) i) % 100);
            if (!Intrinsics.areEqual("", name) && i >= 100) {
                sb.append(" ");
            }
            sb.append(name);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tj\u0002\b\u0004j\u0002\b\u0005¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$Scale;", "", "<init>", "(Ljava/lang/String;I)V", "SHORT", "LONG", "getName", "", "exponent", "", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNumberToWordsUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NumberToWordsUtils.kt\ncom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$Scale\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,366:1\n1400#2,2:367\n*S KotlinDebug\n*F\n+ 1 NumberToWordsUtils.kt\ncom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$Scale\n*L\n21#1:367,2\n*E\n"})
    public enum Scale {
        SHORT,
        LONG;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Scale> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getName(int exponent) {
            ScaleUnit scaleUnit;
            String name;
            ScaleUnit[] scale_units = NumberToWordsUtils.INSTANCE.getSCALE_UNITS();
            int length = scale_units.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    scaleUnit = null;
                    break;
                }
                scaleUnit = scale_units[i];
                if (scaleUnit.getExponent() == exponent) {
                    break;
                }
                i++;
            }
            return (scaleUnit == null || (name = scaleUnit.getName(ordinal())) == null) ? "" : name;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$ScaleUnit;", "", "exponent", "", "names", "", "", "<init>", "(I[Ljava/lang/String;)V", "getExponent", "()I", "[Ljava/lang/String;", "getName", "index", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ScaleUnit {
        private final int exponent;

        @NotNull
        private final String[] names;

        public ScaleUnit(int i, @NotNull String[] strArr) {
            Intrinsics.checkNotNullParameter(strArr, "names");
            this.exponent = i;
            this.names = strArr;
        }

        public final int getExponent() {
            return this.exponent;
        }

        @NotNull
        public final String getName(int index) {
            return this.names[index];
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$TensProcessor;", "Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$AbstractProcessor;", "<init>", "()V", "unitProcessor", "Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$UnitProcessor;", "getName", "", "value", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TensProcessor extends AbstractProcessor {

        @NotNull
        private static final String[] TOKENS = {"twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"};

        @NotNull
        private static final String UNION_SEPARATOR = "-";

        @NotNull
        private final UnitProcessor unitProcessor = new UnitProcessor();

        @Override // com.disney.wdpro.eservices_ui.commons.utils.NumberToWordsUtils.AbstractProcessor
        @NotNull
        public String getName(@Nullable String value) {
            int iIntValue;
            int i;
            boolean z;
            if (value == null) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            if (value.length() > 3) {
                String strSubstring = value.substring(value.length() - 3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                Integer numValueOf = Integer.valueOf(strSubstring, 10);
                Intrinsics.checkNotNull(numValueOf);
                iIntValue = numValueOf.intValue();
            } else {
                Integer numValueOf2 = Integer.valueOf(value, 10);
                Intrinsics.checkNotNull(numValueOf2);
                iIntValue = numValueOf2.intValue();
            }
            int i2 = iIntValue % 100;
            if (i2 >= 20) {
                sb.append(TOKENS[(i2 / 10) - 2]);
                i = i2 % 10;
                z = true;
            } else {
                i = i2 % 20;
                z = false;
            }
            if (i != 0) {
                if (z) {
                    sb.append(UNION_SEPARATOR);
                }
                sb.append(this.unitProcessor.getName(i));
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$UnitProcessor;", "Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$AbstractProcessor;", "<init>", "()V", "getName", "", "value", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UnitProcessor extends AbstractProcessor {

        @NotNull
        private static final String[] TOKENS = {"one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"};

        /* JADX WARN: Code duplicated, block: B:16:0x0047  */
        /* JADX WARN: Code duplicated, block: B:18:0x004c  */
        @Override // com.disney.wdpro.eservices_ui.commons.utils.NumberToWordsUtils.AbstractProcessor
        @NotNull
        public String getName(@Nullable String value) {
            int iIntValue;
            int i;
            int i2;
            String[] strArr;
            if (value == null) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            if (value.length() > 3) {
                String strSubstring = value.substring(value.length() - 3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                Integer numValueOf = Integer.valueOf(strSubstring, 10);
                Intrinsics.checkNotNull(numValueOf);
                iIntValue = numValueOf.intValue();
            } else {
                Integer numValueOf2 = Integer.valueOf(value, 10);
                Intrinsics.checkNotNull(numValueOf2);
                iIntValue = numValueOf2.intValue();
            }
            int i3 = iIntValue % 100;
            if (i3 >= 10) {
                if (i3 < 20) {
                    i2 = i3 % 20;
                } else {
                    i = -1;
                }
                if (i != -1) {
                    strArr = TOKENS;
                    if (i < strArr.length) {
                        sb.append(strArr[i]);
                    }
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            i2 = i3 % 10;
            i = i2 - 1;
            if (i != -1) {
                strArr = TOKENS;
                if (i < strArr.length) {
                    sb.append(strArr[i]);
                }
            }
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return string2;
        }
    }

    private NumberToWordsUtils() {
    }

    @NotNull
    public final Scale getSCALE() {
        return Scale.SHORT;
    }

    @NotNull
    public final ScaleUnit[] getSCALE_UNITS() {
        return new ScaleUnit[]{new ScaleUnit(63, new String[]{"vigintillion", "decilliard"}), new ScaleUnit(60, new String[]{"novemdecillion", "decillion"}), new ScaleUnit(57, new String[]{"octodecillion", "nonilliard"}), new ScaleUnit(54, new String[]{"septendecillion", "nonillion"}), new ScaleUnit(51, new String[]{"sexdecillion", "octilliard"}), new ScaleUnit(48, new String[]{"quindecillion", "octillion"}), new ScaleUnit(45, new String[]{"quattuordecillion", "septilliard"}), new ScaleUnit(42, new String[]{"tredecillion", "septillion"}), new ScaleUnit(39, new String[]{"duodecillion", "sextilliard"}), new ScaleUnit(36, new String[]{"undecillion", "sextillion"}), new ScaleUnit(33, new String[]{"decillion", "quintilliard"}), new ScaleUnit(30, new String[]{"nonillion", "quintillion"}), new ScaleUnit(27, new String[]{"octillion", "quadrilliard"}), new ScaleUnit(24, new String[]{"septillion", "quadrillion"}), new ScaleUnit(21, new String[]{"sextillion", "trilliard"}), new ScaleUnit(18, new String[]{"quintillion", "trillion"}), new ScaleUnit(15, new String[]{"quadrillion", "billiard"}), new ScaleUnit(12, new String[]{"trillion", "billion"}), new ScaleUnit(9, new String[]{"billion", "milliard"}), new ScaleUnit(6, new String[]{"million", "million"}), new ScaleUnit(3, new String[]{"thousand", "thousand"}), new ScaleUnit(2, new String[]{"hundred", "hundred"}), new ScaleUnit(1, new String[]{"ten", "ten"}), new ScaleUnit(0, new String[]{"one", "one"}), new ScaleUnit(-1, new String[]{"tenth", "tenth"}), new ScaleUnit(-2, new String[]{"hundredth", "hundredth"}), new ScaleUnit(-3, new String[]{"thousandth", "thousandth"}), new ScaleUnit(-4, new String[]{"ten-thousandth", "ten-thousandth"}), new ScaleUnit(-5, new String[]{"hundred-thousandth", "hundred-thousandth"}), new ScaleUnit(-6, new String[]{"millionth", "millionth"}), new ScaleUnit(-7, new String[]{"ten-millionth", "ten-millionth"}), new ScaleUnit(-8, new String[]{"hundred-millionth", "hundred-millionth"}), new ScaleUnit(-9, new String[]{"billionth", "milliardth"}), new ScaleUnit(-10, new String[]{"ten-billionth", "ten-milliardth"}), new ScaleUnit(-11, new String[]{"hundred-billionth", "hundred-milliardth"}), new ScaleUnit(-12, new String[]{"trillionth", "billionth"}), new ScaleUnit(-13, new String[]{"ten-trillionth", "ten-billionth"}), new ScaleUnit(-14, new String[]{"hundred-trillionth", "hundred-billionth"}), new ScaleUnit(-15, new String[]{"quadrillionth", "billiardth"}), new ScaleUnit(-16, new String[]{"ten-quadrillionth", "ten-billiardth"}), new ScaleUnit(-17, new String[]{"hundred-quadrillionth", "hundred-billiardth"}), new ScaleUnit(-18, new String[]{"quintillionth", "trillionth"}), new ScaleUnit(-19, new String[]{"ten-quintillionth", "ten-trillionth"}), new ScaleUnit(-20, new String[]{"hundred-quintillionth", "hundred-trillionth"}), new ScaleUnit(-21, new String[]{"sextillionth", "trilliardth"}), new ScaleUnit(-22, new String[]{"ten-sextillionth", "ten-trilliardth"}), new ScaleUnit(-23, new String[]{"hundred-sextillionth", "hundred-trilliardth"}), new ScaleUnit(-24, new String[]{"septillionth", "quadrillionth"}), new ScaleUnit(-25, new String[]{"ten-septillionth", "ten-quadrillionth"}), new ScaleUnit(-26, new String[]{"hundred-septillionth", "hundred-quadrillionth"})};
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0004J\u001a\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0002R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$DefaultProcessor;", "Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$AbstractProcessor;", "<init>", "()V", "processor", "getName", "", "value", "negative", "", "name", "getNumericFormattedString", "decimalValue", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultProcessor extends AbstractProcessor {

        @NotNull
        private static final String MINUS = "minus";

        @NotNull
        private static final String UNION_AND = "and";

        @NotNull
        private static final String ZERO_TOKEN = "zero";

        @NotNull
        private final AbstractProcessor processor = new CompositeBigProcessor(63);

        private final String getNumericFormattedString(String decimalValue, String name) {
            if (decimalValue != null) {
                String str = "";
                if (!Intrinsics.areEqual("", decimalValue)) {
                    int length = decimalValue.length();
                    for (int i = 0; i < length; i++) {
                        str = str + Constants.EMAIL_COMMUNICATION_PREFERENCE;
                    }
                    if (Intrinsics.areEqual(decimalValue, str)) {
                        return name + " and zero " + NumberToWordsUtils.INSTANCE.getSCALE().getName(-decimalValue.length());
                    }
                    return name + " and " + this.processor.getName(decimalValue) + " " + NumberToWordsUtils.INSTANCE.getSCALE().getName(-decimalValue.length());
                }
            }
            return name;
        }

        @Override // com.disney.wdpro.eservices_ui.commons.utils.NumberToWordsUtils.AbstractProcessor
        @NotNull
        public String getName(@Nullable String value) {
            boolean z;
            if (value == null) {
                return "";
            }
            String strSubstring = null;
            if (StringsKt.startsWith$default(value, "-", false, 2, (Object) null)) {
                z = true;
                value = value.substring(1);
                Intrinsics.checkNotNullExpressionValue(value, "substring(...)");
            } else {
                z = false;
            }
            String strSubstring2 = value;
            int iIndexOf$default = StringsKt.indexOf$default(strSubstring2, ".", 0, false, 6, (Object) null);
            if (iIndexOf$default >= 0) {
                strSubstring = strSubstring2.substring(iIndexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                strSubstring2 = strSubstring2.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            }
            return getNumericFormattedString(strSubstring, getName(z, this.processor.getName(strSubstring2)));
        }

        @NotNull
        protected final String getName(boolean negative, @NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            if (Intrinsics.areEqual("", name)) {
                return ZERO_TOKEN;
            }
            if (!negative) {
                return name;
            }
            return "minus " + name;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0002J\u001a\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0002R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$CurrencyProcessor;", "Lcom/disney/wdpro/eservices_ui/commons/utils/NumberToWordsUtils$AbstractProcessor;", "<init>", "()V", "processor", "getName", "", "value", CurrencyProcessor.MINUS, "", "name", "getCurrencyFormattedString", "decimalValue", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CurrencyProcessor extends AbstractProcessor {

        @NotNull
        private static final String AND = "and";

        @NotNull
        private static final String CENT = "cent";

        @NotNull
        private static final String CENTS = "cents";

        @NotNull
        private static final String COMMA = ",";

        @NotNull
        private static final String DOLLAR = "dollar";

        @NotNull
        private static final String DOLLARS = "dollars";

        @NotNull
        private static final String MINUS = "negative";

        @NotNull
        private static final String ONE = "one";

        @NotNull
        private static final String ONE_CENT = "01";

        @NotNull
        private static final String ZERO_TOKEN = "zero";

        @NotNull
        private final AbstractProcessor processor = new CompositeBigProcessor(63);

        private final String getCurrencyFormattedString(String decimalValue, String name) {
            if (decimalValue != null) {
                String str = "";
                if (!Intrinsics.areEqual("", decimalValue)) {
                    int length = decimalValue.length();
                    for (int i = 0; i < length; i++) {
                        str = str + Constants.EMAIL_COMMUNICATION_PREFERENCE;
                    }
                    String str2 = Intrinsics.areEqual(name, ONE) ? DOLLAR : DOLLARS;
                    String str3 = Intrinsics.areEqual(decimalValue, ONE_CENT) ? CENT : CENTS;
                    if (Intrinsics.areEqual(decimalValue, str)) {
                        return name + " " + str2;
                    }
                    return name + " " + str2 + " and " + this.processor.getName(decimalValue) + " " + str3;
                }
            }
            return name;
        }

        @Override // com.disney.wdpro.eservices_ui.commons.utils.NumberToWordsUtils.AbstractProcessor
        @NotNull
        public String getName(@Nullable String value) {
            boolean z;
            if (value == null) {
                return "";
            }
            String strReplace$default = StringsKt.replace$default(value, ",", "", false, 4, (Object) null);
            String strSubstring = null;
            if (StringsKt.startsWith$default(strReplace$default, "-", false, 2, (Object) null)) {
                z = true;
                strReplace$default = strReplace$default.substring(1);
                Intrinsics.checkNotNullExpressionValue(strReplace$default, "substring(...)");
            } else {
                z = false;
            }
            String strSubstring2 = strReplace$default;
            int iIndexOf$default = StringsKt.indexOf$default(strSubstring2, ".", 0, false, 6, (Object) null);
            if (iIndexOf$default >= 0) {
                strSubstring = strSubstring2.substring(iIndexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                strSubstring2 = strSubstring2.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            }
            return getCurrencyFormattedString(strSubstring, getName(z, this.processor.getName(strSubstring2)));
        }

        private final String getName(boolean negative, String name) {
            if (Intrinsics.areEqual("", name)) {
                return ZERO_TOKEN;
            }
            if (!negative) {
                return name;
            }
            return "negative " + name;
        }
    }
}
