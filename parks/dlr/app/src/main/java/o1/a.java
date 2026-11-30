package o1;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.SlotWriter;
import p008n1.a3;
import p008n1.a4;
import p008n1.p0;
import p008n1.p3;
import p008n1.r3;
import p008n1.w1;
import p008n1.x;
import p008n1.x1;
import p008n1.y;
import v1.IntRef;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003J3\u0010\u0012\u001a\u00020\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001bJ\u001f\u0010!\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J'\u0010%\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u001e2\u0006\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\b\u0010\u0015\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u001f¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\b¢\u0006\u0004\b,\u0010\u0003J\r\u0010-\u001a\u00020\b¢\u0006\u0004\b-\u0010\u0003J\u0017\u0010/\u001a\u00020\b2\b\u0010.\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\b¢\u0006\u0004\b1\u0010\u0003J\u0015\u00102\u001a\u00020\b2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\b¢\u0006\u0004\b4\u0010\u0003J\r\u00105\u001a\u00020\b¢\u0006\u0004\b5\u0010\u0003J\r\u00106\u001a\u00020\b¢\u0006\u0004\b6\u0010\u0003J\u001d\u00109\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J%\u0010=\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0006\u00108\u001a\u0002072\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u001f¢\u0006\u0004\b@\u0010+J)\u0010E\u001a\u00020\b2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\b0A2\u0006\u0010D\u001a\u00020B¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\b2\b\u0010G\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\bH\u00100J@\u0010N\u001a\u00020\b\"\u0004\b\u0000\u0010I\"\u0004\b\u0001\u0010J2\u0006\u0010\u0015\u001a\u00028\u00012\u001d\u0010M\u001a\u0019\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0K¢\u0006\u0002\bL¢\u0006\u0004\bN\u0010OJ\u001d\u0010R\u001a\u00020\b2\u0006\u0010P\u001a\u00020\u001f2\u0006\u0010Q\u001a\u00020\u001f¢\u0006\u0004\bR\u0010SJ%\u0010U\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u001f¢\u0006\u0004\bU\u0010VJ\u0015\u0010X\u001a\u00020\b2\u0006\u0010W\u001a\u00020\u001f¢\u0006\u0004\bX\u0010+J\u0015\u0010Y\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u001f¢\u0006\u0004\bY\u0010+J\u001d\u0010\\\u001a\u00020\b2\u000e\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0Z¢\u0006\u0004\b\\\u0010]J\u001b\u0010`\u001a\u00020\b2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\b0^¢\u0006\u0004\b`\u0010aJ\u001d\u0010d\u001a\u00020\b2\u0006\u0010c\u001a\u00020b2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\bd\u0010eJ%\u0010h\u001a\u00020\b2\u000e\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0f2\u0006\u0010g\u001a\u00020b¢\u0006\u0004\bh\u0010iJ/\u0010o\u001a\u00020\b2\b\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010m\u001a\u00020l2\u0006\u00108\u001a\u00020n2\u0006\u0010T\u001a\u00020n¢\u0006\u0004\bo\u0010pJ%\u0010s\u001a\u00020\b2\u0006\u0010D\u001a\u00020q2\u0006\u0010m\u001a\u00020l2\u0006\u0010r\u001a\u00020n¢\u0006\u0004\bs\u0010tJ\r\u0010u\u001a\u00020\b¢\u0006\u0004\bu\u0010\u0003J!\u0010w\u001a\u00020\b2\u0006\u0010v\u001a\u00020\u00002\n\b\u0002\u0010g\u001a\u0004\u0018\u00010b¢\u0006\u0004\bw\u0010xR\u0014\u0010{\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010z¨\u0006|"}, d2 = {"Lo1/a;", "Lo1/j;", "<init>", "()V", "", "c", "()Z", "d", "", "a", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "b", "(Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "Ln1/r3;", "value", "x", "(Ln1/r3;)V", "Ln1/a3;", "scope", "y", "(Ln1/a3;)V", "E", "o", "", "", "groupSlotIndex", "J", "(Ljava/lang/Object;I)V", "Ln1/b;", "anchor", "G", "(Ljava/lang/Object;Ln1/b;I)V", "f", "(Ln1/b;Ljava/lang/Object;)V", "count", "F", "(I)V", "B", "i", "data", "H", "(Ljava/lang/Object;)V", "q", "p", "(Ln1/b;)V", "m", "D", "z", "Ln1/a4;", "from", "s", "(Ln1/b;Ln1/a4;)V", "Lo1/c;", "fixups", "t", "(Ln1/b;Ln1/a4;Lo1/c;)V", "offset", "u", "Lkotlin/Function1;", "Ln1/x;", "action", "composition", "l", "(Lkotlin/jvm/functions/Function1;Ln1/x;)V", "node", "L", "T", "V", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "I", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "removeFrom", "moveCount", "A", "(II)V", "to", "v", "(III)V", "distance", "e", "K", "", "nodes", "k", "([Ljava/lang/Object;)V", "Lkotlin/Function0;", "effect", "C", "(Lkotlin/jvm/functions/Function0;)V", "Lv1/x;", "effectiveNodeIndexOut", "j", "(Lv1/x;Ln1/b;)V", "", "effectiveNodeIndex", "g", "(Ljava/util/List;Lv1/x;)V", "Ln1/w1;", "resolvedState", "Ln1/y;", "parentContext", "Ln1/x1;", "h", "(Ln1/w1;Ln1/y;Ln1/x1;Ln1/x1;)V", "Ln1/p0;", "reference", "w", "(Ln1/p0;Ln1/y;Ln1/x1;)V", "n", "changeList", "r", "(Lo1/a;Lv1/x;)V", "Lo1/i;", "Lo1/i;", "operations", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChangeList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChangeList.kt\nandroidx/compose/runtime/changelist/ChangeList\n+ 2 Operations.kt\nandroidx/compose/runtime/changelist/Operations\n+ 3 Operation.kt\nandroidx/compose/runtime/changelist/Operation$Remember\n+ 4 Operation.kt\nandroidx/compose/runtime/changelist/Operation$RememberPausingScope\n+ 5 Operation.kt\nandroidx/compose/runtime/changelist/Operation$StartResumingScope\n+ 6 Operation.kt\nandroidx/compose/runtime/changelist/Operation$EndResumingScope\n+ 7 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateValue\n+ 8 Operations.kt\nandroidx/compose/runtime/changelist/Operations$WriteScope\n+ 9 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateAnchoredValue\n+ 10 Operation.kt\nandroidx/compose/runtime/changelist/Operation$AppendValue\n+ 11 Operation.kt\nandroidx/compose/runtime/changelist/Operation$TrimParentValues\n+ 12 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateAuxData\n+ 13 Operation.kt\nandroidx/compose/runtime/changelist/Operation$EnsureGroupStarted\n+ 14 Operation.kt\nandroidx/compose/runtime/changelist/Operation$InsertSlots\n+ 15 Operation.kt\nandroidx/compose/runtime/changelist/Operation$InsertSlotsWithFixups\n+ 16 Operation.kt\nandroidx/compose/runtime/changelist/Operation$MoveCurrentGroup\n+ 17 Operation.kt\nandroidx/compose/runtime/changelist/Operation$EndCompositionScope\n+ 18 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateNode\n+ 19 Operation.kt\nandroidx/compose/runtime/changelist/Operation$RemoveNode\n+ 20 Operation.kt\nandroidx/compose/runtime/changelist/Operation$MoveNode\n+ 21 Operation.kt\nandroidx/compose/runtime/changelist/Operation$AdvanceSlotsBy\n+ 22 Operation.kt\nandroidx/compose/runtime/changelist/Operation$Ups\n+ 23 Operation.kt\nandroidx/compose/runtime/changelist/Operation$Downs\n+ 24 Operation.kt\nandroidx/compose/runtime/changelist/Operation$SideEffect\n+ 25 Operation.kt\nandroidx/compose/runtime/changelist/Operation$DetermineMovableContentNodeIndex\n+ 26 Operation.kt\nandroidx/compose/runtime/changelist/Operation$CopyNodesToNewAnchorLocation\n+ 27 Operation.kt\nandroidx/compose/runtime/changelist/Operation$CopySlotTableToAnchorLocation\n+ 28 Operation.kt\nandroidx/compose/runtime/changelist/Operation$ReleaseMovableGroupAtCurrent\n+ 29 Operation.kt\nandroidx/compose/runtime/changelist/Operation$ApplyChangeList\n*L\n1#1,338:1\n204#2,2:339\n207#2,2:342\n204#2,2:344\n207#2,2:347\n204#2,2:349\n207#2,2:352\n204#2,2:354\n207#2,2:357\n204#2,2:359\n360#2:372\n357#2:373\n207#2,2:375\n204#2,2:377\n360#2:393\n357#2:394\n207#2,2:396\n204#2,2:398\n207#2,2:404\n204#2,2:406\n360#2:418\n357#2:419\n207#2,2:421\n204#2,2:423\n207#2,2:426\n204#2,2:428\n207#2,2:431\n204#2,2:433\n207#2,2:439\n204#2,2:441\n207#2,2:446\n204#2,2:448\n360#2:460\n357#2:461\n207#2,2:463\n204#2,2:465\n207#2,2:469\n204#2,2:471\n207#2,2:477\n204#2,2:479\n357#2:495\n207#2,2:500\n204#2,2:502\n357#2:523\n207#2,2:529\n204#2,2:531\n360#2:543\n357#2:544\n207#2,2:546\n204#2,2:548\n360#2:560\n357#2:561\n207#2,2:563\n204#2,2:565\n207#2,2:568\n204#2,2:570\n207#2,2:573\n204#2,2:575\n207#2,2:579\n204#2,2:581\n207#2,2:585\n204#2,2:587\n207#2,2:593\n204#2,2:595\n207#2,2:600\n204#2,2:602\n207#2,2:606\n174#3:341\n194#4:346\n215#5:351\n236#6:356\n315#7:361\n318#7:362\n371#8,9:363\n380#8:374\n371#8,9:384\n380#8:395\n371#8,9:409\n380#8:420\n371#8,9:451\n380#8:462\n388#8,10:485\n398#8,4:496\n411#8,11:512\n422#8,5:524\n371#8,9:534\n380#8:545\n371#8,9:551\n380#8:562\n354#9,4:379\n360#9:383\n257#10,4:400\n286#11:408\n402#12:425\n433#13:430\n622#14,4:435\n655#15:443\n658#15:444\n661#15:445\n464#16:450\n506#17:467\n509#17:468\n544#18,4:473\n570#19,4:481\n597#20:504\n594#20,7:505\n131#21:533\n87#22:550\n107#23:567\n154#24:572\n807#25:577\n810#25:578\n843#26:583\n840#26:584\n872#27:589\n875#27:590\n881#27:591\n878#27:592\n943#28:597\n946#28:598\n949#28:599\n981#29:604\n984#29:605\n*S KotlinDebug\n*F\n+ 1 ChangeList.kt\nandroidx/compose/runtime/changelist/ChangeList\n*L\n98#1:339,2\n98#1:342,2\n102#1:344,2\n102#1:347,2\n106#1:349,2\n106#1:352,2\n110#1:354,2\n110#1:357,2\n114#1:359,2\n116#1:372\n116#1:373\n114#1:375,2\n121#1:377,2\n123#1:393\n123#1:394\n121#1:396,2\n128#1:398,2\n128#1:404,2\n134#1:406,2\n134#1:418\n134#1:419\n134#1:421,2\n146#1:423,2\n146#1:426,2\n154#1:428,2\n154#1:431,2\n170#1:433,2\n170#1:439,2\n176#1:441,2\n176#1:446,2\n189#1:448,2\n189#1:460\n189#1:461\n189#1:463,2\n193#1:465,2\n193#1:469,2\n210#1:471,2\n210#1:477,2\n217#1:479,2\n218#1:495\n217#1:500,2\n223#1:502,2\n224#1:523\n223#1:529,2\n229#1:531,2\n229#1:543\n229#1:544\n229#1:546,2\n233#1:548,2\n233#1:560\n233#1:561\n233#1:563,2\n238#1:565,2\n238#1:568,2\n243#1:570,2\n243#1:573,2\n247#1:575,2\n247#1:579,2\n259#1:581,2\n259#1:585,2\n277#1:587,2\n277#1:593,2\n297#1:595,2\n297#1:600,2\n315#1:602,2\n315#1:606,2\n98#1:341\n102#1:346\n106#1:351\n110#1:356\n115#1:361\n116#1:362\n116#1:363,9\n116#1:374\n123#1:384,9\n123#1:395\n134#1:409,9\n134#1:420\n189#1:451,9\n189#1:462\n218#1:485,10\n218#1:496,4\n224#1:512,11\n224#1:524,5\n229#1:534,9\n229#1:545\n233#1:551,9\n233#1:562\n122#1:379,4\n123#1:383\n129#1:400,4\n134#1:408\n146#1:425\n154#1:430\n171#1:435,4\n178#1:443\n180#1:444\n182#1:445\n189#1:450\n195#1:467\n197#1:468\n212#1:473,4\n218#1:481,4\n224#1:504\n224#1:505,7\n229#1:533\n233#1:550\n238#1:567\n243#1:572\n249#1:577\n251#1:578\n261#1:583\n263#1:584\n279#1:589\n281#1:590\n283#1:591\n285#1:592\n299#1:597\n301#1:598\n303#1:599\n317#1:604\n319#1:605\n*E\n"})
public final class a extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final i operations = new i();

    public final void A(int removeFrom, int moveCount) {
        i iVar = this.operations;
        d.z zVar = d.z.f20199c;
        iVar.j(zVar);
        i iVarA = i.b.a(iVar);
        int iD = iVarA.intArgsSize - iVarA.opCodes[iVarA.opCodesSize - 1].getInts();
        int[] iArr = iVarA.intArgs;
        iArr[iD] = removeFrom;
        iArr[iD + 1] = moveCount;
        iVar.c(zVar);
    }

    public final void B() {
        this.operations.i(d.a0.f20165c);
    }

    public final void C(@NotNull Function0<Unit> effect) {
        i iVar = this.operations;
        d.b0 b0Var = d.b0.f20167c;
        iVar.j(b0Var);
        i.b.b(i.b.a(iVar), d.t.a(0), effect);
        iVar.c(b0Var);
    }

    public final void D() {
        this.operations.i(d.c0.f20169c);
    }

    public final void E(@NotNull a3 scope) {
        i iVar = this.operations;
        d.d0 d0Var = d.d0.f20171c;
        iVar.j(d0Var);
        i.b.b(i.b.a(iVar), d.t.a(0), scope);
        iVar.c(d0Var);
    }

    public final void F(int count) {
        i iVar = this.operations;
        d.e0 e0Var = d.e0.f20173c;
        iVar.j(e0Var);
        i iVarA = i.b.a(iVar);
        iVarA.intArgs[iVarA.intArgsSize - iVarA.opCodes[iVarA.opCodesSize - 1].getInts()] = count;
        iVar.c(e0Var);
    }

    public final void G(@Nullable Object value, @NotNull p008n1.b anchor, int groupSlotIndex) {
        i iVar = this.operations;
        d.f0 f0Var = d.f0.f20175c;
        iVar.j(f0Var);
        i iVarA = i.b.a(iVar);
        i.b.c(iVarA, d.t.a(0), value, d.t.a(1), anchor);
        iVarA.intArgs[iVarA.intArgsSize - iVarA.opCodes[iVarA.opCodesSize - 1].getInts()] = groupSlotIndex;
        iVar.c(f0Var);
    }

    public final void H(@Nullable Object data) {
        i iVar = this.operations;
        d.g0 g0Var = d.g0.f20177c;
        iVar.j(g0Var);
        i.b.b(i.b.a(iVar), d.t.a(0), data);
        iVar.c(g0Var);
    }

    public final <T, V> void I(V value, @NotNull Function2<? super T, ? super V, Unit> block) {
        i iVar = this.operations;
        d.h0 h0Var = d.h0.f20179c;
        iVar.j(h0Var);
        i iVarA = i.b.a(iVar);
        int iA = d.t.a(0);
        int iA2 = d.t.a(1);
        Intrinsics.checkNotNull(block, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        i.b.c(iVarA, iA, value, iA2, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(block, 2));
        iVar.c(h0Var);
    }

    public final void J(@Nullable Object value, int groupSlotIndex) {
        i iVar = this.operations;
        d.i0 i0Var = d.i0.f20181c;
        iVar.j(i0Var);
        i iVarA = i.b.a(iVar);
        i.b.b(iVarA, d.t.a(0), value);
        iVarA.intArgs[iVarA.intArgsSize - iVarA.opCodes[iVarA.opCodesSize - 1].getInts()] = groupSlotIndex;
        iVar.c(i0Var);
    }

    public final void K(int count) {
        i iVar = this.operations;
        d.j0 j0Var = d.j0.f20183c;
        iVar.j(j0Var);
        i iVarA = i.b.a(iVar);
        iVarA.intArgs[iVarA.intArgsSize - iVarA.opCodes[iVarA.opCodesSize - 1].getInts()] = count;
        iVar.c(j0Var);
    }

    public final void L(@Nullable Object node) {
        if (node instanceof p008n1.i) {
            this.operations.i(d.k0.f20185c);
        }
    }

    public final void a() {
        this.operations.a();
    }

    public final void b(@NotNull p008n1.d<?> applier, @NotNull SlotWriter slots, @NotNull p3 rememberManager, @Nullable f errorContext) {
        this.operations.d(applier, slots, rememberManager, errorContext);
    }

    public final boolean c() {
        return this.operations.f();
    }

    public final boolean d() {
        return this.operations.g();
    }

    public final void e(int distance) {
        i iVar = this.operations;
        d.a aVar = d.a.f20164c;
        iVar.j(aVar);
        i iVarA = i.b.a(iVar);
        iVarA.intArgs[iVarA.intArgsSize - iVarA.opCodes[iVarA.opCodesSize - 1].getInts()] = distance;
        iVar.c(aVar);
    }

    public final void f(@NotNull p008n1.b anchor, @Nullable Object value) {
        i iVar = this.operations;
        d.b bVar = d.b.f20166c;
        iVar.j(bVar);
        i.b.c(i.b.a(iVar), d.t.a(0), anchor, d.t.a(1), value);
        iVar.c(bVar);
    }

    public final void g(@NotNull List<? extends Object> nodes, @NotNull IntRef effectiveNodeIndex) {
        if (nodes.isEmpty()) {
            return;
        }
        i iVar = this.operations;
        d.C0238d c0238d = d.C0238d.f20170c;
        iVar.j(c0238d);
        i.b.c(i.b.a(iVar), d.t.a(1), nodes, d.t.a(0), effectiveNodeIndex);
        iVar.c(c0238d);
    }

    public final void h(@Nullable w1 resolvedState, @NotNull y parentContext, @NotNull x1 from, @NotNull x1 to) {
        i iVar = this.operations;
        d.e eVar = d.e.f20172c;
        iVar.j(eVar);
        i.b.d(i.b.a(iVar), d.t.a(0), resolvedState, d.t.a(1), parentContext, d.t.a(3), to, d.t.a(2), from);
        iVar.c(eVar);
    }

    public final void i() {
        this.operations.i(d.f.f20174c);
    }

    public final void j(@NotNull IntRef effectiveNodeIndexOut, @NotNull p008n1.b anchor) {
        i iVar = this.operations;
        d.g gVar = d.g.f20176c;
        iVar.j(gVar);
        i.b.c(i.b.a(iVar), d.t.a(0), effectiveNodeIndexOut, d.t.a(1), anchor);
        iVar.c(gVar);
    }

    public final void k(@NotNull Object[] nodes) {
        if (nodes.length == 0) {
            return;
        }
        i iVar = this.operations;
        d.h hVar = d.h.f20178c;
        iVar.j(hVar);
        i.b.b(i.b.a(iVar), d.t.a(0), nodes);
        iVar.c(hVar);
    }

    public final void l(@NotNull Function1<? super x, Unit> action, @NotNull x composition) {
        i iVar = this.operations;
        d.i iVar2 = d.i.f20180c;
        iVar.j(iVar2);
        i.b.c(i.b.a(iVar), d.t.a(0), action, d.t.a(1), composition);
        iVar.c(iVar2);
    }

    public final void m() {
        this.operations.i(d.j.f20182c);
    }

    public final void n() {
        this.operations.i(d.k.f20184c);
    }

    public final void o(@NotNull a3 scope) {
        i iVar = this.operations;
        d.l lVar = d.l.f20186c;
        iVar.j(lVar);
        i.b.b(i.b.a(iVar), d.t.a(0), scope);
        iVar.c(lVar);
    }

    public final void p(@NotNull p008n1.b anchor) {
        i iVar = this.operations;
        d.m mVar = d.m.f20187c;
        iVar.j(mVar);
        i.b.b(i.b.a(iVar), d.t.a(0), anchor);
        iVar.c(mVar);
    }

    public final void q() {
        this.operations.i(d.n.f20188c);
    }

    public final void r(@NotNull a changeList, @Nullable IntRef effectiveNodeIndex) {
        if (changeList.d()) {
            i iVar = this.operations;
            d.c cVar = d.c.f20168c;
            iVar.j(cVar);
            i.b.c(i.b.a(iVar), d.t.a(0), changeList, d.t.a(1), effectiveNodeIndex);
            iVar.c(cVar);
        }
    }

    public final void s(@NotNull p008n1.b anchor, @NotNull a4 from) {
        i iVar = this.operations;
        d.p pVar = d.p.f20190c;
        iVar.j(pVar);
        i.b.c(i.b.a(iVar), d.t.a(0), anchor, d.t.a(1), from);
        iVar.c(pVar);
    }

    public final void t(@NotNull p008n1.b anchor, @NotNull a4 from, @NotNull c fixups) {
        i iVar = this.operations;
        d.q qVar = d.q.f20191c;
        iVar.j(qVar);
        i.b.e(i.b.a(iVar), d.t.a(0), anchor, d.t.a(1), from, d.t.a(2), fixups);
        iVar.c(qVar);
    }

    public final void u(int offset) {
        i iVar = this.operations;
        d.r rVar = d.r.f20192c;
        iVar.j(rVar);
        i iVarA = i.b.a(iVar);
        iVarA.intArgs[iVarA.intArgsSize - iVarA.opCodes[iVarA.opCodesSize - 1].getInts()] = offset;
        iVar.c(rVar);
    }

    public final void v(int to, int from, int count) {
        i iVar = this.operations;
        d.s sVar = d.s.f20193c;
        iVar.j(sVar);
        i iVarA = i.b.a(iVar);
        int iD = iVarA.intArgsSize - iVarA.opCodes[iVarA.opCodesSize - 1].getInts();
        int[] iArr = iVarA.intArgs;
        iArr[iD + 1] = to;
        iArr[iD] = from;
        iArr[iD + 2] = count;
        iVar.c(sVar);
    }

    public final void w(@NotNull p0 composition, @NotNull y parentContext, @NotNull x1 reference) {
        i iVar = this.operations;
        d.v vVar = d.v.f20195c;
        iVar.j(vVar);
        i.b.e(i.b.a(iVar), d.t.a(0), composition, d.t.a(1), parentContext, d.t.a(2), reference);
        iVar.c(vVar);
    }

    public final void x(@NotNull r3 value) {
        i iVar = this.operations;
        d.w wVar = d.w.f20196c;
        iVar.j(wVar);
        i.b.b(i.b.a(iVar), d.t.a(0), value);
        iVar.c(wVar);
    }

    public final void y(@NotNull a3 scope) {
        i iVar = this.operations;
        d.x xVar = d.x.f20197c;
        iVar.j(xVar);
        i.b.b(i.b.a(iVar), d.t.a(0), scope);
        iVar.c(xVar);
    }

    public final void z() {
        this.operations.i(d.y.f20198c);
    }
}
