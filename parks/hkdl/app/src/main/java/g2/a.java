package g2;

import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.a2;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.i1;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.j1;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.l1;
import androidx.compose.ui.graphics.m;
import androidx.compose.ui.graphics.t0;
import androidx.compose.ui.graphics.x;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.graphics.z1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.PublishedApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001_B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJG\u0010\u0017\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018JE\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJg\u0010%\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b%\u0010&Ji\u0010'\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u00020\u0019*\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b)\u0010*J]\u0010/\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b/\u00100J]\u00101\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b1\u00102JK\u00106\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b6\u00107JK\u00108\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b8\u00109JC\u0010<\u001a\u00020.2\u0006\u0010;\u001a\u00020:2\u0006\u00103\u001a\u00020+2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b<\u0010=Jc\u0010D\u001a\u00020.2\u0006\u0010;\u001a\u00020:2\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020>2\u0006\u0010C\u001a\u00020@2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\bD\u0010EJS\u0010H\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\u0006\u0010G\u001a\u00020F2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bH\u0010IJS\u0010J\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\u0006\u0010G\u001a\u00020F2\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bJ\u0010KJK\u0010N\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010L\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020+2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bN\u0010OJK\u0010P\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010L\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020+2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bP\u0010QJc\u0010V\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010R\u001a\u00020\u000f2\u0006\u0010S\u001a\u00020\u000f2\u0006\u0010U\u001a\u00020T2\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bV\u0010WJC\u0010Z\u001a\u00020.2\u0006\u0010Y\u001a\u00020X2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bZ\u0010[JC\u0010\\\u001a\u00020.2\u0006\u0010Y\u001a\u00020X2\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\\\u0010]R \u0010d\u001a\u00020^8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b_\u0010`\u0012\u0004\bc\u0010\u0003\u001a\u0004\ba\u0010bR\u001a\u0010j\u001a\u00020e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u0018\u0010m\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010o\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010lR\u0014\u0010s\u001a\u00020p8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bq\u0010rR\u0014\u0010v\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bt\u0010uR\u0014\u0010x\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bw\u0010u¨\u0006y"}, d2 = {"Lg2/a;", "Lg2/f;", "<init>", "()V", "Landroidx/compose/ui/graphics/i1;", "N", "()Landroidx/compose/ui/graphics/i1;", "O", "Lg2/g;", "drawStyle", "R", "(Lg2/g;)Landroidx/compose/ui/graphics/i1;", "Landroidx/compose/ui/graphics/a0;", "brush", "style", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/x;", "blendMode", "Landroidx/compose/ui/graphics/t0;", "filterQuality", "q", "(Landroidx/compose/ui/graphics/a0;Lg2/g;FLandroidx/compose/ui/graphics/j0;II)Landroidx/compose/ui/graphics/i1;", "Landroidx/compose/ui/graphics/i0;", "color", "e", "(JLg2/g;FLandroidx/compose/ui/graphics/j0;II)Landroidx/compose/ui/graphics/i1;", "strokeWidth", "miter", "Landroidx/compose/ui/graphics/z1;", "cap", "Landroidx/compose/ui/graphics/a2;", "join", "Landroidx/compose/ui/graphics/l1;", "pathEffect", "u", "(JFFIILandroidx/compose/ui/graphics/l1;FLandroidx/compose/ui/graphics/j0;II)Landroidx/compose/ui/graphics/i1;", "C", "(Landroidx/compose/ui/graphics/a0;FFIILandroidx/compose/ui/graphics/l1;FLandroidx/compose/ui/graphics/j0;II)Landroidx/compose/ui/graphics/i1;", "K", "(JF)J", "Le2/e;", "start", "end", "", "Y1", "(Landroidx/compose/ui/graphics/a0;JJFILandroidx/compose/ui/graphics/l1;FLandroidx/compose/ui/graphics/j0;I)V", "r0", "(JJJFILandroidx/compose/ui/graphics/l1;FLandroidx/compose/ui/graphics/j0;I)V", "topLeft", "Le2/k;", "size", "G0", "(Landroidx/compose/ui/graphics/a0;JJFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "S1", "(JJJFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/z0;", "image", "O0", "(Landroidx/compose/ui/graphics/z0;JFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "Lu3/n;", "srcOffset", "Lu3/r;", "srcSize", "dstOffset", "dstSize", "X1", "(Landroidx/compose/ui/graphics/z0;JJJJFLg2/g;Landroidx/compose/ui/graphics/j0;II)V", "Le2/a;", "cornerRadius", "D1", "(Landroidx/compose/ui/graphics/a0;JJJFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "k1", "(JJJJLg2/g;FLandroidx/compose/ui/graphics/j0;I)V", "radius", "center", "e1", "(Landroidx/compose/ui/graphics/a0;FJFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "N0", "(JFJFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "startAngle", "sweepAngle", "", "useCenter", "d0", "(JFFZJJFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/k1;", "path", "X", "(Landroidx/compose/ui/graphics/k1;JFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "s0", "(Landroidx/compose/ui/graphics/k1;Landroidx/compose/ui/graphics/a0;FLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "Lg2/a$a;", "a", "Lg2/a$a;", "J", "()Lg2/a$a;", "getDrawParams$annotations", "drawParams", "Lg2/d;", "b", "Lg2/d;", "E0", "()Lg2/d;", "drawContext", "c", "Landroidx/compose/ui/graphics/i1;", "fillPaint", "d", "strokePaint", "Lu3/t;", "getLayoutDirection", "()Lu3/t;", "layoutDirection", "getDensity", "()F", "density", "R1", "fontScale", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCanvasDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,776:1\n65#2:777\n69#2:780\n65#2:783\n69#2:787\n65#2:791\n69#2:794\n65#2:797\n69#2:801\n65#2:805\n69#2:808\n65#2:811\n69#2:815\n65#2:825\n69#2:828\n65#2:831\n69#2:835\n65#2:845\n69#2:848\n65#2:851\n69#2:855\n65#2:859\n69#2:862\n65#2:865\n69#2:869\n65#2:873\n69#2:876\n65#2:879\n69#2:883\n65#2:887\n69#2:890\n65#2:893\n69#2:897\n60#3:778\n70#3:781\n60#3:784\n70#3:788\n60#3:792\n70#3:795\n60#3:798\n70#3:802\n60#3:806\n70#3:809\n60#3:812\n70#3:816\n60#3:820\n70#3:823\n60#3:826\n70#3:829\n60#3:832\n70#3:836\n60#3:840\n70#3:843\n60#3:846\n70#3:849\n60#3:852\n70#3:856\n60#3:860\n70#3:863\n60#3:866\n70#3:870\n60#3:874\n70#3:877\n60#3:880\n70#3:884\n60#3:888\n70#3:891\n60#3:894\n70#3:898\n22#4:779\n22#4:782\n22#4:785\n22#4:789\n22#4:793\n22#4:796\n22#4:799\n22#4:803\n22#4:807\n22#4:810\n22#4:813\n22#4:817\n22#4:821\n22#4:824\n22#4:827\n22#4:830\n22#4:833\n22#4:837\n22#4:841\n22#4:844\n22#4:847\n22#4:850\n22#4:853\n22#4:857\n22#4:861\n22#4:864\n22#4:867\n22#4:871\n22#4:875\n22#4:878\n22#4:881\n22#4:885\n22#4:889\n22#4:892\n22#4:895\n22#4:899\n57#5:786\n61#5:790\n57#5:800\n61#5:804\n57#5:814\n61#5:818\n57#5:834\n61#5:838\n57#5:854\n61#5:858\n57#5:868\n61#5:872\n57#5:882\n61#5:886\n57#5:896\n61#5:900\n48#6:819\n53#6:822\n48#6:839\n53#6:842\n1#7:901\n*S KotlinDebug\n*F\n+ 1 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n*L\n177#1:777\n178#1:780\n179#1:783\n180#1:787\n195#1:791\n196#1:794\n197#1:797\n198#1:801\n283#1:805\n284#1:808\n285#1:811\n286#1:815\n304#1:825\n305#1:828\n306#1:831\n307#1:835\n356#1:845\n357#1:848\n358#1:851\n359#1:855\n374#1:859\n375#1:862\n376#1:865\n377#1:869\n395#1:873\n396#1:876\n397#1:879\n398#1:883\n419#1:887\n420#1:890\n421#1:893\n422#1:897\n177#1:778\n178#1:781\n179#1:784\n180#1:788\n195#1:792\n196#1:795\n197#1:798\n198#1:802\n283#1:806\n284#1:809\n285#1:812\n286#1:816\n287#1:820\n288#1:823\n304#1:826\n305#1:829\n306#1:832\n307#1:836\n308#1:840\n309#1:843\n356#1:846\n357#1:849\n358#1:852\n359#1:856\n374#1:860\n375#1:863\n376#1:866\n377#1:870\n395#1:874\n396#1:877\n397#1:880\n398#1:884\n419#1:888\n420#1:891\n421#1:894\n422#1:898\n177#1:779\n178#1:782\n179#1:785\n180#1:789\n195#1:793\n196#1:796\n197#1:799\n198#1:803\n283#1:807\n284#1:810\n285#1:813\n286#1:817\n287#1:821\n288#1:824\n304#1:827\n305#1:830\n306#1:833\n307#1:837\n308#1:841\n309#1:844\n356#1:847\n357#1:850\n358#1:853\n359#1:857\n374#1:861\n375#1:864\n376#1:867\n377#1:871\n395#1:875\n396#1:878\n397#1:881\n398#1:885\n419#1:889\n420#1:892\n421#1:895\n422#1:899\n179#1:786\n180#1:790\n197#1:800\n198#1:804\n285#1:814\n286#1:818\n306#1:834\n307#1:838\n358#1:854\n359#1:858\n376#1:868\n377#1:872\n397#1:882\n398#1:886\n421#1:896\n422#1:900\n287#1:819\n288#1:822\n308#1:839\n309#1:842\n*E\n"})
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DrawParams drawParams = new DrawParams(null, null, null, 0, 15, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final d drawContext = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private i1 fillPaint;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private i1 strokePaint;

    /* JADX INFO: renamed from: g2.a$a, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010%R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010)R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010*\u001a\u0004\b+\u0010\u0013\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Lg2/a$a;", "", "Lu3/d;", "density", "Lu3/t;", "layoutDirection", "Landroidx/compose/ui/graphics/c0;", "canvas", "Le2/k;", "size", "<init>", "(Lu3/d;Lu3/t;Landroidx/compose/ui/graphics/c0;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()Lu3/d;", "b", "()Lu3/t;", "c", "()Landroidx/compose/ui/graphics/c0;", "d", "()J", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lu3/d;", "f", "j", "(Lu3/d;)V", "Lu3/t;", "g", "k", "(Lu3/t;)V", "Landroidx/compose/ui/graphics/c0;", "e", "i", "(Landroidx/compose/ui/graphics/c0;)V", "J", "h", "l", "(J)V", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @PublishedApi
    public static final /* data */ class DrawParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private u3.d density;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private t layoutDirection;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private c0 canvas;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private long size;

        public /* synthetic */ DrawParams(u3.d dVar, t tVar, c0 c0Var, long j6, DefaultConstructorMarker defaultConstructorMarker) {
            this(dVar, tVar, c0Var, j6);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final u3.d getDensity() {
            return this.density;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final t getLayoutDirection() {
            return this.layoutDirection;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c0 getCanvas() {
            return this.canvas;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        public final c0 e() {
            return this.canvas;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DrawParams)) {
                return false;
            }
            DrawParams drawParams = (DrawParams) other;
            return Intrinsics.areEqual(this.density, drawParams.density) && this.layoutDirection == drawParams.layoutDirection && Intrinsics.areEqual(this.canvas, drawParams.canvas) && e2.k.f(this.size, drawParams.size);
        }

        public final u3.d f() {
            return this.density;
        }

        public final t g() {
            return this.layoutDirection;
        }

        public final long h() {
            return this.size;
        }

        public int hashCode() {
            return (((((this.density.hashCode() * 31) + this.layoutDirection.hashCode()) * 31) + this.canvas.hashCode()) * 31) + e2.k.j(this.size);
        }

        public final void i(c0 c0Var) {
            this.canvas = c0Var;
        }

        public final void j(u3.d dVar) {
            this.density = dVar;
        }

        public final void k(t tVar) {
            this.layoutDirection = tVar;
        }

        public final void l(long j6) {
            this.size = j6;
        }

        public String toString() {
            return "DrawParams(density=" + this.density + ", layoutDirection=" + this.layoutDirection + ", canvas=" + this.canvas + ", size=" + ((Object) e2.k.l(this.size)) + ')';
        }

        private DrawParams(u3.d dVar, t tVar, c0 c0Var, long j6) {
            this.density = dVar;
            this.layoutDirection = tVar;
            this.canvas = c0Var;
            this.size = j6;
        }

        public /* synthetic */ DrawParams(u3.d dVar, t tVar, c0 c0Var, long j6, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this((i6 & 1) != 0 ? e.a() : dVar, (i6 & 2) != 0 ? t.Ltr : tVar, (i6 & 4) != 0 ? i.f15661a : c0Var, (i6 & 8) != 0 ? e2.k.INSTANCE.b() : j6, null);
        }
    }

    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00178V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010!\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u001c8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010'\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\"8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, d2 = {"g2/a$b", "Lg2/d;", "Lg2/h;", "a", "Lg2/h;", "i", "()Lg2/h;", "transform", "Lh2/c;", "b", "Lh2/c;", "g", "()Lh2/c;", "h", "(Lh2/c;)V", "graphicsLayer", "Landroidx/compose/ui/graphics/c0;", "value", "e", "()Landroidx/compose/ui/graphics/c0;", "j", "(Landroidx/compose/ui/graphics/c0;)V", "canvas", "Le2/k;", "()J", "f", "(J)V", "size", "Lu3/t;", "getLayoutDirection", "()Lu3/t;", "c", "(Lu3/t;)V", "layoutDirection", "Lu3/d;", "getDensity", "()Lu3/d;", "d", "(Lu3/d;)V", "density", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final h transform = g2.b.b(this);

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private h2.c graphicsLayer;

        b() {
        }

        @Override // g2.d
        public long b() {
            return a.this.getDrawParams().h();
        }

        @Override // g2.d
        public void c(t tVar) {
            a.this.getDrawParams().k(tVar);
        }

        @Override // g2.d
        public void d(u3.d dVar) {
            a.this.getDrawParams().j(dVar);
        }

        @Override // g2.d
        public c0 e() {
            return a.this.getDrawParams().e();
        }

        @Override // g2.d
        public void f(long j6) {
            a.this.getDrawParams().l(j6);
        }

        @Override // g2.d
        /* JADX INFO: renamed from: g, reason: from getter */
        public h2.c getGraphicsLayer() {
            return this.graphicsLayer;
        }

        @Override // g2.d
        public u3.d getDensity() {
            return a.this.getDrawParams().f();
        }

        @Override // g2.d
        public t getLayoutDirection() {
            return a.this.getDrawParams().g();
        }

        @Override // g2.d
        public void h(h2.c cVar) {
            this.graphicsLayer = cVar;
        }

        @Override // g2.d
        /* JADX INFO: renamed from: i, reason: from getter */
        public h getTransform() {
            return this.transform;
        }

        @Override // g2.d
        public void j(c0 c0Var) {
            a.this.getDrawParams().i(c0Var);
        }
    }

    private final i1 C(a0 brush, float strokeWidth, float miter, int cap, int join, l1 pathEffect, float alpha, j0 colorFilter, int blendMode, int filterQuality) {
        i1 i1VarO = O();
        if (brush != null) {
            brush.a(b(), i1VarO, alpha);
        } else if (i1VarO.a() != alpha) {
            i1VarO.c(alpha);
        }
        if (!Intrinsics.areEqual(i1VarO.getInternalColorFilter(), colorFilter)) {
            i1VarO.f(colorFilter);
        }
        if (!x.G(i1VarO.get_blendMode(), blendMode)) {
            i1VarO.d(blendMode);
        }
        if (i1VarO.w() != strokeWidth) {
            i1VarO.v(strokeWidth);
        }
        if (i1VarO.q() != miter) {
            i1VarO.t(miter);
        }
        if (!z1.e(i1VarO.m(), cap)) {
            i1VarO.k(cap);
        }
        if (!a2.e(i1VarO.p(), join)) {
            i1VarO.n(join);
        }
        if (!Intrinsics.areEqual(i1VarO.getPathEffect(), pathEffect)) {
            i1VarO.x(pathEffect);
        }
        if (!t0.f(i1VarO.A(), filterQuality)) {
            i1VarO.l(filterQuality);
        }
        return i1VarO;
    }

    static /* synthetic */ i1 F(a aVar, a0 a0Var, float f6, float f7, int i6, int i7, l1 l1Var, float f8, j0 j0Var, int i8, int i9, int i10, Object obj) {
        return aVar.C(a0Var, f6, f7, i6, i7, l1Var, f8, j0Var, i8, (i10 & 512) != 0 ? f.INSTANCE.b() : i9);
    }

    private final long K(long j6, float f6) {
        return f6 == 1.0f ? j6 : i0.p(j6, i0.s(j6) * f6, 0.0f, 0.0f, 0.0f, 14, null);
    }

    private final i1 N() {
        i1 i1Var = this.fillPaint;
        if (i1Var != null) {
            return i1Var;
        }
        i1 i1VarA = m.a();
        i1VarA.u(j1.INSTANCE.a());
        this.fillPaint = i1VarA;
        return i1VarA;
    }

    private final i1 O() {
        i1 i1Var = this.strokePaint;
        if (i1Var != null) {
            return i1Var;
        }
        i1 i1VarA = m.a();
        i1VarA.u(j1.INSTANCE.b());
        this.strokePaint = i1VarA;
        return i1VarA;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final i1 R(g drawStyle) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(drawStyle, j.f15662a)) {
            return N();
        }
        if (!(drawStyle instanceof Stroke)) {
            throw new NoWhenBranchMatchedException();
        }
        i1 i1VarO = O();
        Stroke stroke = (Stroke) drawStyle;
        if (i1VarO.w() != stroke.getWidth()) {
            i1VarO.v(stroke.getWidth());
        }
        if (!z1.e(i1VarO.m(), stroke.getCap())) {
            i1VarO.k(stroke.getCap());
        }
        if (i1VarO.q() != stroke.getMiter()) {
            i1VarO.t(stroke.getMiter());
        }
        if (!a2.e(i1VarO.p(), stroke.getJoin())) {
            i1VarO.n(stroke.getJoin());
        }
        if (!Intrinsics.areEqual(i1VarO.getPathEffect(), stroke.getPathEffect())) {
            i1VarO.x(stroke.getPathEffect());
        }
        return i1VarO;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final i1 e(long color, g style, float alpha, j0 colorFilter, int blendMode, int filterQuality) throws NoWhenBranchMatchedException {
        i1 i1VarR = R(style);
        long jK = K(color, alpha);
        if (!i0.r(i1VarR.g(), jK)) {
            i1VarR.o(jK);
        }
        if (i1VarR.getInternalShader() != null) {
            i1VarR.z(null);
        }
        if (!Intrinsics.areEqual(i1VarR.getInternalColorFilter(), colorFilter)) {
            i1VarR.f(colorFilter);
        }
        if (!x.G(i1VarR.get_blendMode(), blendMode)) {
            i1VarR.d(blendMode);
        }
        if (!t0.f(i1VarR.A(), filterQuality)) {
            i1VarR.l(filterQuality);
        }
        return i1VarR;
    }

    static /* synthetic */ i1 j(a aVar, long j6, g gVar, float f6, j0 j0Var, int i6, int i7, int i8, Object obj) {
        return aVar.e(j6, gVar, f6, j0Var, i6, (i8 & 32) != 0 ? f.INSTANCE.b() : i7);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final i1 q(a0 brush, g style, float alpha, j0 colorFilter, int blendMode, int filterQuality) throws NoWhenBranchMatchedException {
        i1 i1VarR = R(style);
        if (brush != null) {
            brush.a(b(), i1VarR, alpha);
        } else {
            if (i1VarR.getInternalShader() != null) {
                i1VarR.z(null);
            }
            long jG = i1VarR.g();
            i0.Companion companion = i0.INSTANCE;
            if (!i0.r(jG, companion.a())) {
                i1VarR.o(companion.a());
            }
            if (i1VarR.a() != alpha) {
                i1VarR.c(alpha);
            }
        }
        if (!Intrinsics.areEqual(i1VarR.getInternalColorFilter(), colorFilter)) {
            i1VarR.f(colorFilter);
        }
        if (!x.G(i1VarR.get_blendMode(), blendMode)) {
            i1VarR.d(blendMode);
        }
        if (!t0.f(i1VarR.A(), filterQuality)) {
            i1VarR.l(filterQuality);
        }
        return i1VarR;
    }

    static /* synthetic */ i1 t(a aVar, a0 a0Var, g gVar, float f6, j0 j0Var, int i6, int i7, int i8, Object obj) {
        if ((i8 & 32) != 0) {
            i7 = f.INSTANCE.b();
        }
        return aVar.q(a0Var, gVar, f6, j0Var, i6, i7);
    }

    private final i1 u(long color, float strokeWidth, float miter, int cap, int join, l1 pathEffect, float alpha, j0 colorFilter, int blendMode, int filterQuality) {
        i1 i1VarO = O();
        long jK = K(color, alpha);
        if (!i0.r(i1VarO.g(), jK)) {
            i1VarO.o(jK);
        }
        if (i1VarO.getInternalShader() != null) {
            i1VarO.z(null);
        }
        if (!Intrinsics.areEqual(i1VarO.getInternalColorFilter(), colorFilter)) {
            i1VarO.f(colorFilter);
        }
        if (!x.G(i1VarO.get_blendMode(), blendMode)) {
            i1VarO.d(blendMode);
        }
        if (i1VarO.w() != strokeWidth) {
            i1VarO.v(strokeWidth);
        }
        if (i1VarO.q() != miter) {
            i1VarO.t(miter);
        }
        if (!z1.e(i1VarO.m(), cap)) {
            i1VarO.k(cap);
        }
        if (!a2.e(i1VarO.p(), join)) {
            i1VarO.n(join);
        }
        if (!Intrinsics.areEqual(i1VarO.getPathEffect(), pathEffect)) {
            i1VarO.x(pathEffect);
        }
        if (!t0.f(i1VarO.A(), filterQuality)) {
            i1VarO.l(filterQuality);
        }
        return i1VarO;
    }

    static /* synthetic */ i1 x(a aVar, long j6, float f6, float f7, int i6, int i7, l1 l1Var, float f8, j0 j0Var, int i8, int i9, int i10, Object obj) {
        return aVar.u(j6, f6, f7, i6, i7, l1Var, f8, j0Var, i8, (i10 & 512) != 0 ? f.INSTANCE.b() : i9);
    }

    @Override // g2.f
    public void D1(a0 brush, long topLeft, long size, long cornerRadius, float alpha, g style, j0 colorFilter, int blendMode) {
        int i6 = (int) (topLeft >> 32);
        int i7 = (int) (topLeft & 4294967295L);
        this.drawParams.e().z(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i6) + Float.intBitsToFloat((int) (size >> 32)), Float.intBitsToFloat(i7) + Float.intBitsToFloat((int) (size & 4294967295L)), Float.intBitsToFloat((int) (cornerRadius >> 32)), Float.intBitsToFloat((int) (cornerRadius & 4294967295L)), t(this, brush, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // g2.f
    /* JADX INFO: renamed from: E0, reason: from getter */
    public d getDrawContext() {
        return this.drawContext;
    }

    @Override // g2.f
    public void G0(a0 brush, long topLeft, long size, float alpha, g style, j0 colorFilter, int blendMode) {
        int i6 = (int) (topLeft >> 32);
        int i7 = (int) (topLeft & 4294967295L);
        this.drawParams.e().k(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i6) + Float.intBitsToFloat((int) (size >> 32)), Float.intBitsToFloat(i7) + Float.intBitsToFloat((int) (size & 4294967295L)), t(this, brush, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final DrawParams getDrawParams() {
        return this.drawParams;
    }

    @Override // g2.f
    public void N0(long color, float radius, long center, float alpha, g style, j0 colorFilter, int blendMode) {
        this.drawParams.e().y(center, radius, j(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // g2.f
    public void O0(z0 image, long topLeft, float alpha, g style, j0 colorFilter, int blendMode) {
        this.drawParams.e().l(image, topLeft, t(this, null, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // u3.l
    /* JADX INFO: renamed from: R1 */
    public float getFontScale() {
        return this.drawParams.f().getFontScale();
    }

    @Override // g2.f
    public void S1(long color, long topLeft, long size, float alpha, g style, j0 colorFilter, int blendMode) {
        int i6 = (int) (topLeft >> 32);
        int i7 = (int) (topLeft & 4294967295L);
        this.drawParams.e().k(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i6) + Float.intBitsToFloat((int) (size >> 32)), Float.intBitsToFloat(i7) + Float.intBitsToFloat((int) (size & 4294967295L)), j(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // g2.f
    public void X(k1 path, long color, float alpha, g style, j0 colorFilter, int blendMode) {
        this.drawParams.e().x(path, j(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // g2.f
    public void X1(z0 image, long srcOffset, long srcSize, long dstOffset, long dstSize, float alpha, g style, j0 colorFilter, int blendMode, int filterQuality) {
        this.drawParams.e().f(image, srcOffset, srcSize, dstOffset, dstSize, q(null, style, alpha, colorFilter, blendMode, filterQuality));
    }

    @Override // g2.f
    public void Y1(a0 brush, long start, long end, float strokeWidth, int cap, l1 pathEffect, float alpha, j0 colorFilter, int blendMode) {
        this.drawParams.e().r(start, end, F(this, brush, strokeWidth, 4.0f, cap, a2.INSTANCE.b(), pathEffect, alpha, colorFilter, blendMode, 0, 512, null));
    }

    @Override // g2.f
    public void d0(long color, float startAngle, float sweepAngle, boolean useCenter, long topLeft, long size, float alpha, g style, j0 colorFilter, int blendMode) {
        int i6 = (int) (topLeft >> 32);
        int i7 = (int) (topLeft & 4294967295L);
        this.drawParams.e().h(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i6) + Float.intBitsToFloat((int) (size >> 32)), Float.intBitsToFloat(i7) + Float.intBitsToFloat((int) (size & 4294967295L)), startAngle, sweepAngle, useCenter, j(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // g2.f
    public void e1(a0 brush, float radius, long center, float alpha, g style, j0 colorFilter, int blendMode) {
        this.drawParams.e().y(center, radius, t(this, brush, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // u3.d
    public float getDensity() {
        return this.drawParams.f().getDensity();
    }

    @Override // g2.f
    public t getLayoutDirection() {
        return this.drawParams.g();
    }

    @Override // g2.f
    public void k1(long color, long topLeft, long size, long cornerRadius, g style, float alpha, j0 colorFilter, int blendMode) {
        int i6 = (int) (topLeft >> 32);
        int i7 = (int) (topLeft & 4294967295L);
        this.drawParams.e().z(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i6) + Float.intBitsToFloat((int) (size >> 32)), Float.intBitsToFloat(i7) + Float.intBitsToFloat((int) (size & 4294967295L)), Float.intBitsToFloat((int) (cornerRadius >> 32)), Float.intBitsToFloat((int) (cornerRadius & 4294967295L)), j(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // g2.f
    public void r0(long color, long start, long end, float strokeWidth, int cap, l1 pathEffect, float alpha, j0 colorFilter, int blendMode) {
        this.drawParams.e().r(start, end, x(this, color, strokeWidth, 4.0f, cap, a2.INSTANCE.b(), pathEffect, alpha, colorFilter, blendMode, 0, 512, null));
    }

    @Override // g2.f
    public void s0(k1 path, a0 brush, float alpha, g style, j0 colorFilter, int blendMode) {
        this.drawParams.e().x(path, t(this, brush, style, alpha, colorFilter, blendMode, 0, 32, null));
    }
}
