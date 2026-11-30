package up;

import androidx.compose.foundation.layout.i3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.v;
import x3.w;

/* JADX INFO: renamed from: up.h, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B\u008a\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010,R2\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u00100\u001a\u0004\b1\u0010\u0019R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0014\u00100\u001a\u0004\b2\u0010\u0019R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0015\u00100\u001a\u0004\b3\u0010\u0019¨\u00064"}, d2 = {"Lup/h;", StringUtils.EMPTY, StringUtils.EMPTY, "minValue", "maxValue", "currentValue", "Landroidx/compose/ui/e;", "stepperButtonModifier", "Lx3/v;", "stepperCountFontSize", "Lx3/h;", "stepperSpace", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", StringUtils.EMPTY, "onChangeValue", StringUtils.EMPTY, "accessibilityMinus", "accessibilityPlus", "accessibilityQuantity", "<init>", "(IIILandroidx/compose/ui/e;JFLkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "I", "f", "e", "d", "Landroidx/compose/ui/e;", "h", "()Landroidx/compose/ui/e;", "J", "i", "()J", "F", "j", "()F", "Lkotlin/jvm/functions/Function1;", "g", "()Lkotlin/jvm/functions/Function1;", "Ljava/lang/String;", "a", "b", "c", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFnbStepperNumberPicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FnbStepperNumberPicker.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/stepper/FnbStepperNumberPickerModel\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,147:1\n113#2:148\n113#2:149\n*S KotlinDebug\n*F\n+ 1 FnbStepperNumberPicker.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/stepper/FnbStepperNumberPickerModel\n*L\n50#1:148\n52#1:149\n*E\n"})
public final /* data */ class FnbStepperNumberPickerModel {
    public static final int $stable = 0;

    @Nullable
    private final String accessibilityMinus;

    @Nullable
    private final String accessibilityPlus;

    @Nullable
    private final String accessibilityQuantity;
    private final int currentValue;
    private final int maxValue;
    private final int minValue;

    @NotNull
    private final Function1<Integer, Unit> onChangeValue;

    @NotNull
    private final androidx.compose.ui.e stepperButtonModifier;
    private final long stepperCountFontSize;
    private final float stepperSpace;

    public /* synthetic */ FnbStepperNumberPickerModel(int i, int i2, int i3, androidx.compose.ui.e eVar, long j, float f, Function1 function1, String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, eVar, j, f, function1, str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccessibilityMinus() {
        return this.accessibilityMinus;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAccessibilityPlus() {
        return this.accessibilityPlus;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getAccessibilityQuantity() {
        return this.accessibilityQuantity;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getCurrentValue() {
        return this.currentValue;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getMaxValue() {
        return this.maxValue;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FnbStepperNumberPickerModel)) {
            return false;
        }
        FnbStepperNumberPickerModel fnbStepperNumberPickerModel = (FnbStepperNumberPickerModel) other;
        return this.minValue == fnbStepperNumberPickerModel.minValue && this.maxValue == fnbStepperNumberPickerModel.maxValue && this.currentValue == fnbStepperNumberPickerModel.currentValue && Intrinsics.areEqual(this.stepperButtonModifier, fnbStepperNumberPickerModel.stepperButtonModifier) && v.e(this.stepperCountFontSize, fnbStepperNumberPickerModel.stepperCountFontSize) && x3.h.j(this.stepperSpace, fnbStepperNumberPickerModel.stepperSpace) && Intrinsics.areEqual(this.onChangeValue, fnbStepperNumberPickerModel.onChangeValue) && Intrinsics.areEqual(this.accessibilityMinus, fnbStepperNumberPickerModel.accessibilityMinus) && Intrinsics.areEqual(this.accessibilityPlus, fnbStepperNumberPickerModel.accessibilityPlus) && Intrinsics.areEqual(this.accessibilityQuantity, fnbStepperNumberPickerModel.accessibilityQuantity);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getMinValue() {
        return this.minValue;
    }

    @NotNull
    public final Function1<Integer, Unit> g() {
        return this.onChangeValue;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final androidx.compose.ui.e getStepperButtonModifier() {
        return this.stepperButtonModifier;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((Integer.hashCode(this.minValue) * 31) + Integer.hashCode(this.maxValue)) * 31) + Integer.hashCode(this.currentValue)) * 31) + this.stepperButtonModifier.hashCode()) * 31) + v.i(this.stepperCountFontSize)) * 31) + x3.h.k(this.stepperSpace)) * 31) + this.onChangeValue.hashCode()) * 31;
        String str = this.accessibilityMinus;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accessibilityPlus;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accessibilityQuantity;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getStepperCountFontSize() {
        return this.stepperCountFontSize;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final float getStepperSpace() {
        return this.stepperSpace;
    }

    @NotNull
    public String toString() {
        return "FnbStepperNumberPickerModel(minValue=" + this.minValue + ", maxValue=" + this.maxValue + ", currentValue=" + this.currentValue + ", stepperButtonModifier=" + this.stepperButtonModifier + ", stepperCountFontSize=" + v.k(this.stepperCountFontSize) + ", stepperSpace=" + x3.h.l(this.stepperSpace) + ", onChangeValue=" + this.onChangeValue + ", accessibilityMinus=" + this.accessibilityMinus + ", accessibilityPlus=" + this.accessibilityPlus + ", accessibilityQuantity=" + this.accessibilityQuantity + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private FnbStepperNumberPickerModel(int i, int i2, int i3, androidx.compose.ui.e eVar, long j, float f, Function1<? super Integer, Unit> function1, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(eVar, "stepperButtonModifier");
        Intrinsics.checkNotNullParameter(function1, "onChangeValue");
        this.minValue = i;
        this.maxValue = i2;
        this.currentValue = i3;
        this.stepperButtonModifier = eVar;
        this.stepperCountFontSize = j;
        this.stepperSpace = f;
        this.onChangeValue = function1;
        this.accessibilityMinus = str;
        this.accessibilityPlus = str2;
        this.accessibilityQuantity = str3;
    }

    public /* synthetic */ FnbStepperNumberPickerModel(int i, int i2, int i3, androidx.compose.ui.e eVar, long j, float f, Function1 function1, String str, String str2, String str3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? Integer.MIN_VALUE : i, (i4 & 2) != 0 ? Integer.MAX_VALUE : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? i3.r(androidx.compose.ui.e.a, x3.h.h(40)) : eVar, (i4 & 16) != 0 ? w.i(38) : j, (i4 & 32) != 0 ? x3.h.h(1) : f, function1, (i4 & 128) != 0 ? null : str, (i4 & 256) != 0 ? null : str2, (i4 & 512) != 0 ? null : str3, null);
    }
}
