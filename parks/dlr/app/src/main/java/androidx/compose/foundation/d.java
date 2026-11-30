package androidx.compose.foundation;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.j4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0017J3\u0010!\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J<\u0010*\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"2\"\u0010'\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0%\u0012\u0006\u0012\u0004\u0018\u00010&0$H\u0096@¢\u0006\u0004\b(\u0010)J\u0017\u0010-\u001a\u00020\f2\u0006\u0010,\u001a\u00020+H\u0000¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000fH\u0000¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\fH\u0000¢\u0006\u0004\b1\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R \u0010?\u001a\b\u0012\u0004\u0012\u00020\f0;8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010<\u001a\u0004\b=\u0010>R(\u0010F\u001a\u00020\u00118\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b/\u0010@\u0012\u0004\bE\u0010\u000e\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010@R\u0016\u0010H\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00105R\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00105R\u0014\u0010M\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010LR\u001a\u0010R\u001a\u00020N8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010O\u001a\u0004\bP\u0010QR\u0014\u0010S\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010B¨\u0006T"}, d2 = {"Landroidx/compose/foundation/d;", "Landroidx/compose/foundation/OverscrollEffect;", "Landroid/content/Context;", "context", "Lx3/d;", "density", "Landroidx/compose/ui/graphics/i0;", "glowColor", "Landroidx/compose/foundation/layout/s2;", "glowDrawPadding", "<init>", "(Landroid/content/Context;Lx3/d;JLandroidx/compose/foundation/layout/s2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "d", "()V", "Lh2/e;", "delta", "", "l", "(J)Z", "scroll", "", "k", "(J)F", "h", "i", "j", "Ls2/e;", "source", "Lkotlin/Function1;", "performScroll", "applyToScroll-Rhakbz0", "(JILkotlin/jvm/functions/Function1;)J", "applyToScroll", "Lx3/y;", "velocity", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "performFling", "applyToFling-BMRW4eQ", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyToFling", "Lh2/k;", "size", "m", "(J)V", "e", "()J", "g", "a", "Lx3/d;", "b", "J", "pointerPosition", "Landroidx/compose/foundation/p0;", "c", "Landroidx/compose/foundation/p0;", "edgeEffectWrapper", "Ln1/b2;", "Ln1/b2;", "f", "()Ln1/b2;", "redrawSignal", "Z", "getInvalidationEnabled$foundation_release", "()Z", "setInvalidationEnabled$foundation_release", "(Z)V", "getInvalidationEnabled$foundation_release$annotations", "invalidationEnabled", "scrollCycleInProgress", "containerSize", "Lt2/z;", "pointerId", "Lt2/v0;", "Lt2/v0;", "pointerInputNode", "Lz2/j;", "Lz2/j;", "getNode", "()Lz2/j;", "node", "isInProgress", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 AndroidOverscroll.android.kt\nandroidx/compose/foundation/EdgeEffectWrapper\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,1073:1\n69#2:1074\n69#2:1077\n69#2:1080\n69#2:1083\n69#2:1086\n65#2:1089\n65#2:1092\n65#2:1095\n65#2:1098\n65#2:1101\n65#2:1108\n69#2:1111\n65#2:1113\n69#2:1116\n65#2:1118\n65#2:1121\n69#2:1124\n69#2:1127\n65#2:1155\n69#2:1159\n65#2:1172\n65#2:1175\n65#2:1178\n65#2:1181\n69#2:1184\n69#2:1187\n69#2:1190\n69#2:1193\n65#2:1196\n69#2:1199\n69#2:1206\n65#2:1209\n69#2:1212\n69#2:1219\n69#2:1222\n65#2:1225\n65#2:1232\n69#2:1235\n65#2:1238\n65#2:1245\n70#3:1075\n70#3:1078\n70#3:1081\n70#3:1084\n70#3:1087\n60#3:1090\n60#3:1093\n60#3:1096\n60#3:1099\n60#3:1102\n53#3,3:1105\n60#3:1109\n70#3:1112\n60#3:1114\n70#3:1117\n60#3:1119\n60#3:1122\n70#3:1125\n70#3:1128\n60#3:1131\n60#3:1134\n70#3:1137\n70#3:1140\n60#3:1148\n70#3:1151\n80#3:1153\n60#3:1156\n70#3:1160\n53#3,3:1164\n60#3:1173\n60#3:1176\n60#3:1179\n60#3:1182\n70#3:1185\n70#3:1188\n70#3:1191\n70#3:1194\n60#3:1197\n70#3:1200\n70#3:1204\n70#3:1207\n60#3:1210\n70#3:1213\n70#3:1217\n70#3:1220\n70#3:1223\n60#3:1226\n60#3:1230\n60#3:1233\n70#3:1236\n60#3:1239\n60#3:1243\n60#3:1246\n22#4:1076\n22#4:1079\n22#4:1082\n22#4:1085\n22#4:1088\n22#4:1091\n22#4:1094\n22#4:1097\n22#4:1100\n22#4:1103\n22#4:1110\n22#4:1115\n22#4:1120\n22#4:1123\n22#4:1126\n22#4:1129\n22#4:1132\n22#4:1135\n22#4:1138\n22#4:1141\n22#4:1149\n22#4:1157\n22#4:1161\n22#4:1174\n22#4:1177\n22#4:1180\n22#4:1183\n22#4:1186\n22#4:1189\n22#4:1192\n22#4:1195\n22#4:1198\n22#4:1201\n22#4:1205\n22#4:1208\n22#4:1211\n22#4:1214\n22#4:1218\n22#4:1221\n22#4:1224\n22#4:1227\n22#4:1231\n22#4:1234\n22#4:1237\n22#4:1240\n22#4:1244\n22#4:1247\n30#5:1104\n273#5:1154\n30#5:1163\n57#6:1130\n57#6:1133\n61#6:1136\n61#6:1139\n57#6:1147\n61#6:1150\n57#6:1158\n61#6:1162\n61#6:1202\n61#6:1203\n61#6:1215\n61#6:1216\n57#6:1228\n57#6:1229\n57#6:1241\n57#6:1242\n948#7,5:1142\n948#7,5:1167\n30#8:1152\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect\n*L\n562#1:1074\n563#1:1077\n572#1:1080\n574#1:1083\n583#1:1086\n589#1:1089\n590#1:1092\n599#1:1095\n601#1:1098\n610#1:1101\n628#1:1108\n628#1:1111\n629#1:1113\n629#1:1116\n648#1:1118\n651#1:1121\n658#1:1124\n661#1:1127\n776#1:1155\n777#1:1159\n850#1:1172\n851#1:1175\n854#1:1178\n855#1:1181\n858#1:1184\n859#1:1187\n862#1:1190\n863#1:1193\n870#1:1196\n871#1:1199\n877#1:1206\n884#1:1209\n885#1:1212\n892#1:1219\n899#1:1222\n900#1:1225\n907#1:1232\n914#1:1235\n915#1:1238\n922#1:1245\n562#1:1075\n563#1:1078\n572#1:1081\n574#1:1084\n583#1:1087\n589#1:1090\n590#1:1093\n599#1:1096\n601#1:1099\n610#1:1102\n614#1:1105,3\n628#1:1109\n628#1:1112\n629#1:1114\n629#1:1117\n648#1:1119\n651#1:1122\n658#1:1125\n661#1:1128\n696#1:1131\n700#1:1134\n708#1:1137\n712#1:1140\n764#1:1148\n764#1:1151\n764#1:1153\n776#1:1156\n777#1:1160\n778#1:1164,3\n850#1:1173\n851#1:1176\n854#1:1179\n855#1:1182\n858#1:1185\n859#1:1188\n862#1:1191\n863#1:1194\n870#1:1197\n871#1:1200\n873#1:1204\n877#1:1207\n884#1:1210\n885#1:1213\n888#1:1217\n892#1:1220\n899#1:1223\n900#1:1226\n903#1:1230\n907#1:1233\n914#1:1236\n915#1:1239\n918#1:1243\n922#1:1246\n562#1:1076\n563#1:1079\n572#1:1082\n574#1:1085\n583#1:1088\n589#1:1091\n590#1:1094\n599#1:1097\n601#1:1100\n610#1:1103\n628#1:1110\n629#1:1115\n648#1:1120\n651#1:1123\n658#1:1126\n661#1:1129\n696#1:1132\n700#1:1135\n708#1:1138\n712#1:1141\n764#1:1149\n776#1:1157\n777#1:1161\n850#1:1174\n851#1:1177\n854#1:1180\n855#1:1183\n858#1:1186\n859#1:1189\n862#1:1192\n863#1:1195\n870#1:1198\n871#1:1201\n873#1:1205\n877#1:1208\n884#1:1211\n885#1:1214\n888#1:1218\n892#1:1221\n899#1:1224\n900#1:1227\n903#1:1231\n907#1:1234\n914#1:1237\n915#1:1240\n918#1:1244\n922#1:1247\n614#1:1104\n775#1:1154\n778#1:1163\n696#1:1130\n700#1:1133\n708#1:1136\n712#1:1139\n764#1:1147\n764#1:1150\n776#1:1158\n777#1:1162\n871#1:1202\n873#1:1203\n885#1:1215\n888#1:1216\n900#1:1228\n903#1:1229\n915#1:1241\n918#1:1242\n755#1:1142,5\n834#1:1167,5\n764#1:1152\n*E\n"})
public final class d implements OverscrollEffect {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x3.d density;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long pointerPosition;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p0 edgeEffectWrapper;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2<Unit> redrawSignal;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean invalidationEnabled;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean scrollCycleInProgress;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private long containerSize;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long pointerId;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t2.v0 pointerInputNode;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z2.j node;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect", f = "AndroidOverscroll.android.kt", i = {1}, l = {688, 720}, m = "applyToFling-BMRW4eQ", n = {"remainingVelocity"}, s = {"J$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        long f3094o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f3095p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f3097r;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f3095p = obj;
            this.f3097r |= androidx.customview.widget.a.INVALID_ID;
            return d.this.mo7applyToFlingBMRW4eQ(0L, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "", "<anonymous>", "(Lt2/c;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1", f = "AndroidOverscroll.android.kt", i = {0, 1}, l = {783, 787}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture"}, s = {"L$0", "L$0"})
        @SourceDebugExtension({"SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1073:1\n231#2,2:1074\n35#2,5:1076\n233#2:1081\n118#2:1082\n35#2,5:1083\n119#2:1088\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1\n*L\n787#1:1074,2\n787#1:1076,5\n787#1:1081\n791#1:1082\n791#1:1083,5\n791#1:1088\n*E\n"})
        static final class a extends RestrictedSuspendLambda implements Function2<t2.c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f3099o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private /* synthetic */ Object f3100p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ d f3101q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f3101q = dVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f3101q, continuation);
                aVar.f3100p = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:26:0x0096  */
            /* JADX WARN: Code duplicated, block: B:29:0x00ac A[LOOP:1: B:25:0x0094->B:29:0x00ac, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:44:0x00b0 A[EDGE_INSN: B:44:0x00b0->B:31:0x00b0 BREAK  A[LOOP:1: B:25:0x0094->B:29:0x00ac], SYNTHETIC] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005e -> B:18:0x0061). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                /*
                    Method dump skipped, instruction units count: 227
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.d.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(t2.c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        b() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(t2.j0 j0Var, Continuation<? super Unit> continuation) {
            Object objD = p001d0.y0.d(j0Var, new a(d.this, null), continuation);
            return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
        }
    }

    public /* synthetic */ d(Context context, x3.d dVar, long j6, androidx.compose.foundation.layout.s2 s2Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, dVar, j6, s2Var);
    }

    private final void d() {
        boolean z5;
        p0 p0Var = this.edgeEffectWrapper;
        EdgeEffect edgeEffect = p0Var.topEffect;
        boolean z6 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z5 = !edgeEffect.isFinished();
        } else {
            z5 = false;
        }
        EdgeEffect edgeEffect2 = p0Var.bottomEffect;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z5 = !edgeEffect2.isFinished() || z5;
        }
        EdgeEffect edgeEffect3 = p0Var.leftEffect;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z5 = !edgeEffect3.isFinished() || z5;
        }
        EdgeEffect edgeEffect4 = p0Var.rightEffect;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !z5) {
                z6 = false;
            }
            z5 = z6;
        }
        if (z5) {
            g();
        }
    }

    private final float h(long scroll) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (e() >> 32));
        int i6 = (int) (scroll & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i6) / Float.intBitsToFloat((int) (this.containerSize & 4294967295L));
        EdgeEffect edgeEffectG = this.edgeEffectWrapper.g();
        n0 n0Var = n0.f4200a;
        return n0Var.c(edgeEffectG) == 0.0f ? (-n0Var.e(edgeEffectG, -fIntBitsToFloat2, 1 - fIntBitsToFloat)) * Float.intBitsToFloat((int) (this.containerSize & 4294967295L)) : Float.intBitsToFloat(i6);
    }

    private final float i(long scroll) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (e() & 4294967295L));
        int i6 = (int) (scroll >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i6) / Float.intBitsToFloat((int) (this.containerSize >> 32));
        EdgeEffect edgeEffectI = this.edgeEffectWrapper.i();
        n0 n0Var = n0.f4200a;
        return n0Var.c(edgeEffectI) == 0.0f ? n0Var.e(edgeEffectI, fIntBitsToFloat2, 1 - fIntBitsToFloat) * Float.intBitsToFloat((int) (this.containerSize >> 32)) : Float.intBitsToFloat(i6);
    }

    private final float j(long scroll) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (e() & 4294967295L));
        int i6 = (int) (scroll >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i6) / Float.intBitsToFloat((int) (this.containerSize >> 32));
        EdgeEffect edgeEffectK = this.edgeEffectWrapper.k();
        n0 n0Var = n0.f4200a;
        return n0Var.c(edgeEffectK) == 0.0f ? (-n0Var.e(edgeEffectK, -fIntBitsToFloat2, fIntBitsToFloat)) * Float.intBitsToFloat((int) (this.containerSize >> 32)) : Float.intBitsToFloat(i6);
    }

    private final float k(long scroll) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (e() >> 32));
        int i6 = (int) (scroll & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i6) / Float.intBitsToFloat((int) (this.containerSize & 4294967295L));
        EdgeEffect edgeEffectM = this.edgeEffectWrapper.m();
        n0 n0Var = n0.f4200a;
        return n0Var.c(edgeEffectM) == 0.0f ? n0Var.e(edgeEffectM, fIntBitsToFloat2, fIntBitsToFloat) * Float.intBitsToFloat((int) (this.containerSize & 4294967295L)) : Float.intBitsToFloat(i6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002d  */
    private final boolean l(long delta) {
        boolean zS;
        if (this.edgeEffectWrapper.s()) {
            int i6 = (int) (delta >> 32);
            if (Float.intBitsToFloat(i6) < 0.0f) {
                n0.f4200a.f(this.edgeEffectWrapper.i(), Float.intBitsToFloat(i6));
                zS = this.edgeEffectWrapper.s();
            } else {
                zS = false;
            }
        } else {
            zS = false;
        }
        if (this.edgeEffectWrapper.v()) {
            int i7 = (int) (delta >> 32);
            if (Float.intBitsToFloat(i7) > 0.0f) {
                n0.f4200a.f(this.edgeEffectWrapper.k(), Float.intBitsToFloat(i7));
                zS = zS || this.edgeEffectWrapper.v();
            }
        }
        if (this.edgeEffectWrapper.z()) {
            int i8 = (int) (delta & 4294967295L);
            if (Float.intBitsToFloat(i8) < 0.0f) {
                n0.f4200a.f(this.edgeEffectWrapper.m(), Float.intBitsToFloat(i8));
                zS = zS || this.edgeEffectWrapper.z();
            }
        }
        if (this.edgeEffectWrapper.p()) {
            int i9 = (int) (delta & 4294967295L);
            if (Float.intBitsToFloat(i9) > 0.0f) {
                n0.f4200a.f(this.edgeEffectWrapper.g(), Float.intBitsToFloat(i9));
                return zS || this.edgeEffectWrapper.p();
            }
        }
        return zS;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r14.invoke(r11, r0) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0134, code lost:
    
        if (r15 == r1) goto L50;
     */
    @Override // androidx.compose.foundation.OverscrollEffect
    @Nullable
    /* JADX INFO: renamed from: applyToFling-BMRW4eQ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo7applyToFlingBMRW4eQ(long j6, @NotNull Function2<? super x3.y, ? super Continuation<? super x3.y>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        a aVar;
        float fA;
        float fA2;
        long jK;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f3097r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f3097r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objInvoke = aVar.f3095p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f3097r;
        if (i7 != 0) {
            if (i7 == 1) {
                ResultKt.throwOnFailure(objInvoke);
                return Unit.INSTANCE;
            }
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jK = aVar.f3094o;
            ResultKt.throwOnFailure(objInvoke);
            long jK2 = x3.y.k(jK, ((x3.y) objInvoke).getPackedValue());
            this.scrollCycleInProgress = false;
            if (x3.y.h(jK2) > 0.0f) {
                n0.f4200a.d(this.edgeEffectWrapper.i(), MathKt.roundToInt(x3.y.h(jK2)));
            } else if (x3.y.h(jK2) < 0.0f) {
                n0.f4200a.d(this.edgeEffectWrapper.k(), -MathKt.roundToInt(x3.y.h(jK2)));
            }
            if (x3.y.i(jK2) > 0.0f) {
                n0.f4200a.d(this.edgeEffectWrapper.m(), MathKt.roundToInt(x3.y.i(jK2)));
            } else if (x3.y.i(jK2) < 0.0f) {
                n0.f4200a.d(this.edgeEffectWrapper.g(), -MathKt.roundToInt(x3.y.i(jK2)));
            }
            d();
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objInvoke);
        if (h2.k.m(this.containerSize)) {
            x3.y yVarB = x3.y.b(j6);
            aVar.f3097r = 1;
        } else {
            if (!this.edgeEffectWrapper.u() || x3.y.h(j6) >= 0.0f) {
                fA = (!this.edgeEffectWrapper.x() || x3.y.h(j6) <= 0.0f) ? 0.0f : -n0.f4200a.a(this.edgeEffectWrapper.k(), -x3.y.h(j6), Float.intBitsToFloat((int) (this.containerSize >> 32)), this.density);
            } else {
                fA = n0.f4200a.a(this.edgeEffectWrapper.i(), x3.y.h(j6), Float.intBitsToFloat((int) (this.containerSize >> 32)), this.density);
            }
            if (!this.edgeEffectWrapper.B() || x3.y.i(j6) >= 0.0f) {
                fA2 = (!this.edgeEffectWrapper.r() || x3.y.i(j6) <= 0.0f) ? 0.0f : -n0.f4200a.a(this.edgeEffectWrapper.g(), -x3.y.i(j6), Float.intBitsToFloat((int) (4294967295L & this.containerSize)), this.density);
            } else {
                fA2 = n0.f4200a.a(this.edgeEffectWrapper.m(), x3.y.i(j6), Float.intBitsToFloat((int) (4294967295L & this.containerSize)), this.density);
            }
            long jA = x3.z.a(fA, fA2);
            if (!x3.y.g(jA, x3.y.INSTANCE.a())) {
                g();
            }
            jK = x3.y.k(j6, jA);
            x3.y yVarB2 = x3.y.b(jK);
            aVar.f3094o = jK;
            aVar.f3097r = 2;
            objInvoke = function2.invoke(yVarB2, aVar);
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x022a  */
    /* JADX WARN: Code duplicated, block: B:105:0x022f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0237  */
    /* JADX WARN: Code duplicated, block: B:108:0x023b  */
    /* JADX WARN: Code duplicated, block: B:110:0x023e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:112:0x0242  */
    /* JADX WARN: Code duplicated, block: B:23:0x0081  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b8 A[PHI: r11
  0x00b8: PHI (r11v9 float) = (r11v8 float), (r11v12 float) binds: [B:43:0x00e9, B:32:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:58:0x0132 A[PHI: r14
  0x0132: PHI (r14v9 float) = (r14v8 float), (r14v12 float) binds: [B:67:0x0162, B:56:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: applyToScroll-Rhakbz0 */
    public long mo8applyToScrollRhakbz0(long delta, int source, @NotNull Function1<? super h2.e, h2.e> performScroll) {
        float fH;
        float fIntBitsToFloat;
        float fJ;
        float fIntBitsToFloat2;
        boolean z5;
        boolean z6;
        int i6;
        boolean z7;
        if (h2.k.m(this.containerSize)) {
            return ((h2.e) performScroll.invoke(h2.e.d(delta))).getPackedValue();
        }
        if (!this.scrollCycleInProgress) {
            if (this.edgeEffectWrapper.u()) {
                i(h2.e.INSTANCE.c());
            }
            if (this.edgeEffectWrapper.x()) {
                j(h2.e.INSTANCE.c());
            }
            if (this.edgeEffectWrapper.B()) {
                k(h2.e.INSTANCE.c());
            }
            if (this.edgeEffectWrapper.r()) {
                h(h2.e.INSTANCE.c());
            }
            this.scrollCycleInProgress = true;
        }
        float fC = f.c(source);
        long jR = h2.e.r(delta, fC);
        int i7 = (int) (delta & 4294967295L);
        if (Float.intBitsToFloat(i7) == 0.0f) {
            fIntBitsToFloat = 0.0f;
        } else if (this.edgeEffectWrapper.B() && Float.intBitsToFloat(i7) < 0.0f) {
            fH = k(jR);
            if (!this.edgeEffectWrapper.B()) {
                this.edgeEffectWrapper.m().finish();
            }
            if (fH == Float.intBitsToFloat((int) (jR & 4294967295L))) {
                fIntBitsToFloat = Float.intBitsToFloat(i7);
            } else {
                fIntBitsToFloat = fH / fC;
            }
        } else if (!this.edgeEffectWrapper.r() || Float.intBitsToFloat(i7) <= 0.0f) {
            fIntBitsToFloat = 0.0f;
        } else {
            fH = h(jR);
            if (!this.edgeEffectWrapper.r()) {
                this.edgeEffectWrapper.g().finish();
            }
            if (fH == Float.intBitsToFloat((int) (jR & 4294967295L))) {
                fIntBitsToFloat = Float.intBitsToFloat(i7);
            } else {
                fIntBitsToFloat = fH / fC;
            }
        }
        int i8 = (int) (delta >> 32);
        if (Float.intBitsToFloat(i8) == 0.0f) {
            fIntBitsToFloat2 = 0.0f;
        } else if (this.edgeEffectWrapper.u() && Float.intBitsToFloat(i8) < 0.0f) {
            fJ = i(jR);
            if (!this.edgeEffectWrapper.u()) {
                this.edgeEffectWrapper.i().finish();
            }
            if (fJ == Float.intBitsToFloat((int) (jR >> 32))) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i8);
            } else {
                fIntBitsToFloat2 = fJ / fC;
            }
        } else if (!this.edgeEffectWrapper.x() || Float.intBitsToFloat(i8) <= 0.0f) {
            fIntBitsToFloat2 = 0.0f;
        } else {
            fJ = j(jR);
            if (!this.edgeEffectWrapper.x()) {
                this.edgeEffectWrapper.k().finish();
            }
            if (fJ == Float.intBitsToFloat((int) (jR >> 32))) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i8);
            } else {
                fIntBitsToFloat2 = fJ / fC;
            }
        }
        long jE = h2.e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L));
        h2.e.Companion companion = h2.e.INSTANCE;
        if (!h2.e.j(jE, companion.c())) {
            g();
        }
        long jP = h2.e.p(delta, jE);
        long packedValue = ((h2.e) performScroll.invoke(h2.e.d(jP))).getPackedValue();
        long jP2 = h2.e.p(jP, packedValue);
        if ((Float.intBitsToFloat((int) (jP >> 32)) != 0.0f || Float.intBitsToFloat((int) (jP & 4294967295L)) != 0.0f) && (Float.intBitsToFloat((int) (packedValue >> 32)) != 0.0f || Float.intBitsToFloat((int) (packedValue & 4294967295L)) != 0.0f)) {
            p0 p0Var = this.edgeEffectWrapper;
            if (p0Var.u() || p0Var.B() || p0Var.x() || p0Var.r()) {
                d();
            }
        }
        if (s2.e.e(source, s2.e.INSTANCE.c())) {
            int i9 = (int) (jP2 >> 32);
            if (Float.intBitsToFloat(i9) > 0.5f) {
                i(jP2);
            } else {
                if (Float.intBitsToFloat(i9) < -0.5f) {
                    j(jP2);
                } else {
                    z6 = false;
                }
                i6 = (int) (jP2 & 4294967295L);
                if (Float.intBitsToFloat(i6) > 0.5f) {
                    k(jP2);
                } else {
                    if (Float.intBitsToFloat(i6) < -0.5f) {
                        h(jP2);
                    } else {
                        z7 = false;
                    }
                    if (!z6 || z7) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                }
                z7 = true;
                if (z6) {
                }
                z5 = true;
            }
            z6 = true;
            i6 = (int) (jP2 & 4294967295L);
            if (Float.intBitsToFloat(i6) > 0.5f) {
                k(jP2);
            } else {
                if (Float.intBitsToFloat(i6) < -0.5f) {
                    h(jP2);
                } else {
                    z7 = false;
                }
                if (z6) {
                }
                z5 = true;
            }
            z7 = true;
            if (z6) {
            }
            z5 = true;
        } else {
            z5 = false;
        }
        if (!h2.e.j(jP, companion.c())) {
            z5 = l(delta) || z5;
        }
        if (z5) {
            g();
        }
        return h2.e.q(jE, packedValue);
    }

    public final long e() {
        long jB = this.pointerPosition;
        if ((9223372034707292159L & jB) == 9205357640488583168L) {
            jB = h2.l.b(this.containerSize);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jB >> 32)) / Float.intBitsToFloat((int) (this.containerSize >> 32));
        return h2.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jB & 4294967295L)) / Float.intBitsToFloat((int) (this.containerSize & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
    }

    @NotNull
    public final p008n1.b2<Unit> f() {
        return this.redrawSignal;
    }

    public final void g() {
        if (this.invalidationEnabled) {
            this.redrawSignal.setValue(Unit.INSTANCE);
        }
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    @NotNull
    public z2.j getNode() {
        return this.node;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public boolean isInProgress() {
        p0 p0Var = this.edgeEffectWrapper;
        EdgeEffect edgeEffect = p0Var.topEffect;
        if (edgeEffect != null && n0.f4200a.c(edgeEffect) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect2 = p0Var.bottomEffect;
        if (edgeEffect2 != null && n0.f4200a.c(edgeEffect2) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect3 = p0Var.leftEffect;
        if (edgeEffect3 != null && n0.f4200a.c(edgeEffect3) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect4 = p0Var.rightEffect;
        return (edgeEffect4 == null || n0.f4200a.c(edgeEffect4) == 0.0f) ? false : true;
    }

    public final void m(long size) {
        boolean zH = h2.k.h(this.containerSize, h2.k.INSTANCE.b());
        boolean zH2 = h2.k.h(size, this.containerSize);
        this.containerSize = size;
        if (!zH2) {
            p0 p0Var = this.edgeEffectWrapper;
            int iRoundToInt = MathKt.roundToInt(Float.intBitsToFloat((int) (size >> 32)));
            p0Var.C(x3.r.c((((long) MathKt.roundToInt(Float.intBitsToFloat((int) (size & 4294967295L)))) & 4294967295L) | (((long) iRoundToInt) << 32)));
        }
        if (zH || zH2) {
            return;
        }
        d();
    }

    private d(Context context, x3.d dVar, long j6, androidx.compose.foundation.layout.s2 s2Var) {
        this.density = dVar;
        this.pointerPosition = h2.e.INSTANCE.b();
        p0 p0Var = new p0(context, androidx.compose.ui.graphics.k0.j(j6));
        this.edgeEffectWrapper = p0Var;
        this.redrawSignal = j4.h(Unit.INSTANCE, j4.j());
        this.invalidationEnabled = true;
        this.containerSize = h2.k.INSTANCE.b();
        this.pointerId = t2.z.a(-1L);
        t2.v0 v0VarA = t2.t0.a(new b());
        this.pointerInputNode = v0VarA;
        this.node = Build.VERSION.SDK_INT >= 31 ? new a3(v0VarA, this, p0Var) : new w0(v0VarA, this, p0Var, s2Var);
    }
}
