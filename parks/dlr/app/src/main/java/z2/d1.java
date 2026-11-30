package z2;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.ModifierInfo;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d*\u0001H\b\u0001\u0018\u00002\u00020\u0001:\u0002EIB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0019\u001a\u00060\u0018R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJC\u0010!\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010 \u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u000bJ\u0017\u0010%\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u000bJ\u001f\u0010(\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\f2\u0006\u00101\u001a\u000200H\u0000¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\fH\u0000¢\u0006\u0004\b4\u0010\u000eJ\r\u00105\u001a\u00020\f¢\u0006\u0004\b5\u0010\u000eJ\r\u00106\u001a\u00020\f¢\u0006\u0004\b6\u0010\u000eJ\r\u00107\u001a\u00020\f¢\u0006\u0004\b7\u0010\u000eJ\u0013\u0010:\u001a\b\u0012\u0004\u0012\u00020908¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\fH\u0000¢\u0006\u0004\b<\u0010\u000eJ\u000f\u0010=\u001a\u00020\fH\u0000¢\u0006\u0004\b=\u0010\u000eJ\u001b\u0010@\u001a\u00020\u00162\n\u0010?\u001a\u0006\u0012\u0002\b\u00030>H\u0000¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b1\u0010GR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001a\u0010Q\u001a\u00020L8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR$\u0010W\u001a\u00020\u001c2\u0006\u0010R\u001a\u00020\u001c8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u001a\u0010 \u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010\bR$\u0010\u000f\u001a\u00020\u00062\u0006\u0010R\u001a\u00020\u00068\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b[\u0010Y\u001a\u0004\b\\\u0010\bR\u001e\u0010^\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010]R\u001e\u0010_\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010]R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u0002000\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010]R\u001c\u0010c\u001a\b\u0018\u00010\u0018R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010bR\u0014\u0010e\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b`\u0010dR\u0014\u0010h\u001a\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bf\u0010g¨\u0006i"}, d2 = {"Lz2/d1;", "", "Lz2/j0;", "layoutNode", "<init>", "(Lz2/j0;)V", "Landroidx/compose/ui/e$c;", "v", "()Landroidx/compose/ui/e$c;", "paddedHead", "E", "(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e$c;", "", "C", "()V", "head", "", "offset", "Lp1/c;", "Landroidx/compose/ui/e$b;", "before", "after", "", "shouldAttachOnInsert", "Lz2/d1$a;", "j", "(Landroidx/compose/ui/e$c;ILp1/c;Lp1/c;Z)Lz2/d1$a;", "start", "Lz2/f1;", "coordinator", "w", "(Landroidx/compose/ui/e$c;Lz2/f1;)V", "tail", "B", "(ILp1/c;Lp1/c;Landroidx/compose/ui/e$c;Z)V", "node", "h", "x", "element", "parent", "g", "(Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e$c;", "r", "(Landroidx/compose/ui/e$c;Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e$c;", "prev", "next", "G", "(Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;)V", "Landroidx/compose/ui/e;", "m", "F", "(Landroidx/compose/ui/e;)V", "y", "D", "t", "z", "", "Lx2/h0;", "n", "()Ljava/util/List;", "u", "A", "Lz2/h1;", "type", "q", "(I)Z", "", "toString", "()Ljava/lang/String;", "a", "Lz2/j0;", "()Lz2/j0;", "z2/d1$c", "b", "Lz2/d1$c;", "sentinelHead", "Lz2/y;", "c", "Lz2/y;", "l", "()Lz2/y;", "innerCoordinator", "value", "d", "Lz2/f1;", "o", "()Lz2/f1;", "outerCoordinator", "e", "Landroidx/compose/ui/e$c;", "p", "f", "k", "Lp1/c;", "current", "buffer", "i", "stack", "Lz2/d1$a;", "cachedDiffer", "()I", "aggregateChildKindSet", "s", "()Z", "isUpdating", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNodeChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 7 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 8 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 9 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,778:1\n683#1,6:822\n654#1,6:828\n654#1,6:834\n662#1,3:841\n665#1,3:847\n683#1,6:850\n683#1,6:856\n633#1,6:868\n654#1,3:874\n639#1,2:877\n642#1,2:922\n657#1,3:924\n644#1:927\n634#1:928\n637#1,2:929\n654#1,3:931\n639#1,2:934\n642#1,2:979\n657#1,3:981\n644#1:984\n654#1,6:985\n674#1,12:991\n686#1,3:1046\n680#1:1049\n683#1,6:1050\n670#1,16:1056\n686#1,3:1115\n680#1:1118\n671#1:1119\n633#1,6:1120\n654#1,3:1126\n639#1,2:1129\n642#1,2:1174\n657#1,3:1176\n644#1:1179\n634#1:1180\n662#1,6:1181\n1#2:779\n1086#3:780\n1107#3:793\n1085#3,2:794\n1085#3,2:820\n1086#3:840\n1107#3:899\n1085#3,2:900\n1107#3:956\n1085#3,2:957\n1107#3:1023\n1085#3,2:1024\n1107#3:1092\n1085#3,2:1093\n1107#3:1151\n1085#3,2:1152\n57#4,4:781\n57#4,4:785\n57#4,4:789\n78#4,5:796\n78#4,5:803\n78#4,5:808\n78#4,5:814\n57#4,4:864\n472#5:801\n472#5:802\n472#5:813\n472#5:819\n472#5:844\n643#5,2:845\n82#6:862\n247#7:863\n247#7:885\n247#7:942\n247#7:1009\n247#7:1078\n247#7:1137\n450#8,6:879\n460#8,2:886\n462#8,8:891\n470#8,9:902\n479#8,8:914\n450#8,6:936\n460#8,2:943\n462#8,8:948\n470#8,9:959\n479#8,8:971\n450#8,6:1003\n460#8,2:1010\n462#8,8:1015\n470#8,9:1026\n479#8,8:1038\n450#8,6:1072\n460#8,2:1079\n462#8,8:1084\n470#8,9:1095\n479#8,8:1107\n450#8,6:1131\n460#8,2:1138\n462#8,8:1143\n470#8,9:1154\n479#8,8:1166\n240#9,3:888\n243#9,3:911\n240#9,3:945\n243#9,3:968\n240#9,3:1012\n243#9,3:1035\n240#9,3:1081\n243#9,3:1104\n240#9,3:1140\n243#9,3:1163\n*S KotlinDebug\n*F\n+ 1 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n*L\n215#1:822,6\n274#1:828,6\n282#1:834,6\n307#1:841,3\n307#1:847,3\n346#1:850,6\n350#1:856,6\n628#1:868,6\n628#1:874,3\n628#1:877,2\n628#1:922,2\n628#1:924,3\n628#1:927\n628#1:928\n633#1:929,2\n633#1:931,3\n633#1:934,2\n633#1:979,2\n633#1:981,3\n633#1:984\n638#1:985,6\n670#1:991,12\n670#1:1046,3\n670#1:1049\n675#1:1050,6\n691#1:1056,16\n691#1:1115,3\n691#1:1118\n691#1:1119\n698#1:1120,6\n698#1:1126,3\n698#1:1129,2\n698#1:1174,2\n698#1:1176,3\n698#1:1179\n698#1:1180\n714#1:1181,6\n51#1:780\n122#1:793\n122#1:794,2\n198#1:820,2\n305#1:840\n628#1:899\n628#1:900,2\n633#1:956\n633#1:957,2\n670#1:1023\n670#1:1024,2\n691#1:1092\n691#1:1093,2\n698#1:1151\n698#1:1152,2\n70#1:781,4\n78#1:785,4\n86#1:789,4\n132#1:796,5\n162#1:803,5\n163#1:808,5\n186#1:814,5\n570#1:864,4\n133#1:801\n134#1:802\n178#1:813\n190#1:819\n340#1:844\n340#1:845,2\n391#1:862\n391#1:863\n628#1:885\n633#1:942\n670#1:1009\n691#1:1078\n698#1:1137\n628#1:879,6\n628#1:886,2\n628#1:891,8\n628#1:902,9\n628#1:914,8\n633#1:936,6\n633#1:943,2\n633#1:948,8\n633#1:959,9\n633#1:971,8\n670#1:1003,6\n670#1:1010,2\n670#1:1015,8\n670#1:1026,9\n670#1:1038,8\n691#1:1072,6\n691#1:1079,2\n691#1:1084,8\n691#1:1095,9\n691#1:1107,8\n698#1:1131,6\n698#1:1138,2\n698#1:1143,8\n698#1:1154,9\n698#1:1166,8\n628#1:888,3\n628#1:911,3\n633#1:945,3\n633#1:968,3\n670#1:1012,3\n670#1:1035,3\n691#1:1081,3\n691#1:1104,3\n698#1:1140,3\n698#1:1163,3\n*E\n"})
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j0 layoutNode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final c sentinelHead;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y innerCoordinator;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private f1 outerCoordinator;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.compose.ui.e.c tail;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private androidx.compose.ui.e.c head;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private p1.c<androidx.compose.ui.e.b> current;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private p1.c<androidx.compose.ui.e.b> buffer;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p1.c<androidx.compose.ui.e> stack;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private a cachedDiffer;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0082\u0004\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\u0014R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\"\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Lz2/d1$a;", "Lz2/q;", "Landroidx/compose/ui/e$c;", "node", "", "offset", "Lp1/c;", "Landroidx/compose/ui/e$b;", "before", "after", "", "shouldAttachOnInsert", "<init>", "(Lz2/d1;Landroidx/compose/ui/e$c;ILp1/c;Lp1/c;Z)V", "oldIndex", "newIndex", "a", "(II)Z", "", "c", "(I)V", "atIndex", "b", "(II)V", "d", "Landroidx/compose/ui/e$c;", "getNode", "()Landroidx/compose/ui/e$c;", "g", "(Landroidx/compose/ui/e$c;)V", "I", "getOffset", "()I", "h", "Lp1/c;", "getBefore", "()Lp1/c;", "f", "(Lp1/c;)V", "getAfter", "e", "Z", "getShouldAttachOnInsert", "()Z", "i", "(Z)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNodeChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeChain.kt\nandroidx/compose/ui/node/NodeChain$Differ\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n*L\n1#1,778:1\n472#2:779\n472#2:780\n472#2:781\n472#2:782\n472#2:785\n472#2:786\n82#3:783\n247#4:784\n*S KotlinDebug\n*F\n+ 1 NodeChain.kt\nandroidx/compose/ui/node/NodeChain$Differ\n*L\n405#1:779\n412#1:780\n413#1:781\n438#1:782\n454#1:785\n455#1:786\n439#1:783\n439#1:784\n*E\n"})
    private final class a implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private androidx.compose.ui.e.c node;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int offset;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private p1.c<androidx.compose.ui.e.b> before;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private p1.c<androidx.compose.ui.e.b> after;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private boolean shouldAttachOnInsert;

        public a(androidx.compose.ui.e.c cVar, @NotNull int i6, @NotNull p1.c<androidx.compose.ui.e.b> cVar2, p1.c<androidx.compose.ui.e.b> cVar3, boolean z5) {
            this.node = cVar;
            this.offset = i6;
            this.before = cVar2;
            this.after = cVar3;
            this.shouldAttachOnInsert = z5;
        }

        @Override // z2.q
        public boolean a(int oldIndex, int newIndex) {
            p1.c<androidx.compose.ui.e.b> cVar = this.before;
            int i6 = this.offset;
            return e1.c(cVar.content[oldIndex + i6], this.after.content[i6 + newIndex]) != 0;
        }

        @Override // z2.q
        public void b(int atIndex, int oldIndex) {
            androidx.compose.ui.e.c child = this.node.getChild();
            Intrinsics.checkNotNull(child);
            d1.d(d1.this);
            if ((h1.a(2) & child.getKindSet()) != 0) {
                f1 coordinator = child.getCoordinator();
                Intrinsics.checkNotNull(coordinator);
                f1 f1VarW2 = coordinator.getWrappedBy();
                f1 f1VarV2 = coordinator.getWrapped();
                Intrinsics.checkNotNull(f1VarV2);
                if (f1VarW2 != null) {
                    f1VarW2.D3(f1VarV2);
                }
                f1VarV2.E3(f1VarW2);
                d1.this.w(this.node, f1VarV2);
            }
            this.node = d1.this.h(child);
        }

        @Override // z2.q
        public void c(int newIndex) {
            int i6 = this.offset + newIndex;
            this.node = d1.this.g(this.after.content[i6], this.node);
            d1.d(d1.this);
            if (!this.shouldAttachOnInsert) {
                this.node.F2(true);
                return;
            }
            androidx.compose.ui.e.c child = this.node.getChild();
            Intrinsics.checkNotNull(child);
            f1 coordinator = child.getCoordinator();
            Intrinsics.checkNotNull(coordinator);
            e0 e0VarD = k.d(this.node);
            if (e0VarD != null) {
                f0 f0Var = new f0(d1.this.getLayoutNode(), e0VarD);
                this.node.L2(f0Var);
                d1.this.w(this.node, f0Var);
                f0Var.E3(coordinator.getWrappedBy());
                f0Var.D3(coordinator);
                coordinator.E3(f0Var);
            } else {
                this.node.L2(coordinator);
            }
            this.node.t2();
            this.node.z2();
            i1.a(this.node);
        }

        @Override // z2.q
        public void d(int oldIndex, int newIndex) {
            androidx.compose.ui.e.c child = this.node.getChild();
            Intrinsics.checkNotNull(child);
            this.node = child;
            p1.c<androidx.compose.ui.e.b> cVar = this.before;
            int i6 = this.offset;
            androidx.compose.ui.e.b bVar = cVar.content[oldIndex + i6];
            androidx.compose.ui.e.b bVar2 = this.after.content[i6 + newIndex];
            if (Intrinsics.areEqual(bVar, bVar2)) {
                d1.d(d1.this);
            } else {
                d1.this.G(bVar, bVar2, this.node);
                d1.d(d1.this);
            }
        }

        public final void e(@NotNull p1.c<androidx.compose.ui.e.b> cVar) {
            this.after = cVar;
        }

        public final void f(@NotNull p1.c<androidx.compose.ui.e.b> cVar) {
            this.before = cVar;
        }

        public final void g(@NotNull androidx.compose.ui.e.c cVar) {
            this.node = cVar;
        }

        public final void h(int i6) {
            this.offset = i6;
        }

        public final void i(boolean z5) {
            this.shouldAttachOnInsert = z5;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b`\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lz2/d1$b;", "", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface b {
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"z2/d1$c", "Landroidx/compose/ui/e$c;", "", "toString", "()Ljava/lang/String;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends androidx.compose.ui.e.c {
        c() {
        }

        public String toString() {
            return "<Head>";
        }
    }

    public d1(@NotNull j0 j0Var) {
        this.layoutNode = j0Var;
        c cVar = new c();
        cVar.B2(-1);
        this.sentinelHead = cVar;
        y yVar = new y(j0Var);
        this.innerCoordinator = yVar;
        this.outerCoordinator = yVar;
        g2 g2VarS3 = yVar.U2();
        this.tail = g2VarS3;
        this.head = g2VarS3;
        this.stack = new p1.c<>(new androidx.compose.ui.e[16], 0);
    }

    private final void B(int offset, p1.c<androidx.compose.ui.e.b> before, p1.c<androidx.compose.ui.e.b> after, androidx.compose.ui.e.c tail, boolean shouldAttachOnInsert) {
        c1.e(before.getSize() - offset, after.getSize() - offset, j(tail, offset, before, after, shouldAttachOnInsert));
        C();
    }

    private final void C() {
        int kindSet = 0;
        for (androidx.compose.ui.e.c parent = this.tail.getParent(); parent != null && parent != this.sentinelHead; parent = parent.getParent()) {
            kindSet |= parent.getKindSet();
            parent.B2(kindSet);
        }
    }

    private final androidx.compose.ui.e.c E(androidx.compose.ui.e.c paddedHead) {
        if (!(paddedHead == this.sentinelHead)) {
            w2.a.b("trimChain called on already trimmed chain");
        }
        androidx.compose.ui.e.c child = this.sentinelHead.getChild();
        if (child == null) {
            child = this.tail;
        }
        child.I2(null);
        this.sentinelHead.D2(null);
        this.sentinelHead.B2(-1);
        this.sentinelHead.L2(null);
        if (!(child != this.sentinelHead)) {
            w2.a.b("trimChain did not update the head");
        }
        return child;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(androidx.compose.ui.e.b prev, androidx.compose.ui.e.b next, androidx.compose.ui.e.c node) {
        if ((prev instanceof z0) && (next instanceof z0)) {
            e1.e((z0) next, node);
            if (node.getIsAttached()) {
                i1.e(node);
                return;
            } else {
                node.J2(true);
                return;
            }
        }
        if (!(node instanceof z2.c)) {
            w2.a.b("Unknown Modifier.Node type");
            return;
        }
        ((z2.c) node).R2(next);
        if (node.getIsAttached()) {
            i1.e(node);
        } else {
            node.J2(true);
        }
    }

    public static final /* synthetic */ b d(d1 d1Var) {
        d1Var.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.compose.ui.e.c g(androidx.compose.ui.e.b element, androidx.compose.ui.e.c parent) {
        androidx.compose.ui.e.c cVar;
        if (element instanceof z0) {
            cVar = ((z0) element).f();
            cVar.G2(i1.h(cVar));
        } else {
            cVar = new z2.c(element);
        }
        if (cVar.getIsAttached()) {
            w2.a.b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        cVar.F2(true);
        return r(cVar, parent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.compose.ui.e.c h(androidx.compose.ui.e.c node) {
        if (node.getIsAttached()) {
            i1.d(node);
            node.A2();
            node.u2();
        }
        return x(node);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int i() {
        return this.head.getAggregateChildKindSet();
    }

    private final a j(androidx.compose.ui.e.c head, int offset, p1.c<androidx.compose.ui.e.b> before, p1.c<androidx.compose.ui.e.b> after, boolean shouldAttachOnInsert) {
        a aVar = this.cachedDiffer;
        if (aVar == null) {
            a aVar2 = new a(head, offset, before, after, shouldAttachOnInsert);
            this.cachedDiffer = aVar2;
            return aVar2;
        }
        aVar.g(head);
        aVar.h(offset);
        aVar.f(before);
        aVar.e(after);
        aVar.i(shouldAttachOnInsert);
        return aVar;
    }

    private final androidx.compose.ui.e.c r(androidx.compose.ui.e.c node, androidx.compose.ui.e.c parent) {
        androidx.compose.ui.e.c child = parent.getChild();
        if (child != null) {
            child.I2(node);
            node.D2(child);
        }
        parent.D2(node);
        node.I2(parent);
        return node;
    }

    private final androidx.compose.ui.e.c v() {
        if (!(this.head != this.sentinelHead)) {
            w2.a.b("padChain called on already padded chain");
        }
        androidx.compose.ui.e.c cVar = this.head;
        cVar.I2(this.sentinelHead);
        this.sentinelHead.D2(cVar);
        return this.sentinelHead;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(androidx.compose.ui.e.c start, f1 coordinator) {
        for (androidx.compose.ui.e.c parent = start.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.sentinelHead) {
                j0 j0VarA0 = this.layoutNode.A0();
                coordinator.E3(j0VarA0 != null ? j0VarA0.X() : null);
                this.outerCoordinator = coordinator;
                return;
            } else {
                if ((h1.a(2) & parent.getKindSet()) != 0) {
                    return;
                }
                parent.L2(coordinator);
            }
        }
    }

    private final androidx.compose.ui.e.c x(androidx.compose.ui.e.c node) {
        androidx.compose.ui.e.c child = node.getChild();
        androidx.compose.ui.e.c parent = node.getParent();
        if (child != null) {
            child.I2(parent);
            node.D2(null);
        }
        if (parent != null) {
            parent.D2(child);
            node.I2(null);
        }
        Intrinsics.checkNotNull(parent);
        return parent;
    }

    public final void A() {
        for (androidx.compose.ui.e.c tail = getTail(); tail != null; tail = tail.getParent()) {
            if (tail.getIsAttached()) {
                tail.A2();
            }
        }
    }

    public final void D() {
        f1 f0Var;
        f1 f1Var = this.innerCoordinator;
        for (androidx.compose.ui.e.c parent = this.tail.getParent(); parent != null; parent = parent.getParent()) {
            e0 e0VarD = k.d(parent);
            if (e0VarD != null) {
                if (parent.getCoordinator() != null) {
                    f1 coordinator = parent.getCoordinator();
                    Intrinsics.checkNotNull(coordinator, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
                    f0Var = (f0) coordinator;
                    e0 e0VarT3 = f0Var.getLayoutModifierNode();
                    f0Var.X3(e0VarD);
                    if (e0VarT3 != parent) {
                        f0Var.l3();
                    }
                } else {
                    f0Var = new f0(this.layoutNode, e0VarD);
                    parent.L2(f0Var);
                }
                f1Var.E3(f0Var);
                f0Var.D3(f1Var);
                f1Var = f0Var;
            } else {
                parent.L2(f1Var);
            }
        }
        j0 j0VarA0 = this.layoutNode.A0();
        f1Var.E3(j0VarA0 != null ? j0VarA0.X() : null);
        this.outerCoordinator = f1Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void F(@NotNull androidx.compose.ui.e m6) throws KotlinNothingValueException {
        d1 d1Var;
        androidx.compose.ui.e.c cVarV = v();
        p1.c<androidx.compose.ui.e.b> cVar = this.current;
        int i6 = 0;
        int size = cVar != null ? cVar.getSize() : 0;
        p1.c<androidx.compose.ui.e.b> cVar2 = this.buffer;
        if (cVar2 == null) {
            cVar2 = new p1.c<>(new androidx.compose.ui.e.b[16], 0);
        }
        p1.c<androidx.compose.ui.e.b> cVarD = e1.d(m6, cVar2, this.stack);
        p1.c<androidx.compose.ui.e.b> cVar3 = null;
        if (cVarD.getSize() == size) {
            androidx.compose.ui.e.c child = cVarV.getChild();
            int i7 = 0;
            while (child != null && i7 < size) {
                if (cVar == null) {
                    w2.a.c("expected prior modifier list to be non-empty");
                    throw new KotlinNothingValueException();
                }
                androidx.compose.ui.e.b bVar = cVar.content[i7];
                androidx.compose.ui.e.b bVar2 = cVarD.content[i7];
                int iC = e1.c(bVar, bVar2);
                if (iC == 0) {
                    child = child.getParent();
                    break;
                }
                if (iC == 1) {
                    G(bVar, bVar2, child);
                }
                child = child.getChild();
                i7++;
            }
            androidx.compose.ui.e.c cVar4 = child;
            if (i7 >= size) {
                d1Var = this;
            } else {
                if (cVar == null) {
                    w2.a.c("expected prior modifier list to be non-empty");
                    throw new KotlinNothingValueException();
                }
                if (cVar4 == null) {
                    w2.a.c("structuralUpdate requires a non-null tail");
                    throw new KotlinNothingValueException();
                }
                d1Var = this;
                d1Var.B(i7, cVar, cVarD, cVar4, !this.layoutNode.M());
                i6 = 1;
            }
        } else {
            d1Var = this;
            if (d1Var.layoutNode.M() && size == 0) {
                androidx.compose.ui.e.c cVarG = cVarV;
                while (i6 < cVarD.getSize()) {
                    cVarG = d1Var.g(cVarD.content[i6], cVarG);
                    i6++;
                }
                d1Var.C();
            } else if (cVarD.getSize() != 0) {
                if (cVar == null) {
                    cVar = new p1.c<>(new androidx.compose.ui.e.b[16], 0);
                }
                p1.c<androidx.compose.ui.e.b> cVar5 = cVar;
                d1Var.B(0, cVar5, cVarD, cVarV, !d1Var.layoutNode.M());
                d1Var = d1Var;
                cVar = cVar5;
            } else {
                if (cVar == null) {
                    w2.a.c("expected prior modifier list to be non-empty");
                    throw new KotlinNothingValueException();
                }
                androidx.compose.ui.e.c child2 = cVarV.getChild();
                for (int i8 = 0; child2 != null && i8 < cVar.getSize(); i8++) {
                    child2 = d1Var.h(child2).getChild();
                }
                y yVar = d1Var.innerCoordinator;
                j0 j0VarA0 = d1Var.layoutNode.A0();
                yVar.E3(j0VarA0 != null ? j0VarA0.X() : null);
                d1Var.outerCoordinator = d1Var.innerCoordinator;
            }
            i6 = 1;
        }
        d1Var.current = cVarD;
        if (cVar != null) {
            cVar.j();
            cVar3 = cVar;
        }
        d1Var.buffer = cVar3;
        d1Var.head = d1Var.E(cVarV);
        if (i6 != 0) {
            d1Var.D();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final androidx.compose.ui.e.c getHead() {
        return this.head;
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final y getInnerCoordinator() {
        return this.innerCoordinator;
    }

    @NotNull
    /* JADX INFO: renamed from: m, reason: from getter */
    public final j0 getLayoutNode() {
        return this.layoutNode;
    }

    @NotNull
    public final List<ModifierInfo> n() {
        p1.c<androidx.compose.ui.e.b> cVar = this.current;
        if (cVar == null) {
            return CollectionsKt.emptyList();
        }
        int i6 = 0;
        p1.c cVar2 = new p1.c(new ModifierInfo[cVar.getSize()], 0);
        androidx.compose.ui.e.c head = getHead();
        while (head != null && head != getTail()) {
            f1 coordinator = head.getCoordinator();
            if (coordinator == null) {
                throw new IllegalArgumentException("getModifierInfo called on node with no coordinator");
            }
            q1 q1VarP2 = coordinator.getLayer();
            q1 q1VarP3 = this.innerCoordinator.getLayer();
            androidx.compose.ui.e.c child = head.getChild();
            if (child != this.tail || head.getCoordinator() == child.getCoordinator()) {
                q1VarP3 = null;
            }
            if (q1VarP2 == null) {
                q1VarP2 = q1VarP3;
            }
            cVar2.d(new ModifierInfo(cVar.content[i6], coordinator, q1VarP2));
            head = head.getChild();
            i6++;
        }
        return cVar2.i();
    }

    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    public final f1 getOuterCoordinator() {
        return this.outerCoordinator;
    }

    @NotNull
    /* JADX INFO: renamed from: p, reason: from getter */
    public final androidx.compose.ui.e.c getTail() {
        return this.tail;
    }

    public final boolean q(int type) {
        return (i() & type) != 0;
    }

    public final boolean s() {
        return this.sentinelHead.getChild() != null;
    }

    public final void t() {
        for (androidx.compose.ui.e.c head = getHead(); head != null; head = head.getChild()) {
            head.t2();
        }
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        if (this.head == this.tail) {
            sb.append("]");
        } else {
            for (androidx.compose.ui.e.c head = getHead(); head != null && head != getTail(); head = head.getChild()) {
                sb.append(String.valueOf(head));
                if (head.getChild() == this.tail) {
                    sb.append("]");
                    break;
                }
                sb.append(",");
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void u() {
        for (androidx.compose.ui.e.c tail = getTail(); tail != null; tail = tail.getParent()) {
            if (tail.getIsAttached()) {
                tail.u2();
            }
        }
    }

    public final void y() {
        for (androidx.compose.ui.e.c tail = getTail(); tail != null; tail = tail.getParent()) {
            if (tail.getIsAttached()) {
                tail.y2();
            }
        }
        A();
        u();
    }

    public final void z() {
        for (androidx.compose.ui.e.c head = getHead(); head != null; head = head.getChild()) {
            head.z2();
            if (head.getInsertedNodeAwaitingAttachForInvalidation()) {
                i1.a(head);
            }
            if (head.getUpdatedNodeAwaitingAttachForInvalidation()) {
                i1.e(head);
            }
            head.F2(false);
            head.J2(false);
        }
    }
}
