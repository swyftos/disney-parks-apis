package a1;

import com.baidu.location.LocationConst;
import g3.x2;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l3.CommitTextCommand;
import l3.SetSelectionCommand;
import l3.TextFieldValue;
import p009o0.z4;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\f*\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00142\u0019\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\u0002\b\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0011\u0010#\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001d¨\u0006$"}, d2 = {"La1/k1;", "La1/j;", "Ll3/t0;", "currentValue", "Ll3/i0;", "offsetMapping", "Lo0/z4;", "layoutResultProxy", "La1/n2;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "<init>", "(Ll3/t0;Ll3/i0;Lo0/z4;La1/n2;)V", "", "pagesAmount", "b0", "(Lo0/z4;I)I", "Lkotlin/Function1;", "Ll3/j;", "Lkotlin/ExtensionFunctionType;", "or", "", "Z", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "d0", "()La1/k1;", "c0", "j", "Ll3/t0;", "getCurrentValue", "()Ll3/t0;", "k", "Lo0/z4;", "getLayoutResultProxy", "()Lo0/z4;", "a0", "value", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextPreparedSelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/selection/TextFieldPreparedSelection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TextPreparedSelection.kt\nandroidx/compose/foundation/text/selection/BaseTextPreparedSelection\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,413:1\n1#2:414\n75#3,7:415\n75#3,7:422\n61#4:429\n70#5:430\n53#5,3:433\n22#6:431\n30#7:432\n*S KotlinDebug\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/selection/TextFieldPreparedSelection\n*L\n392#1:415,7\n395#1:422,7\n409#1:429\n409#1:430\n410#1:433,3\n409#1:431\n410#1:432\n*E\n"})
public final class k1 extends j<k1> {

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final TextFieldValue currentValue;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final z4 layoutResultProxy;

    public k1(TextFieldValue textFieldValue, l3.i0 i0Var, z4 z4Var, n2 n2Var) {
        super(textFieldValue.getText(), textFieldValue.getSelection(), z4Var != null ? z4Var.getValue() : null, i0Var, n2Var, null);
        this.currentValue = textFieldValue;
        this.layoutResultProxy = z4Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    private final int b0(z4 z4Var, int i6) {
        e2.g gVarA;
        u2.r innerTextFieldCoordinates = z4Var.getInnerTextFieldCoordinates();
        if (innerTextFieldCoordinates != null) {
            u2.r decorationBoxCoordinates = z4Var.getDecorationBoxCoordinates();
            gVarA = decorationBoxCoordinates != null ? u2.r.T(decorationBoxCoordinates, innerTextFieldCoordinates, false, 2, null) : null;
            if (gVarA == null) {
                gVarA = e2.g.INSTANCE.a();
            }
        } else {
            gVarA = e2.g.INSTANCE.a();
        }
        e2.g gVarE = z4Var.getValue().e(getOffsetMapping().b(x2.i(this.currentValue.getSelection())));
        return getOffsetMapping().a(z4Var.getValue().x(e2.e.e((((long) Float.floatToRawIntBits(gVarE.getLeft())) << 32) | (((long) Float.floatToRawIntBits(gVarE.getTop() + (Float.intBitsToFloat((int) (gVarA.k() & 4294967295L)) * i6))) & 4294967295L))));
    }

    public final List<l3.j> Z(Function1<? super k1, ? extends l3.j> or) {
        if (!x2.h(getSelection())) {
            return CollectionsKt.listOf(new l3.j[]{new CommitTextCommand("", 0), new SetSelectionCommand(x2.l(getSelection()), x2.l(getSelection()))});
        }
        l3.j jVar = (l3.j) or.invoke(this);
        if (jVar != null) {
            return CollectionsKt.listOf(jVar);
        }
        return null;
    }

    public final TextFieldValue a0() {
        return TextFieldValue.h(this.currentValue, getAnnotatedString(), getSelection(), null, 4, null);
    }

    public final k1 c0() {
        z4 z4Var;
        if (x().length() > 0 && (z4Var = this.layoutResultProxy) != null) {
            U(b0(z4Var, 1));
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final k1 d0() {
        z4 z4Var;
        if (x().length() > 0 && (z4Var = this.layoutResultProxy) != null) {
            U(b0(z4Var, -1));
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }
}
