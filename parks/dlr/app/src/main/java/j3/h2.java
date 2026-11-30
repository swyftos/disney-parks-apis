package j3;

import androidx.compose.ui.graphics.Shadow;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.FontWeight;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q3.LocaleList;
import u3.LineHeightStyle;
import u3.TextGeometricTransform;
import u3.TextIndent;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000Ð\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\t\u001a\u00020\b\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000\"\u0004\b\u0001\u0010\u0002\"\u0004\b\u0002\u0010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0080\u0001\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\b2.\u0010\u000f\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0004\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u000b¢\u0006\u0002\b\u000e2#\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0004\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\"&\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\".\u0010 \u001a\u001c\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u001e0\u001d\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019\".\u0010$\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u001e\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\f\n\u0004\b!\u0010\u0019\u0012\u0004\b\"\u0010#\" \u0010'\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0019\"&\u0010+\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\f\n\u0004\b)\u0010\u0019\u0012\u0004\b*\u0010#\" \u0010.\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0019\" \u00101\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010\u0019\"&\u00105\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\b0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u0010\u0019\u001a\u0004\b4\u0010\u001b\"&\u00109\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\b0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u0010\u0019\u001a\u0004\b8\u0010\u001b\"&\u0010=\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\b0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u0010\u0019\u001a\u0004\b<\u0010\u001b\" \u0010@\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0019\" \u0010C\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010\u0019\" \u0010F\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010\u0019\" \u0010I\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010\u0019\" \u0010L\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010\u0019\" \u0010O\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010\u0019\" \u0010R\u001a\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010\u0019\" \u0010V\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020\b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010U\" \u0010Y\u001a\u000e\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010U\" \u0010\\\u001a\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010U\" \u0010_\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010\u0019\" \u0010b\u001a\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010\u0019\" \u0010e\u001a\u000e\u0012\u0004\u0012\u00020c\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010\u0019\"$\u0010i\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\b0\u0000*\u00020f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bg\u0010h\"$\u0010i\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\b0\u0000*\u00020j8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bk\u0010l\"$\u0010i\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\b0\u0000*\u00020m8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bn\u0010o\"$\u0010i\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\b0\u0000*\u00020p8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bq\u0010r\"$\u0010i\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\b0\u0000*\u00020s8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bt\u0010u\"$\u0010i\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020\b0\u0000*\u00020v8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bw\u0010x\"$\u0010i\u001a\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\b0\u0000*\u00020y8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{\"$\u0010i\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020\b0\u0000*\u00020|8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~\"&\u0010i\u001a\u000e\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\b0\u0000*\u00020\u007f8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"'\u0010i\u001a\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\b0\u0000*\u00030\u0082\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"'\u0010i\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020\b0\u0000*\u00030\u0085\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"'\u0010i\u001a\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020\b0\u0000*\u00030\u0088\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"'\u0010i\u001a\u000e\u0012\u0004\u0012\u00020c\u0012\u0004\u0012\u00020\b0\u0000*\u00030\u008b\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001¨\u0006\u008e\u0001"}, d2 = {"Lx1/z;", "T", "Original", "Saveable", "value", "saver", "Lx1/d0;", "scope", "", "a1", "(Ljava/lang/Object;Lx1/z;Lx1/d0;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Lkotlin/ExtensionFunctionType;", "save", "Lkotlin/Function1;", "restore", "Lj3/a0;", "m0", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Lj3/a0;", "Z0", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lj3/e;", "a", "Lx1/z;", "L0", "()Lx1/z;", "AnnotatedStringSaver", "", "Lj3/e$d;", "b", "AnnotationRangeListSaver", "c", "getAnnotationRangeSaver$annotations", "()V", "AnnotationRangeSaver", "Lj3/k3;", "d", "VerbatimTtsAnnotationSaver", "Lj3/j3;", "e", "getUrlAnnotationSaver$annotations", "UrlAnnotationSaver", "Lj3/p$b;", "f", "LinkSaver", "Lj3/p$a;", "g", "ClickableSaver", "Lj3/h0;", "h", "getParagraphStyleSaver", "ParagraphStyleSaver", "Lj3/p2;", "i", "getSpanStyleSaver", "SpanStyleSaver", "Lj3/c3;", "j", "getTextLinkStylesSaver", "TextLinkStylesSaver", "Lu3/k;", "k", "TextDecorationSaver", "Lu3/q;", "l", "TextGeometricTransformSaver", "Lu3/s;", "m", "TextIndentSaver", "Ln3/e0;", "n", "FontWeightSaver", "Lu3/a;", "o", "BaselineShiftSaver", "Lj3/e3;", "p", "TextRangeSaver", "Landroidx/compose/ui/graphics/v1;", "q", "ShadowSaver", "Landroidx/compose/ui/graphics/i0;", "r", "Lj3/a0;", "ColorSaver", "Lx3/v;", "s", "TextUnitSaver", "Lh2/e;", "t", "OffsetSaver", "Lq3/e;", "u", "LocaleListSaver", "Lq3/d;", "v", "LocaleSaver", "Lu3/h;", "w", "LineHeightStyleSaver", "Lu3/k$a;", "V0", "(Lu3/k$a;)Lx1/z;", "Saver", "Lu3/q$a;", "W0", "(Lu3/q$a;)Lx1/z;", "Lu3/s$a;", "X0", "(Lu3/s$a;)Lx1/z;", "Ln3/e0$a;", "Q0", "(Ln3/e0$a;)Lx1/z;", "Lu3/a$a;", "T0", "(Lu3/a$a;)Lx1/z;", "Lj3/e3$a;", "P0", "(Lj3/e3$a;)Lx1/z;", "Landroidx/compose/ui/graphics/v1$a;", "N0", "(Landroidx/compose/ui/graphics/v1$a;)Lx1/z;", "Landroidx/compose/ui/graphics/i0$a;", "M0", "(Landroidx/compose/ui/graphics/i0$a;)Lx1/z;", "Lx3/v$a;", "Y0", "(Lx3/v$a;)Lx1/z;", "Lh2/e$a;", "O0", "(Lh2/e$a;)Lx1/z;", "Lq3/e$a;", "S0", "(Lq3/e$a;)Lx1/z;", "Lq3/d$a;", "R0", "(Lq3/d$a;)Lx1/z;", "Lu3/h$b;", "U0", "(Lu3/h$b;)Lx1/z;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,528:1\n65#1,2:530\n93#1:533\n65#1,2:548\n93#1:553\n93#1:555\n93#1:557\n93#1:559\n65#1,2:561\n65#1,2:564\n65#1,2:567\n65#1,2:570\n65#1,2:573\n65#1,2:576\n93#1:579\n93#1:581\n93#1:583\n93#1:585\n65#1,2:587\n93#1:590\n65#1,2:592\n93#1:595\n93#1:597\n65#1,2:599\n65#1,2:602\n65#1,2:605\n65#1,2:608\n65#1,2:611\n93#1:614\n65#1,2:616\n65#1,2:619\n65#1,2:622\n65#1,2:625\n93#1:628\n93#1:630\n93#1:632\n65#1,2:634\n65#1,2:637\n65#1,2:640\n65#1,2:643\n65#1,2:646\n65#1,2:649\n65#1,2:652\n65#1,2:655\n65#1,2:658\n65#1,2:661\n65#1,2:664\n65#1,2:667\n65#1,2:670\n93#1:673\n65#1,2:675\n65#1,2:678\n93#1:681\n93#1:683\n93#1:690\n65#1,2:709\n93#1:714\n93#1:716\n93#1:718\n1#2:529\n1#2:532\n1#2:534\n1#2:550\n1#2:554\n1#2:556\n1#2:558\n1#2:560\n1#2:563\n1#2:566\n1#2:569\n1#2:572\n1#2:575\n1#2:578\n1#2:580\n1#2:582\n1#2:584\n1#2:586\n1#2:589\n1#2:591\n1#2:594\n1#2:596\n1#2:598\n1#2:601\n1#2:604\n1#2:607\n1#2:610\n1#2:613\n1#2:615\n1#2:618\n1#2:621\n1#2:624\n1#2:627\n1#2:629\n1#2:631\n1#2:633\n1#2:636\n1#2:639\n1#2:642\n1#2:645\n1#2:648\n1#2:651\n1#2:654\n1#2:657\n1#2:660\n1#2:663\n1#2:666\n1#2:669\n1#2:672\n1#2:674\n1#2:677\n1#2:680\n1#2:682\n1#2:684\n1#2:691\n1#2:711\n1#2:715\n1#2:717\n1#2:719\n151#3,2:535\n35#3,5:537\n153#3:542\n151#3,2:543\n35#3,3:545\n39#3:551\n153#3:552\n151#3,2:696\n35#3,5:698\n153#3:703\n151#3,2:704\n35#3,3:706\n39#3:712\n153#3:713\n65#4:685\n69#4:688\n60#5:686\n70#5:689\n53#5,3:693\n22#6:687\n30#7:692\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt\n*L\n103#1:530,2\n104#1:533\n114#1:548,2\n164#1:553\n165#1:555\n166#1:557\n167#1:559\n171#1:561,2\n175#1:564,2\n179#1:567,2\n183#1:570,2\n187#1:573,2\n191#1:576,2\n195#1:579\n210#1:581\n215#1:583\n223#1:585\n224#1:587,2\n235#1:590\n236#1:592,2\n263#1:595\n264#1:597\n265#1:599,2\n266#1:602,2\n267#1:605,2\n268#1:608,2\n269#1:611,2\n270#1:614\n271#1:616,2\n299#1:619,2\n300#1:622,2\n301#1:625,2\n302#1:628\n303#1:630\n305#1:632\n306#1:634,2\n307#1:637,2\n308#1:640,2\n309#1:643,2\n310#1:646,2\n311#1:649,2\n312#1:652,2\n329#1:655,2\n330#1:658,2\n331#1:661,2\n332#1:664,2\n369#1:667,2\n370#1:670,2\n395#1:673\n414#1:675,2\n415#1:678,2\n416#1:681\n459#1:683\n481#1:690\n494#1:709,2\n516#1:714\n517#1:716\n518#1:718\n103#1:532\n104#1:534\n114#1:550\n164#1:554\n165#1:556\n166#1:558\n167#1:560\n171#1:563\n175#1:566\n179#1:569\n183#1:572\n187#1:575\n191#1:578\n195#1:580\n210#1:582\n215#1:584\n223#1:586\n224#1:589\n235#1:591\n236#1:594\n263#1:596\n264#1:598\n265#1:601\n266#1:604\n267#1:607\n268#1:610\n269#1:613\n270#1:615\n271#1:618\n299#1:621\n300#1:624\n301#1:627\n302#1:629\n303#1:631\n305#1:633\n306#1:636\n307#1:639\n308#1:642\n309#1:645\n310#1:648\n311#1:651\n312#1:654\n329#1:657\n330#1:660\n331#1:663\n332#1:666\n369#1:669\n370#1:672\n395#1:674\n414#1:677\n415#1:680\n416#1:682\n459#1:684\n481#1:691\n494#1:711\n516#1:715\n517#1:717\n518#1:719\n110#1:535,2\n110#1:537,5\n110#1:542\n113#1:543,2\n113#1:545,3\n113#1:551\n113#1:552\n491#1:696,2\n491#1:698,5\n491#1:703\n494#1:704,2\n494#1:706,3\n494#1:712\n494#1:713\n473#1:685\n473#1:688\n473#1:686\n473#1:689\n481#1:693,3\n473#1:687\n481#1:692\n*E\n"})
public final class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final x1.z<e, Object> f16959a = x1.c0.e(new Function2() { // from class: j3.p0
        public final Object invoke(Object obj, Object obj2) {
            return h2.S((x1.d0) obj, (e) obj2);
        }
    }, new Function1() { // from class: j3.r0
        public final Object invoke(Object obj) {
            return h2.T(obj);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final x1.z<List<e.Range<? extends Object>>, Object> f16960b = x1.c0.e(new Function2() { // from class: j3.d1
        public final Object invoke(Object obj, Object obj2) {
            return h2.V((x1.d0) obj, (List) obj2);
        }
    }, new Function1() { // from class: j3.p1
        public final Object invoke(Object obj) {
            return h2.U(obj);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final x1.z<e.Range<? extends Object>, Object> f16961c = x1.c0.e(new Function2() { // from class: j3.u1
        public final Object invoke(Object obj, Object obj2) {
            return h2.W((x1.d0) obj, (e.Range) obj2);
        }
    }, new Function1() { // from class: j3.v1
        public final Object invoke(Object obj) {
            return h2.X(obj);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final x1.z<VerbatimTtsAnnotation, Object> f16962d = x1.c0.e(new Function2() { // from class: j3.x1
        public final Object invoke(Object obj, Object obj2) {
            return h2.J0((x1.d0) obj, (VerbatimTtsAnnotation) obj2);
        }
    }, new Function1() { // from class: j3.y1
        public final Object invoke(Object obj) {
            return h2.K0(obj);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final x1.z<UrlAnnotation, Object> f16963e = x1.c0.e(new Function2() { // from class: j3.z1
        public final Object invoke(Object obj, Object obj2) {
            return h2.H0((x1.d0) obj, (UrlAnnotation) obj2);
        }
    }, new Function1() { // from class: j3.a2
        public final Object invoke(Object obj) {
            return h2.I0(obj);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final x1.z<p.b, Object> f16964f = x1.c0.e(new Function2() { // from class: j3.a1
        public final Object invoke(Object obj, Object obj2) {
            return h2.g0((x1.d0) obj, (p.b) obj2);
        }
    }, new Function1() { // from class: j3.l1
        public final Object invoke(Object obj) {
            return h2.h0(obj);
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private static final x1.z<p.a, Object> f16965g = x1.c0.e(new Function2() { // from class: j3.w1
        public final Object invoke(Object obj, Object obj2) {
            return h2.a0((x1.d0) obj, (p.a) obj2);
        }
    }, new Function1() { // from class: j3.b2
        public final Object invoke(Object obj) {
            return h2.b0(obj);
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final x1.z<ParagraphStyle, Object> f16966h = x1.c0.e(new Function2() { // from class: j3.c2
        public final Object invoke(Object obj, Object obj2) {
            return h2.p0((x1.d0) obj, (ParagraphStyle) obj2);
        }
    }, new Function1() { // from class: j3.d2
        public final Object invoke(Object obj) {
            return h2.q0(obj);
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private static final x1.z<SpanStyle, Object> f16967i = x1.c0.e(new Function2() { // from class: j3.e2
        public final Object invoke(Object obj, Object obj2) {
            return h2.t0((x1.d0) obj, (SpanStyle) obj2);
        }
    }, new Function1() { // from class: j3.f2
        public final Object invoke(Object obj) {
            return h2.u0(obj);
        }
    });

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private static final x1.z<c3, Object> f16968j = x1.c0.e(new Function2() { // from class: j3.g2
        public final Object invoke(Object obj, Object obj2) {
            return h2.B0((x1.d0) obj, (c3) obj2);
        }
    }, new Function1() { // from class: j3.q0
        public final Object invoke(Object obj) {
            return h2.C0(obj);
        }
    });

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private static final x1.z<u3.k, Object> f16969k = x1.c0.e(new Function2() { // from class: j3.s0
        public final Object invoke(Object obj, Object obj2) {
            return h2.v0((x1.d0) obj, (u3.k) obj2);
        }
    }, new Function1() { // from class: j3.t0
        public final Object invoke(Object obj) {
            return h2.w0(obj);
        }
    });

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private static final x1.z<TextGeometricTransform, Object> f16970l = x1.c0.e(new Function2() { // from class: j3.u0
        public final Object invoke(Object obj, Object obj2) {
            return h2.x0((x1.d0) obj, (TextGeometricTransform) obj2);
        }
    }, new Function1() { // from class: j3.v0
        public final Object invoke(Object obj) {
            return h2.y0(obj);
        }
    });

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private static final x1.z<TextIndent, Object> f16971m = x1.c0.e(new Function2() { // from class: j3.w0
        public final Object invoke(Object obj, Object obj2) {
            return h2.z0((x1.d0) obj, (TextIndent) obj2);
        }
    }, new Function1() { // from class: j3.x0
        public final Object invoke(Object obj) {
            return h2.A0(obj);
        }
    });

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private static final x1.z<FontWeight, Object> f16972n = x1.c0.e(new Function2() { // from class: j3.y0
        public final Object invoke(Object obj, Object obj2) {
            return h2.c0((x1.d0) obj, (FontWeight) obj2);
        }
    }, new Function1() { // from class: j3.z0
        public final Object invoke(Object obj) {
            return h2.d0(obj);
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private static final x1.z<u3.a, Object> f16973o = x1.c0.e(new Function2() { // from class: j3.b1
        public final Object invoke(Object obj, Object obj2) {
            return h2.Y((x1.d0) obj, (u3.a) obj2);
        }
    }, new Function1() { // from class: j3.c1
        public final Object invoke(Object obj) {
            return h2.Z(obj);
        }
    });

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private static final x1.z<e3, Object> f16974p = x1.c0.e(new Function2() { // from class: j3.e1
        public final Object invoke(Object obj, Object obj2) {
            return h2.D0((x1.d0) obj, (e3) obj2);
        }
    }, new Function1() { // from class: j3.f1
        public final Object invoke(Object obj) {
            return h2.E0(obj);
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    private static final x1.z<Shadow, Object> f16975q = x1.c0.e(new Function2() { // from class: j3.g1
        public final Object invoke(Object obj, Object obj2) {
            return h2.r0((x1.d0) obj, (Shadow) obj2);
        }
    }, new Function1() { // from class: j3.h1
        public final Object invoke(Object obj) {
            return h2.s0(obj);
        }
    });

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    private static final a0<androidx.compose.ui.graphics.i0, Object> f16976r = m0(a.f16982a, b.f16983a);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    private static final a0<x3.v, Object> f16977s = m0(new Function2() { // from class: j3.i1
        public final Object invoke(Object obj, Object obj2) {
            return h2.F0((x1.d0) obj, (x3.v) obj2);
        }
    }, new Function1() { // from class: j3.j1
        public final Object invoke(Object obj) {
            return h2.G0(obj);
        }
    });

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    private static final a0<h2.e, Object> f16978t = m0(new Function2() { // from class: j3.k1
        public final Object invoke(Object obj, Object obj2) {
            return h2.n0((x1.d0) obj, (h2.e) obj2);
        }
    }, new Function1() { // from class: j3.m1
        public final Object invoke(Object obj) {
            return h2.o0(obj);
        }
    });

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    private static final x1.z<LocaleList, Object> f16979u = x1.c0.e(new Function2() { // from class: j3.n1
        public final Object invoke(Object obj, Object obj2) {
            return h2.i0((x1.d0) obj, (LocaleList) obj2);
        }
    }, new Function1() { // from class: j3.o1
        public final Object invoke(Object obj) {
            return h2.j0(obj);
        }
    });

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    private static final x1.z<q3.d, Object> f16980v = x1.c0.e(new Function2() { // from class: j3.q1
        public final Object invoke(Object obj, Object obj2) {
            return h2.k0((x1.d0) obj, (q3.d) obj2);
        }
    }, new Function1() { // from class: j3.r1
        public final Object invoke(Object obj) {
            return h2.l0(obj);
        }
    });

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    private static final x1.z<LineHeightStyle, Object> f16981w = x1.c0.e(new Function2() { // from class: j3.s1
        public final Object invoke(Object obj, Object obj2) {
            return h2.e0((x1.d0) obj, (LineHeightStyle) obj2);
        }
    }, new Function1() { // from class: j3.t1
        public final Object invoke(Object obj) {
            return h2.f0(obj);
        }
    });

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$ColorSaver$1\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,528:1\n640#2:529\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$ColorSaver$1\n*L\n427#1:529\n*E\n"})
    static final class a implements Function2<x1.d0, androidx.compose.ui.graphics.i0, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f16982a = new a();

        a() {
        }

        public final Object a(x1.d0 d0Var, long j6) {
            return j6 == 16 ? Boolean.FALSE : Integer.valueOf(androidx.compose.ui.graphics.k0.j(j6));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((x1.d0) obj, ((androidx.compose.ui.graphics.i0) obj2).getValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function1<Object, androidx.compose.ui.graphics.i0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f16983a = new b();

        b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.ui.graphics.i0 invoke(Object obj) {
            if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                return androidx.compose.ui.graphics.i0.m(androidx.compose.ui.graphics.i0.INSTANCE.j());
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            return androidx.compose.ui.graphics.i0.m(androidx.compose.ui.graphics.k0.b(((Integer) obj).intValue()));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [Saveable, Original] */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u001d\u0010\u0004\u001a\u0004\u0018\u00018\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"j3/h2$c", "Lj3/a0;", "Lx1/d0;", "value", "b", "(Lx1/d0;Ljava/lang/Object;)Ljava/lang/Object;", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c<Original, Saveable> implements a0<Original, Saveable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<x1.d0, Original, Saveable> f16984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Saveable, Original> f16985b;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super x1.d0, ? super Original, ? extends Saveable> function2, Function1<? super Saveable, ? extends Original> function1) {
            this.f16984a = function2;
            this.f16985b = function1;
        }

        @Override // x1.z
        public Original a(Saveable value) {
            return (Original) this.f16985b.invoke(value);
        }

        @Override // x1.z
        public Saveable b(x1.d0 d0Var, Original original) {
            return (Saveable) this.f16984a.invoke(d0Var, original);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16986a;

        static {
            int[] iArr = new int[j.values().length];
            try {
                iArr[j.Paragraph.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j.Span.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[j.VerbatimTts.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[j.Url.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[j.Link.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[j.Clickable.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[j.String.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f16986a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextIndent A0(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        x3.v.Companion companion = x3.v.INSTANCE;
        x1.z<x3.v, Object> zVarY0 = Y0(companion);
        Boolean bool = Boolean.FALSE;
        x3.v vVarA = null;
        x3.v vVarA2 = ((!Intrinsics.areEqual(obj2, bool) || (zVarY0 instanceof a0)) && obj2 != null) ? zVarY0.a(obj2) : null;
        Intrinsics.checkNotNull(vVarA2);
        long packedValue = vVarA2.getPackedValue();
        Object obj3 = list.get(1);
        x1.z<x3.v, Object> zVarY1 = Y0(companion);
        if ((!Intrinsics.areEqual(obj3, bool) || (zVarY1 instanceof a0)) && obj3 != null) {
            vVarA = zVarY1.a(obj3);
        }
        Intrinsics.checkNotNull(vVarA);
        return new TextIndent(packedValue, vVarA.getPackedValue(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object B0(x1.d0 d0Var, c3 c3Var) {
        SpanStyle style = c3Var.getStyle();
        x1.z<SpanStyle, Object> zVar = f16967i;
        return CollectionsKt.arrayListOf(new Object[]{a1(style, zVar, d0Var), a1(c3Var.getFocusedStyle(), zVar, d0Var), a1(c3Var.getHoveredStyle(), zVar, d0Var), a1(c3Var.getPressedStyle(), zVar, d0Var)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c3 C0(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        x1.z<SpanStyle, Object> zVar = f16967i;
        Boolean bool = Boolean.FALSE;
        SpanStyle p2VarA = null;
        SpanStyle p2VarA2 = ((!Intrinsics.areEqual(obj2, bool) || (zVar instanceof a0)) && obj2 != null) ? zVar.a(obj2) : null;
        Object obj3 = list.get(1);
        SpanStyle p2VarA3 = ((!Intrinsics.areEqual(obj3, bool) || (zVar instanceof a0)) && obj3 != null) ? zVar.a(obj3) : null;
        Object obj4 = list.get(2);
        SpanStyle p2VarA4 = ((!Intrinsics.areEqual(obj4, bool) || (zVar instanceof a0)) && obj4 != null) ? zVar.a(obj4) : null;
        Object obj5 = list.get(3);
        if ((!Intrinsics.areEqual(obj5, bool) || (zVar instanceof a0)) && obj5 != null) {
            p2VarA = zVar.a(obj5);
        }
        return new c3(p2VarA2, p2VarA3, p2VarA4, p2VarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object D0(x1.d0 d0Var, e3 e3Var) {
        return CollectionsKt.arrayListOf(new Integer[]{Z0(Integer.valueOf(e3.n(e3Var.getPackedValue()))), Z0(Integer.valueOf(e3.i(e3Var.getPackedValue())))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e3 E0(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Integer num = obj2 != null ? (Integer) obj2 : null;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        Object obj3 = list.get(1);
        Integer num2 = obj3 != null ? (Integer) obj3 : null;
        Intrinsics.checkNotNull(num2);
        return e3.b(f3.b(iIntValue, num2.intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object F0(x1.d0 d0Var, x3.v vVar) {
        return vVar == null ? false : x3.v.e(vVar.getPackedValue(), x3.v.INSTANCE.a()) ? Boolean.FALSE : CollectionsKt.arrayListOf(new Object[]{Z0(Float.valueOf(x3.v.h(vVar.getPackedValue()))), Z0(x3.x.d(x3.v.g(vVar.getPackedValue())))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x3.v G0(Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            return x3.v.b(x3.v.INSTANCE.a());
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Float f6 = obj2 != null ? (Float) obj2 : null;
        Intrinsics.checkNotNull(f6);
        float fFloatValue = f6.floatValue();
        Object obj3 = list.get(1);
        x3.x xVar = obj3 != null ? (x3.x) obj3 : null;
        Intrinsics.checkNotNull(xVar);
        return x3.v.b(x3.w.a(fFloatValue, xVar.getType()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object H0(x1.d0 d0Var, UrlAnnotation j3Var) {
        return Z0(j3Var.getUrl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UrlAnnotation I0(Object obj) {
        String str = obj != null ? (String) obj : null;
        Intrinsics.checkNotNull(str);
        return new UrlAnnotation(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object J0(x1.d0 d0Var, VerbatimTtsAnnotation verbatimTtsAnnotation) {
        return Z0(verbatimTtsAnnotation.getVerbatim());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VerbatimTtsAnnotation K0(Object obj) {
        String str = obj != null ? (String) obj : null;
        Intrinsics.checkNotNull(str);
        return new VerbatimTtsAnnotation(str);
    }

    @NotNull
    public static final x1.z<e, Object> L0() {
        return f16959a;
    }

    @NotNull
    public static final x1.z<androidx.compose.ui.graphics.i0, Object> M0(@NotNull androidx.compose.ui.graphics.i0.Companion companion) {
        return f16976r;
    }

    @NotNull
    public static final x1.z<Shadow, Object> N0(@NotNull Shadow.Companion aVar) {
        return f16975q;
    }

    @NotNull
    public static final x1.z<h2.e, Object> O0(@NotNull h2.e.Companion companion) {
        return f16978t;
    }

    @NotNull
    public static final x1.z<e3, Object> P0(@NotNull e3.Companion companion) {
        return f16974p;
    }

    @NotNull
    public static final x1.z<FontWeight, Object> Q0(@NotNull FontWeight.Companion companion) {
        return f16972n;
    }

    @NotNull
    public static final x1.z<q3.d, Object> R0(@NotNull q3.d.Companion companion) {
        return f16980v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object S(x1.d0 d0Var, e eVar) {
        return CollectionsKt.arrayListOf(new Object[]{Z0(eVar.getText()), a1(eVar.c(), f16960b, d0Var)});
    }

    @NotNull
    public static final x1.z<LocaleList, Object> S0(@NotNull LocaleList.Companion companion) {
        return f16979u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e T(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(1);
        x1.z<List<e.Range<? extends Object>>, Object> zVar = f16960b;
        List<e.Range<? extends Object>> listA = ((!Intrinsics.areEqual(obj2, Boolean.FALSE) || (zVar instanceof a0)) && obj2 != null) ? zVar.a(obj2) : null;
        Object obj3 = list.get(0);
        String str = obj3 != null ? (String) obj3 : null;
        Intrinsics.checkNotNull(str);
        return new e(listA, str);
    }

    @NotNull
    public static final x1.z<u3.a, Object> T0(@NotNull u3.a.Companion companion) {
        return f16973o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List U(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            Object obj2 = list.get(i6);
            x1.z<e.Range<? extends Object>, Object> zVar = f16961c;
            e.Range<? extends Object> rangeA = null;
            if ((!Intrinsics.areEqual(obj2, Boolean.FALSE) || (zVar instanceof a0)) && obj2 != null) {
                rangeA = zVar.a(obj2);
            }
            Intrinsics.checkNotNull(rangeA);
            arrayList.add(rangeA);
        }
        return arrayList;
    }

    @NotNull
    public static final x1.z<LineHeightStyle, Object> U0(@NotNull LineHeightStyle.Companion companion) {
        return f16981w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object V(x1.d0 d0Var, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.add(a1((e.Range) list.get(i6), f16961c, d0Var));
        }
        return arrayList;
    }

    @NotNull
    public static final x1.z<u3.k, Object> V0(@NotNull u3.k.Companion companion) {
        return f16969k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Object W(x1.d0 d0Var, e.Range range) throws NoWhenBranchMatchedException {
        j jVar;
        Object objA1;
        Object objG = range.g();
        if (objG instanceof ParagraphStyle) {
            jVar = j.Paragraph;
        } else if (objG instanceof SpanStyle) {
            jVar = j.Span;
        } else if (objG instanceof VerbatimTtsAnnotation) {
            jVar = j.VerbatimTts;
        } else if (objG instanceof UrlAnnotation) {
            jVar = j.Url;
        } else if (objG instanceof p.b) {
            jVar = j.Link;
        } else if (objG instanceof p.a) {
            jVar = j.Clickable;
        } else {
            if (!(objG instanceof s2)) {
                throw new UnsupportedOperationException();
            }
            jVar = j.String;
        }
        switch (d.f16986a[jVar.ordinal()]) {
            case 1:
                Object objG2 = range.g();
                Intrinsics.checkNotNull(objG2, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                objA1 = a1((ParagraphStyle) objG2, f16966h, d0Var);
                break;
            case 2:
                Object objG3 = range.g();
                Intrinsics.checkNotNull(objG3, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                objA1 = a1((SpanStyle) objG3, f16967i, d0Var);
                break;
            case 3:
                Object objG4 = range.g();
                Intrinsics.checkNotNull(objG4, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                objA1 = a1((VerbatimTtsAnnotation) objG4, f16962d, d0Var);
                break;
            case 4:
                Object objG5 = range.g();
                Intrinsics.checkNotNull(objG5, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                objA1 = a1((UrlAnnotation) objG5, f16963e, d0Var);
                break;
            case 5:
                Object objG6 = range.g();
                Intrinsics.checkNotNull(objG6, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                objA1 = a1((p.b) objG6, f16964f, d0Var);
                break;
            case 6:
                Object objG7 = range.g();
                Intrinsics.checkNotNull(objG7, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                objA1 = a1((p.a) objG7, f16965g, d0Var);
                break;
            case 7:
                Object objG8 = range.g();
                Intrinsics.checkNotNull(objG8, "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation");
                objA1 = Z0(((s2) objG8).getValue());
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return CollectionsKt.arrayListOf(new Object[]{Z0(jVar), objA1, Z0(Integer.valueOf(range.h())), Z0(Integer.valueOf(range.f())), Z0(range.getTag())});
    }

    @NotNull
    public static final x1.z<TextGeometricTransform, Object> W0(@NotNull TextGeometricTransform.Companion companion) {
        return f16970l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final e.Range X(Object obj) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        ParagraphStyle h0VarA = null;
        aVarA = null;
        p.a aVarA = null;
        bVarA = null;
        p.b bVarA = null;
        j3VarA = null;
        UrlAnnotation j3VarA = null;
        verbatimTtsAnnotationA = null;
        VerbatimTtsAnnotation verbatimTtsAnnotationA = null;
        p2VarA = null;
        SpanStyle p2VarA = null;
        h0VarA = null;
        j jVar = obj2 != null ? (j) obj2 : null;
        Intrinsics.checkNotNull(jVar);
        Object obj3 = list.get(2);
        Integer num = obj3 != null ? (Integer) obj3 : null;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        Object obj4 = list.get(3);
        Integer num2 = obj4 != null ? (Integer) obj4 : null;
        Intrinsics.checkNotNull(num2);
        int iIntValue2 = num2.intValue();
        Object obj5 = list.get(4);
        String str = obj5 != null ? (String) obj5 : null;
        Intrinsics.checkNotNull(str);
        switch (d.f16986a[jVar.ordinal()]) {
            case 1:
                Object obj6 = list.get(1);
                x1.z<ParagraphStyle, Object> zVar = f16966h;
                if ((!Intrinsics.areEqual(obj6, Boolean.FALSE) || (zVar instanceof a0)) && obj6 != null) {
                    h0VarA = zVar.a(obj6);
                }
                Intrinsics.checkNotNull(h0VarA);
                return new e.Range(h0VarA, iIntValue, iIntValue2, str);
            case 2:
                Object obj7 = list.get(1);
                x1.z<SpanStyle, Object> zVar2 = f16967i;
                if ((!Intrinsics.areEqual(obj7, Boolean.FALSE) || (zVar2 instanceof a0)) && obj7 != null) {
                    p2VarA = zVar2.a(obj7);
                }
                Intrinsics.checkNotNull(p2VarA);
                return new e.Range(p2VarA, iIntValue, iIntValue2, str);
            case 3:
                Object obj8 = list.get(1);
                x1.z<VerbatimTtsAnnotation, Object> zVar3 = f16962d;
                if ((!Intrinsics.areEqual(obj8, Boolean.FALSE) || (zVar3 instanceof a0)) && obj8 != null) {
                    verbatimTtsAnnotationA = zVar3.a(obj8);
                }
                Intrinsics.checkNotNull(verbatimTtsAnnotationA);
                return new e.Range(verbatimTtsAnnotationA, iIntValue, iIntValue2, str);
            case 4:
                Object obj9 = list.get(1);
                x1.z<UrlAnnotation, Object> zVar4 = f16963e;
                if ((!Intrinsics.areEqual(obj9, Boolean.FALSE) || (zVar4 instanceof a0)) && obj9 != null) {
                    j3VarA = zVar4.a(obj9);
                }
                Intrinsics.checkNotNull(j3VarA);
                return new e.Range(j3VarA, iIntValue, iIntValue2, str);
            case 5:
                Object obj10 = list.get(1);
                x1.z<p.b, Object> zVar5 = f16964f;
                if ((!Intrinsics.areEqual(obj10, Boolean.FALSE) || (zVar5 instanceof a0)) && obj10 != null) {
                    bVarA = zVar5.a(obj10);
                }
                Intrinsics.checkNotNull(bVarA);
                return new e.Range(bVarA, iIntValue, iIntValue2, str);
            case 6:
                Object obj11 = list.get(1);
                x1.z<p.a, Object> zVar6 = f16965g;
                if ((!Intrinsics.areEqual(obj11, Boolean.FALSE) || (zVar6 instanceof a0)) && obj11 != null) {
                    aVarA = zVar6.a(obj11);
                }
                Intrinsics.checkNotNull(aVarA);
                return new e.Range(aVarA, iIntValue, iIntValue2, str);
            case 7:
                Object obj12 = list.get(1);
                String str2 = obj12 != null ? (String) obj12 : null;
                Intrinsics.checkNotNull(str2);
                return new e.Range(s2.a(s2.b(str2)), iIntValue, iIntValue2, str);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public static final x1.z<TextIndent, Object> X0(@NotNull TextIndent.Companion companion) {
        return f16971m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object Y(x1.d0 d0Var, u3.a aVar) {
        return Float.valueOf(aVar.getMultiplier());
    }

    @NotNull
    public static final x1.z<x3.v, Object> Y0(@NotNull x3.v.Companion companion) {
        return f16977s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u3.a Z(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
        return u3.a.d(u3.a.e(((Float) obj).floatValue()));
    }

    @Nullable
    public static final <T> T Z0(@Nullable T t5) {
        return t5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object a0(x1.d0 d0Var, p.a aVar) {
        return CollectionsKt.arrayListOf(new Object[]{Z0(aVar.getTag()), a1(aVar.getStyles(), f16968j, d0Var)});
    }

    @NotNull
    public static final <T extends x1.z<Original, Saveable>, Original, Saveable> Object a1(@Nullable Original original, @NotNull T t5, @NotNull x1.d0 d0Var) {
        Object objB;
        return (original == null || (objB = t5.b(d0Var, original)) == null) ? Boolean.FALSE : objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p.a b0(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        String str = obj2 != null ? (String) obj2 : null;
        Intrinsics.checkNotNull(str);
        Object obj3 = list.get(1);
        x1.z<c3, Object> zVar = f16968j;
        return new p.a(str, ((!Intrinsics.areEqual(obj3, Boolean.FALSE) || (zVar instanceof a0)) && obj3 != null) ? zVar.a(obj3) : null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c0(x1.d0 d0Var, FontWeight fontWeight) {
        return Integer.valueOf(fontWeight.v());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FontWeight d0(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        return new FontWeight(((Integer) obj).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e0(x1.d0 d0Var, LineHeightStyle lineHeightStyle) {
        return CollectionsKt.arrayListOf(new Object[]{Z0(LineHeightStyle.a.c(lineHeightStyle.getAlignment())), Z0(LineHeightStyle.d.c(lineHeightStyle.getTrim())), Z0(LineHeightStyle.c.c(lineHeightStyle.getMode()))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineHeightStyle f0(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        LineHeightStyle.a aVar = obj2 != null ? (LineHeightStyle.a) obj2 : null;
        Intrinsics.checkNotNull(aVar);
        float topRatio = aVar.getTopRatio();
        Object obj3 = list.get(1);
        LineHeightStyle.d dVar = obj3 != null ? (LineHeightStyle.d) obj3 : null;
        Intrinsics.checkNotNull(dVar);
        int value = dVar.getValue();
        Object obj4 = list.get(2);
        LineHeightStyle.c cVar = obj4 != null ? (LineHeightStyle.c) obj4 : null;
        Intrinsics.checkNotNull(cVar);
        return new LineHeightStyle(topRatio, value, cVar.getValue(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object g0(x1.d0 d0Var, p.b bVar) {
        return CollectionsKt.arrayListOf(new Object[]{Z0(bVar.getUrl()), a1(bVar.getStyles(), f16968j, d0Var)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p.b h0(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        c3 c3VarA = null;
        String str = obj2 != null ? (String) obj2 : null;
        Intrinsics.checkNotNull(str);
        Object obj3 = list.get(1);
        x1.z<c3, Object> zVar = f16968j;
        if ((!Intrinsics.areEqual(obj3, Boolean.FALSE) || (zVar instanceof a0)) && obj3 != null) {
            c3VarA = zVar.a(obj3);
        }
        return new p.b(str, c3VarA, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object i0(x1.d0 d0Var, LocaleList localeList) {
        List<q3.d> listH = localeList.h();
        ArrayList arrayList = new ArrayList(listH.size());
        int size = listH.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.add(a1(listH.get(i6), R0(q3.d.INSTANCE), d0Var));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LocaleList j0(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            Object obj2 = list.get(i6);
            x1.z<q3.d, Object> zVarR0 = R0(q3.d.INSTANCE);
            q3.d dVarA = null;
            if ((!Intrinsics.areEqual(obj2, Boolean.FALSE) || (zVarR0 instanceof a0)) && obj2 != null) {
                dVarA = zVarR0.a(obj2);
            }
            Intrinsics.checkNotNull(dVarA);
            arrayList.add(dVarA);
        }
        return new LocaleList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object k0(x1.d0 d0Var, q3.d dVar) {
        return dVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q3.d l0(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        return new q3.d((String) obj);
    }

    private static final <Original, Saveable> a0<Original, Saveable> m0(Function2<? super x1.d0, ? super Original, ? extends Saveable> function2, Function1<? super Saveable, ? extends Original> function1) {
        return new c(function2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object n0(x1.d0 d0Var, h2.e eVar) {
        return eVar == null ? false : h2.e.j(eVar.getPackedValue(), h2.e.INSTANCE.b()) ? Boolean.FALSE : CollectionsKt.arrayListOf(new Float[]{Z0(Float.valueOf(Float.intBitsToFloat((int) (eVar.getPackedValue() >> 32)))), Z0(Float.valueOf(Float.intBitsToFloat((int) (eVar.getPackedValue() & 4294967295L))))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h2.e o0(Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            return h2.e.d(h2.e.INSTANCE.b());
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Float f6 = obj2 != null ? (Float) obj2 : null;
        Intrinsics.checkNotNull(f6);
        float fFloatValue = f6.floatValue();
        Object obj3 = list.get(1);
        Float f7 = obj3 != null ? (Float) obj3 : null;
        Intrinsics.checkNotNull(f7);
        return h2.e.d(h2.e.e((((long) Float.floatToRawIntBits(fFloatValue)) << 32) | (((long) Float.floatToRawIntBits(f7.floatValue())) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object p0(x1.d0 d0Var, ParagraphStyle h0Var) {
        return CollectionsKt.arrayListOf(new Object[]{Z0(u3.j.h(h0Var.getTextAlign())), Z0(u3.l.g(h0Var.getTextDirection())), a1(x3.v.b(h0Var.getLineHeight()), Y0(x3.v.INSTANCE), d0Var), a1(h0Var.getTextIndent(), X0(TextIndent.INSTANCE), d0Var), a1(h0Var.getPlatformStyle(), o2.m(PlatformParagraphStyle.INSTANCE), d0Var), a1(h0Var.getLineHeightStyle(), U0(LineHeightStyle.INSTANCE), d0Var), a1(u3.f.c(h0Var.getLineBreak()), o2.n(u3.f.INSTANCE), d0Var), Z0(u3.e.d(h0Var.getHyphens())), a1(h0Var.getTextMotion(), o2.o(u3.u.INSTANCE), d0Var)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParagraphStyle q0(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        u3.u uVarA = null;
        u3.j jVar = obj2 != null ? (u3.j) obj2 : null;
        Intrinsics.checkNotNull(jVar);
        int value = jVar.getValue();
        Object obj3 = list.get(1);
        u3.l lVar = obj3 != null ? (u3.l) obj3 : null;
        Intrinsics.checkNotNull(lVar);
        int value2 = lVar.getValue();
        Object obj4 = list.get(2);
        x1.z<x3.v, Object> zVarY0 = Y0(x3.v.INSTANCE);
        Boolean bool = Boolean.FALSE;
        x3.v vVarA = ((!Intrinsics.areEqual(obj4, bool) || (zVarY0 instanceof a0)) && obj4 != null) ? zVarY0.a(obj4) : null;
        Intrinsics.checkNotNull(vVarA);
        long packedValue = vVarA.getPackedValue();
        Object obj5 = list.get(3);
        x1.z<TextIndent, Object> zVarX0 = X0(TextIndent.INSTANCE);
        TextIndent textIndentA = ((!Intrinsics.areEqual(obj5, bool) || (zVarX0 instanceof a0)) && obj5 != null) ? zVarX0.a(obj5) : null;
        Object obj6 = list.get(4);
        x1.z<PlatformParagraphStyle, Object> zVarM = o2.m(PlatformParagraphStyle.INSTANCE);
        PlatformParagraphStyle platformParagraphStyleA = ((!Intrinsics.areEqual(obj6, bool) || (zVarM instanceof a0)) && obj6 != null) ? zVarM.a(obj6) : null;
        Object obj7 = list.get(5);
        x1.z<LineHeightStyle, Object> zVarU0 = U0(LineHeightStyle.INSTANCE);
        LineHeightStyle lineHeightStyleA = ((!Intrinsics.areEqual(obj7, bool) || (zVarU0 instanceof a0)) && obj7 != null) ? zVarU0.a(obj7) : null;
        Object obj8 = list.get(6);
        x1.z<u3.f, Object> zVarN = o2.n(u3.f.INSTANCE);
        u3.f fVarA = ((!Intrinsics.areEqual(obj8, bool) || (zVarN instanceof a0)) && obj8 != null) ? zVarN.a(obj8) : null;
        Intrinsics.checkNotNull(fVarA);
        int mask = fVarA.getMask();
        Object obj9 = list.get(7);
        u3.e eVar = obj9 != null ? (u3.e) obj9 : null;
        Intrinsics.checkNotNull(eVar);
        int value3 = eVar.getValue();
        Object obj10 = list.get(8);
        x1.z<u3.u, Object> zVarO = o2.o(u3.u.INSTANCE);
        if ((!Intrinsics.areEqual(obj10, bool) || (zVarO instanceof a0)) && obj10 != null) {
            uVarA = zVarO.a(obj10);
        }
        return new ParagraphStyle(value, value2, packedValue, textIndentA, platformParagraphStyleA, lineHeightStyleA, mask, value3, uVarA, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object r0(x1.d0 d0Var, Shadow v1Var) {
        return CollectionsKt.arrayListOf(new Object[]{a1(androidx.compose.ui.graphics.i0.m(v1Var.getColor()), M0(androidx.compose.ui.graphics.i0.INSTANCE), d0Var), a1(h2.e.d(v1Var.getOffset()), O0(h2.e.INSTANCE), d0Var), Z0(Float.valueOf(v1Var.getBlurRadius()))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shadow s0(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        x1.z<androidx.compose.ui.graphics.i0, Object> zVarM0 = M0(androidx.compose.ui.graphics.i0.INSTANCE);
        Boolean bool = Boolean.FALSE;
        androidx.compose.ui.graphics.i0 i0VarA = ((!Intrinsics.areEqual(obj2, bool) || (zVarM0 instanceof a0)) && obj2 != null) ? zVarM0.a(obj2) : null;
        Intrinsics.checkNotNull(i0VarA);
        long value = i0VarA.getValue();
        Object obj3 = list.get(1);
        x1.z<h2.e, Object> zVarO0 = O0(h2.e.INSTANCE);
        h2.e eVarA = ((!Intrinsics.areEqual(obj3, bool) || (zVarO0 instanceof a0)) && obj3 != null) ? zVarO0.a(obj3) : null;
        Intrinsics.checkNotNull(eVarA);
        long packedValue = eVarA.getPackedValue();
        Object obj4 = list.get(2);
        Float f6 = obj4 != null ? (Float) obj4 : null;
        Intrinsics.checkNotNull(f6);
        return new Shadow(value, packedValue, f6.floatValue(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object t0(x1.d0 d0Var, SpanStyle p2Var) {
        androidx.compose.ui.graphics.i0 i0VarM = androidx.compose.ui.graphics.i0.m(p2Var.g());
        androidx.compose.ui.graphics.i0.Companion companion = androidx.compose.ui.graphics.i0.INSTANCE;
        Object objA1 = a1(i0VarM, M0(companion), d0Var);
        x3.v vVarB = x3.v.b(p2Var.getFontSize());
        x3.v.Companion companion2 = x3.v.INSTANCE;
        return CollectionsKt.arrayListOf(new Object[]{objA1, a1(vVarB, Y0(companion2), d0Var), a1(p2Var.getFontWeight(), Q0(FontWeight.INSTANCE), d0Var), Z0(p2Var.getFontStyle()), Z0(p2Var.getFontSynthesis()), Z0(-1), Z0(p2Var.getFontFeatureSettings()), a1(x3.v.b(p2Var.getLetterSpacing()), Y0(companion2), d0Var), a1(p2Var.getBaselineShift(), T0(u3.a.INSTANCE), d0Var), a1(p2Var.getTextGeometricTransform(), W0(TextGeometricTransform.INSTANCE), d0Var), a1(p2Var.getLocaleList(), S0(LocaleList.INSTANCE), d0Var), a1(androidx.compose.ui.graphics.i0.m(p2Var.getBackground()), M0(companion), d0Var), a1(p2Var.getTextDecoration(), V0(u3.k.INSTANCE), d0Var), a1(p2Var.getShadow(), N0(Shadow.INSTANCE), d0Var)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v1 j3.p2, still in use, count: 2, list:
          (r1v1 j3.p2) from 0x00d8: MOVE (r16v2 j3.p2) = (r1v1 j3.p2)
          (r1v1 j3.p2) from 0x00d0: MOVE (r16v7 j3.p2) = (r1v1 j3.p2)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public static final j3.SpanStyle u0(java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j3.h2.u0(java.lang.Object):j3.p2");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object v0(x1.d0 d0Var, u3.k kVar) {
        return Integer.valueOf(kVar.getMask());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u3.k w0(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        return new u3.k(((Integer) obj).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object x0(x1.d0 d0Var, TextGeometricTransform textGeometricTransform) {
        return CollectionsKt.arrayListOf(new Float[]{Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX())});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextGeometricTransform y0(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
        List list = (List) obj;
        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object z0(x1.d0 d0Var, TextIndent textIndent) {
        x3.v vVarB = x3.v.b(textIndent.getFirstLine());
        x3.v.Companion companion = x3.v.INSTANCE;
        return CollectionsKt.arrayListOf(new Object[]{a1(vVarB, Y0(companion), d0Var), a1(x3.v.b(textIndent.getRestLine()), Y0(companion), d0Var)});
    }
}
