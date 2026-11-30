package vm0;

import java.util.Arrays;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xm0.DeltaCounter;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 =*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001kB1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB)\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007¢\u0006\u0004\b\u000b\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0001\u001a\u00028\u00012\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0001\u0010\u0014J;\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J?\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00028\u00012\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ?\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u001e\u001a\u00020\u00042\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010!J5\u0010\"\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010#JQ\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00028\u00002\u0006\u0010&\u001a\u00028\u00012\u0006\u0010'\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b(\u0010)JS\u0010*\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00028\u00002\u0006\u0010&\u001a\u00028\u00012\u0006\u0010'\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b*\u0010+J]\u00102\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00028\u00002\u0006\u0010.\u001a\u00028\u00012\u0006\u0010/\u001a\u00020\u00042\u0006\u00100\u001a\u00028\u00002\u0006\u00101\u001a\u00028\u00012\u0006\u0010'\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b2\u00103JA\u00104\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0002¢\u0006\u0004\b4\u00105J9\u00107\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u00106\u001a\u00020\u00042\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0002¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b=\u0010>J?\u0010?\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00012\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0002¢\u0006\u0004\b?\u0010@J9\u0010A\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u0015\u001a\u00028\u00002\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0002¢\u0006\u0004\bA\u0010BJA\u0010C\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00012\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0002¢\u0006\u0004\bC\u0010@J?\u0010G\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010F\u001a\u00020E2\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\bG\u0010HJ[\u0010I\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\u0006\u0010F\u001a\u00020E2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0004H\u0002¢\u0006\u0004\bK\u0010LJ#\u0010M\u001a\u00020\u000f2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H\u0002¢\u0006\u0004\bM\u0010NJ_\u0010P\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0012\u0010O\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\bP\u0010QJ\u000f\u00106\u001a\u00020\u0004H\u0000¢\u0006\u0004\b6\u0010LJ\u0017\u0010R\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0004\bR\u0010\u0011J\u0017\u0010S\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0004\bU\u0010TJ#\u0010V\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u001e\u001a\u00020\u0004H\u0000¢\u0006\u0004\bV\u0010WJ%\u0010Y\u001a\u00020\u000f2\u0006\u0010X\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010'\u001a\u00020\u0004¢\u0006\u0004\bY\u0010ZJ'\u0010[\u001a\u0004\u0018\u00018\u00012\u0006\u0010X\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010'\u001a\u00020\u0004¢\u0006\u0004\b[\u0010\\JQ\u0010]\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010'\u001a\u00020\u00042\u0006\u0010F\u001a\u00020E2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a¢\u0006\u0004\b]\u0010^JM\u0010_\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010X\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00012\u0006\u0010'\u001a\u00020\u00042\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a¢\u0006\u0004\b_\u0010`JG\u0010a\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010X\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010'\u001a\u00020\u00042\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a¢\u0006\u0004\ba\u0010bJO\u0010c\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010X\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00012\u0006\u0010'\u001a\u00020\u00042\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a¢\u0006\u0004\bc\u0010`JI\u0010i\u001a\u00020\u000f\"\u0004\b\u0002\u0010d\"\u0004\b\u0003\u0010e2\u0012\u0010f\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002\u0018\u0010h\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00020\u000f0gH\u0000¢\u0006\u0004\bi\u0010jR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010VR\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010VR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010lR4\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u000e\u0010m\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00078\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b;\u0010n\u001a\u0004\bo\u0010p¨\u0006q"}, d2 = {"Lvm0/t;", "K", "V", "", "", "dataMap", "nodeMap", "", "buffer", "Lxm0/e;", "ownedBy", "<init>", "(II[Ljava/lang/Object;Lxm0/e;)V", "(II[Ljava/lang/Object;)V", "positionMask", "", "o", "(I)Z", "keyIndex", "p", "(I)Ljava/lang/Object;", "key", "value", "owner", "w", "(ILjava/lang/Object;Ljava/lang/Object;Lxm0/e;)Lvm0/t;", "Lvm0/f;", "mutator", "H", "(ILjava/lang/Object;Lvm0/f;)Lvm0/t;", "nodeIndex", "newNode", "G", "(ILvm0/t;Lxm0/e;)Lvm0/t;", "E", "(IILxm0/e;)Lvm0/t;", "newKeyHash", "newKey", "newValue", "shift", "b", "(IIILjava/lang/Object;Ljava/lang/Object;ILxm0/e;)[Ljava/lang/Object;", "x", "(IIILjava/lang/Object;Ljava/lang/Object;ILxm0/e;)Lvm0/t;", "keyHash1", "key1", "value1", "keyHash2", "key2", "value2", "q", "(ILjava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;ILxm0/e;)Lvm0/t;", "D", "(IILvm0/f;)Lvm0/t;", "i", "v", "(ILvm0/f;)Lvm0/t;", "f", "(Ljava/lang/Object;)I", "d", "(Ljava/lang/Object;)Z", "e", "(Ljava/lang/Object;)Ljava/lang/Object;", "r", "(Ljava/lang/Object;Ljava/lang/Object;Lvm0/f;)Lvm0/t;", "u", "(Ljava/lang/Object;Lvm0/f;)Lvm0/t;", "t", "otherNode", "Lxm0/b;", "intersectionCounter", "s", "(Lvm0/t;Lxm0/b;Lxm0/e;)Lvm0/t;", "A", "(Lvm0/t;IILxm0/b;Lvm0/f;)Lvm0/t;", "c", "()I", "h", "(Lvm0/t;)Z", "targetNode", "F", "(Lvm0/t;Lvm0/t;IILxm0/e;)Lvm0/t;", "n", "j", "(I)I", "J", "I", "(I)Lvm0/t;", "keyHash", "g", "(ILjava/lang/Object;I)Z", "l", "(ILjava/lang/Object;I)Ljava/lang/Object;", "z", "(Lvm0/t;ILxm0/b;Lvm0/f;)Lvm0/t;", "y", "(ILjava/lang/Object;Ljava/lang/Object;ILvm0/f;)Lvm0/t;", "B", "(ILjava/lang/Object;ILvm0/f;)Lvm0/t;", "C", "K1", "V1", "that", "Lkotlin/Function2;", "equalityComparator", "k", "(Lvm0/t;Lkotlin/jvm/functions/Function2;)Z", "a", "Lxm0/e;", "<set-?>", "[Ljava/lang/Object;", "m", "()[Ljava/lang/Object;", "kotlinx-collections-immutable"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTrieNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrieNode.kt\nkotlinx/collections/immutable/implementations/immutableMap/TrieNode\n+ 2 ForEachOneBit.kt\nkotlinx/collections/immutable/internal/ForEachOneBitKt\n+ 3 TrieNode.kt\nkotlinx/collections/immutable/implementations/immutableMap/TrieNode$ModificationResult\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,908:1\n10#2,9:909\n10#2,9:918\n10#2,9:927\n83#3:936\n1#4:937\n1726#5,3:938\n26#6:941\n*S KotlinDebug\n*F\n+ 1 TrieNode.kt\nkotlinx/collections/immutable/implementations/immutableMap/TrieNode\n*L\n614#1:909,9\n631#1:918,9\n635#1:927,9\n683#1:936\n683#1:937\n857#1:938,3\n906#1:941\n*E\n"})
public final class t<K, V> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final t f = new t(0, 0, new Object[0]);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int dataMap;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int nodeMap;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final xm0.e ownedBy;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private Object[] buffer;

    /* JADX INFO: renamed from: vm0.t$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lvm0/t$a;", "", "<init>", "()V", "Lvm0/t;", "", "EMPTY", "Lvm0/t;", "a", "()Lvm0/t;", "kotlinx-collections-immutable"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final t a() {
            return t.f;
        }

        private Companion() {
        }
    }

    public t(int i, int i2, @NotNull Object[] objArr, @Nullable xm0.e eVar) {
        Intrinsics.checkNotNullParameter(objArr, "buffer");
        this.dataMap = i;
        this.nodeMap = i2;
        this.ownedBy = eVar;
        this.buffer = objArr;
    }

    private final t<K, V> A(t<K, V> otherNode, int positionMask, int shift, DeltaCounter intersectionCounter, f<K, V> mutator) {
        if (o(positionMask)) {
            t<K, V> tVarI = I(J(positionMask));
            if (otherNode.o(positionMask)) {
                return tVarI.z(otherNode.I(otherNode.J(positionMask)), shift + 5, intersectionCounter, mutator);
            }
            if (!otherNode.n(positionMask)) {
                return tVarI;
            }
            int iJ = otherNode.j(positionMask);
            K kP = otherNode.p(iJ);
            V vK = otherNode.K(iJ);
            int size = mutator.size();
            t<K, V> tVarY = tVarI.y(kP != null ? kP.hashCode() : 0, kP, vK, shift + 5, mutator);
            if (mutator.size() == size) {
                intersectionCounter.c(intersectionCounter.getCount() + 1);
            }
            return tVarY;
        }
        if (!otherNode.o(positionMask)) {
            int iJ2 = j(positionMask);
            K kP2 = p(iJ2);
            V vK2 = K(iJ2);
            int iJ3 = otherNode.j(positionMask);
            K kP3 = otherNode.p(iJ3);
            return q(kP2 != null ? kP2.hashCode() : 0, kP2, vK2, kP3 != null ? kP3.hashCode() : 0, kP3, otherNode.K(iJ3), shift + 5, mutator.getOwnership());
        }
        t<K, V> tVarI2 = otherNode.I(otherNode.J(positionMask));
        if (!n(positionMask)) {
            return tVarI2;
        }
        int iJ4 = j(positionMask);
        K kP4 = p(iJ4);
        int i = shift + 5;
        if (!tVarI2.g(kP4 != null ? kP4.hashCode() : 0, kP4, i)) {
            return tVarI2.y(kP4 != null ? kP4.hashCode() : 0, kP4, K(iJ4), i, mutator);
        }
        intersectionCounter.c(intersectionCounter.getCount() + 1);
        return tVarI2;
    }

    private final t<K, V> D(int keyIndex, int positionMask, f<K, V> mutator) {
        mutator.l(mutator.size() - 1);
        mutator.k(K(keyIndex));
        if (this.buffer.length == 2) {
            return null;
        }
        if (this.ownedBy != mutator.getOwnership()) {
            return new t<>(positionMask ^ this.dataMap, this.nodeMap, x.g(this.buffer, keyIndex), mutator.getOwnership());
        }
        this.buffer = x.g(this.buffer, keyIndex);
        this.dataMap ^= positionMask;
        return this;
    }

    private final t<K, V> E(int nodeIndex, int positionMask, xm0.e owner) {
        Object[] objArr = this.buffer;
        if (objArr.length == 1) {
            return null;
        }
        if (this.ownedBy != owner) {
            return new t<>(this.dataMap, this.nodeMap ^ positionMask, x.h(objArr, nodeIndex), owner);
        }
        this.buffer = x.h(objArr, nodeIndex);
        this.nodeMap ^= positionMask;
        return this;
    }

    private final t<K, V> F(t<K, V> targetNode, t<K, V> newNode, int nodeIndex, int positionMask, xm0.e owner) {
        if (newNode == null) {
            return E(nodeIndex, positionMask, owner);
        }
        return targetNode != newNode ? G(nodeIndex, newNode, owner) : this;
    }

    private final t<K, V> G(int nodeIndex, t<K, V> newNode, xm0.e owner) {
        xm0.a.a(newNode.ownedBy == owner);
        Object[] objArr = this.buffer;
        if (objArr.length == 1 && newNode.buffer.length == 2 && newNode.nodeMap == 0) {
            newNode.dataMap = this.nodeMap;
            return newNode;
        }
        if (this.ownedBy == owner) {
            objArr[nodeIndex] = newNode;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[nodeIndex] = newNode;
        return new t<>(this.dataMap, this.nodeMap, objArrCopyOf, owner);
    }

    private final t<K, V> H(int keyIndex, V value, f<K, V> mutator) {
        if (this.ownedBy == mutator.getOwnership()) {
            this.buffer[keyIndex + 1] = value;
            return this;
        }
        mutator.i(mutator.getModCount() + 1);
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[keyIndex + 1] = value;
        return new t<>(this.dataMap, this.nodeMap, objArrCopyOf, mutator.getOwnership());
    }

    private final V K(int keyIndex) {
        return (V) this.buffer[keyIndex + 1];
    }

    private final Object[] b(int keyIndex, int positionMask, int newKeyHash, K newKey, V newValue, int shift, xm0.e owner) {
        K kP = p(keyIndex);
        return x.i(this.buffer, keyIndex, J(positionMask) + 1, q(kP != null ? kP.hashCode() : 0, kP, K(keyIndex), newKeyHash, newKey, newValue, shift + 5, owner));
    }

    private final int c() {
        if (this.nodeMap == 0) {
            return this.buffer.length / 2;
        }
        int iBitCount = Integer.bitCount(this.dataMap);
        int length = this.buffer.length;
        for (int i = iBitCount * 2; i < length; i++) {
            iBitCount += I(i).c();
        }
        return iBitCount;
    }

    private final boolean d(K key) {
        return f(key) != -1;
    }

    private final V e(K key) {
        int iF = f(key);
        if (iF != -1) {
            return K(iF);
        }
        return null;
    }

    private final int f(Object key) {
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, this.buffer.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return -1;
        }
        while (!Intrinsics.areEqual(key, p(first))) {
            if (first == last) {
                return -1;
            }
            first += step;
        }
        return first;
    }

    private final boolean h(t<K, V> otherNode) {
        if (this == otherNode) {
            return true;
        }
        if (this.nodeMap != otherNode.nodeMap || this.dataMap != otherNode.dataMap) {
            return false;
        }
        int length = this.buffer.length;
        for (int i = 0; i < length; i++) {
            if (this.buffer[i] != otherNode.buffer[i]) {
                return false;
            }
        }
        return true;
    }

    private final boolean o(int positionMask) {
        return (this.nodeMap & positionMask) != 0;
    }

    private final K p(int keyIndex) {
        return (K) this.buffer[keyIndex];
    }

    private final t<K, V> q(int keyHash1, K key1, V value1, int keyHash2, K key2, V value2, int shift, xm0.e owner) {
        if (shift > 30) {
            return new t<>(0, 0, new Object[]{key1, value1, key2, value2}, owner);
        }
        int iE = x.e(keyHash1, shift);
        int iE2 = x.e(keyHash2, shift);
        if (iE != iE2) {
            return new t<>((1 << iE) | (1 << iE2), 0, iE < iE2 ? new Object[]{key1, value1, key2, value2} : new Object[]{key2, value2, key1, value1}, owner);
        }
        return new t<>(0, 1 << iE, new Object[]{q(keyHash1, key1, value1, keyHash2, key2, value2, shift + 5, owner)}, owner);
    }

    private final t<K, V> r(K key, V value, f<K, V> mutator) {
        int iF = f(key);
        if (iF == -1) {
            mutator.l(mutator.size() + 1);
            return new t<>(0, 0, x.f(this.buffer, 0, key, value), mutator.getOwnership());
        }
        mutator.k(K(iF));
        if (this.ownedBy == mutator.getOwnership()) {
            this.buffer[iF + 1] = value;
            return this;
        }
        mutator.i(mutator.getModCount() + 1);
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[iF + 1] = value;
        return new t<>(0, 0, objArrCopyOf, mutator.getOwnership());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final t<K, V> s(t<K, V> otherNode, DeltaCounter intersectionCounter, xm0.e owner) {
        xm0.a.a(this.nodeMap == 0);
        xm0.a.a(this.dataMap == 0);
        xm0.a.a(otherNode.nodeMap == 0);
        xm0.a.a(otherNode.dataMap == 0);
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + otherNode.buffer.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        int length = this.buffer.length;
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, otherNode.buffer.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                if (d(otherNode.buffer[first])) {
                    intersectionCounter.c(intersectionCounter.getCount() + 1);
                } else {
                    Object[] objArr2 = otherNode.buffer;
                    objArrCopyOf[length] = objArr2[first];
                    objArrCopyOf[length + 1] = objArr2[first + 1];
                    length += 2;
                }
                if (first == last) {
                    break;
                }
                first += step;
            }
        }
        if (length == this.buffer.length) {
            return this;
        }
        if (length == otherNode.buffer.length) {
            return otherNode;
        }
        if (length == objArrCopyOf.length) {
            return new t<>(0, 0, objArrCopyOf, owner);
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(...)");
        return new t<>(0, 0, objArrCopyOf2, owner);
    }

    private final t<K, V> t(K key, V value, f<K, V> mutator) {
        int iF = f(key);
        return (iF == -1 || !Intrinsics.areEqual(value, K(iF))) ? this : v(iF, mutator);
    }

    private final t<K, V> u(K key, f<K, V> mutator) {
        int iF = f(key);
        return iF != -1 ? v(iF, mutator) : this;
    }

    private final t<K, V> v(int i, f<K, V> mutator) {
        mutator.l(mutator.size() - 1);
        mutator.k(K(i));
        if (this.buffer.length == 2) {
            return null;
        }
        if (this.ownedBy != mutator.getOwnership()) {
            return new t<>(0, 0, x.g(this.buffer, i), mutator.getOwnership());
        }
        this.buffer = x.g(this.buffer, i);
        return this;
    }

    private final t<K, V> w(int positionMask, K key, V value, xm0.e owner) {
        int iJ = j(positionMask);
        if (this.ownedBy != owner) {
            return new t<>(positionMask | this.dataMap, this.nodeMap, x.f(this.buffer, iJ, key, value), owner);
        }
        this.buffer = x.f(this.buffer, iJ, key, value);
        this.dataMap = positionMask | this.dataMap;
        return this;
    }

    private final t<K, V> x(int keyIndex, int positionMask, int newKeyHash, K newKey, V newValue, int shift, xm0.e owner) {
        if (this.ownedBy != owner) {
            return new t<>(this.dataMap ^ positionMask, this.nodeMap | positionMask, b(keyIndex, positionMask, newKeyHash, newKey, newValue, shift, owner), owner);
        }
        this.buffer = b(keyIndex, positionMask, newKeyHash, newKey, newValue, shift, owner);
        this.dataMap ^= positionMask;
        this.nodeMap |= positionMask;
        return this;
    }

    @Nullable
    public final t<K, V> B(int keyHash, K key, int shift, @NotNull f<K, V> mutator) {
        Intrinsics.checkNotNullParameter(mutator, "mutator");
        int iE = 1 << x.e(keyHash, shift);
        if (n(iE)) {
            int iJ = j(iE);
            if (Intrinsics.areEqual(key, p(iJ))) {
                return D(iJ, iE, mutator);
            }
        } else if (o(iE)) {
            int iJ2 = J(iE);
            t<K, V> tVarI = I(iJ2);
            return F(tVarI, shift == 30 ? tVarI.u(key, mutator) : tVarI.B(keyHash, key, shift + 5, mutator), iJ2, iE, mutator.getOwnership());
        }
        return this;
    }

    @Nullable
    public final t<K, V> C(int keyHash, K key, V value, int shift, @NotNull f<K, V> mutator) {
        f<K, V> fVar;
        t<K, V> tVarC;
        Intrinsics.checkNotNullParameter(mutator, "mutator");
        int iE = 1 << x.e(keyHash, shift);
        if (n(iE)) {
            int iJ = j(iE);
            return (Intrinsics.areEqual(key, p(iJ)) && Intrinsics.areEqual(value, K(iJ))) ? D(iJ, iE, mutator) : this;
        }
        if (!o(iE)) {
            return this;
        }
        int iJ2 = J(iE);
        t<K, V> tVarI = I(iJ2);
        if (shift == 30) {
            tVarC = tVarI.t(key, value, mutator);
            fVar = mutator;
        } else {
            fVar = mutator;
            tVarC = tVarI.C(keyHash, key, value, shift + 5, fVar);
        }
        return F(tVarI, tVarC, iJ2, iE, fVar.getOwnership());
    }

    @NotNull
    public final t<K, V> I(int nodeIndex) {
        Object obj = this.buffer[nodeIndex];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (t) obj;
    }

    public final int J(int positionMask) {
        return (this.buffer.length - 1) - Integer.bitCount(this.nodeMap & (positionMask - 1));
    }

    public final boolean g(int keyHash, K key, int shift) {
        int iE = 1 << x.e(keyHash, shift);
        if (n(iE)) {
            return Intrinsics.areEqual(key, p(j(iE)));
        }
        if (!o(iE)) {
            return false;
        }
        t<K, V> tVarI = I(J(iE));
        return shift == 30 ? tVarI.d(key) : tVarI.g(keyHash, key, shift + 5);
    }

    public final int i() {
        return Integer.bitCount(this.dataMap);
    }

    public final int j(int positionMask) {
        return Integer.bitCount(this.dataMap & (positionMask - 1)) * 2;
    }

    public final <K1, V1> boolean k(@NotNull t<K1, V1> that, @NotNull Function2<? super V, ? super V1, Boolean> equalityComparator) {
        int i;
        Intrinsics.checkNotNullParameter(that, "that");
        Intrinsics.checkNotNullParameter(equalityComparator, "equalityComparator");
        if (this == that) {
            return true;
        }
        int i2 = this.dataMap;
        if (i2 != that.dataMap || (i = this.nodeMap) != that.nodeMap) {
            return false;
        }
        if (i2 == 0 && i == 0) {
            Object[] objArr = this.buffer;
            if (objArr.length != that.buffer.length) {
                return false;
            }
            Collection collectionStep = RangesKt.step(RangesKt.until(0, objArr.length), 2);
            if ((collectionStep instanceof Collection) && collectionStep.isEmpty()) {
                return true;
            }
            IntIterator it = collectionStep.iterator();
            while (it.hasNext()) {
                int iNextInt = it.nextInt();
                K1 k1P = that.p(iNextInt);
                V1 v1K = that.K(iNextInt);
                int iF = f(k1P);
                if (!(iF != -1 ? ((Boolean) equalityComparator.invoke(K(iF), v1K)).booleanValue() : false)) {
                    return false;
                }
            }
            return true;
        }
        int iBitCount = Integer.bitCount(i2) * 2;
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, iBitCount), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (Intrinsics.areEqual(p(first), that.p(first)) && ((Boolean) equalityComparator.invoke(K(first), that.K(first))).booleanValue()) {
                if (first != last) {
                    first += step;
                }
            }
            return false;
        }
        int length = this.buffer.length;
        while (iBitCount < length) {
            if (!I(iBitCount).k(that.I(iBitCount), equalityComparator)) {
                return false;
            }
            iBitCount++;
        }
        return true;
    }

    @Nullable
    public final V l(int keyHash, K key, int shift) {
        int iE = 1 << x.e(keyHash, shift);
        if (n(iE)) {
            int iJ = j(iE);
            if (Intrinsics.areEqual(key, p(iJ))) {
                return K(iJ);
            }
            return null;
        }
        if (!o(iE)) {
            return null;
        }
        t<K, V> tVarI = I(J(iE));
        return shift == 30 ? tVarI.e(key) : tVarI.l(keyHash, key, shift + 5);
    }

    @NotNull
    /* JADX INFO: renamed from: m, reason: from getter */
    public final Object[] getBuffer() {
        return this.buffer;
    }

    public final boolean n(int positionMask) {
        return (this.dataMap & positionMask) != 0;
    }

    @NotNull
    public final t<K, V> y(int keyHash, K key, V value, int shift, @NotNull f<K, V> mutator) {
        Intrinsics.checkNotNullParameter(mutator, "mutator");
        int iE = 1 << x.e(keyHash, shift);
        if (n(iE)) {
            int iJ = j(iE);
            if (Intrinsics.areEqual(key, p(iJ))) {
                mutator.k(K(iJ));
                return K(iJ) == value ? this : H(iJ, value, mutator);
            }
            mutator.l(mutator.size() + 1);
            return x(iJ, iE, keyHash, key, value, shift, mutator.getOwnership());
        }
        if (!o(iE)) {
            mutator.l(mutator.size() + 1);
            return w(iE, key, value, mutator.getOwnership());
        }
        int iJ2 = J(iE);
        t<K, V> tVarI = I(iJ2);
        t<K, V> tVarR = shift == 30 ? tVarI.r(key, value, mutator) : tVarI.y(keyHash, key, value, shift + 5, mutator);
        return tVarI == tVarR ? this : G(iJ2, tVarR, mutator.getOwnership());
    }

    @NotNull
    public final t<K, V> z(@NotNull t<K, V> otherNode, int shift, @NotNull DeltaCounter intersectionCounter, @NotNull f<K, V> mutator) {
        Intrinsics.checkNotNullParameter(otherNode, "otherNode");
        Intrinsics.checkNotNullParameter(intersectionCounter, "intersectionCounter");
        f<K, V> fVar = mutator;
        Intrinsics.checkNotNullParameter(fVar, "mutator");
        if (this == otherNode) {
            intersectionCounter.b(c());
            return this;
        }
        int i = shift;
        if (i > 30) {
            return s(otherNode, intersectionCounter, fVar.getOwnership());
        }
        int i2 = this.nodeMap | otherNode.nodeMap;
        int i3 = this.dataMap;
        int i4 = otherNode.dataMap;
        int i5 = (i3 ^ i4) & (~i2);
        int i6 = i3 & i4;
        while (i6 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i6);
            if (Intrinsics.areEqual(p(j(iLowestOneBit)), otherNode.p(otherNode.j(iLowestOneBit)))) {
                i5 |= iLowestOneBit;
            } else {
                i2 |= iLowestOneBit;
            }
            i6 ^= iLowestOneBit;
        }
        if ((i2 & i5) != 0) {
            throw new IllegalStateException("Check failed.");
        }
        t<K, V> tVar = (Intrinsics.areEqual(this.ownedBy, fVar.getOwnership()) && this.dataMap == i5 && this.nodeMap == i2) ? this : new t<>(i5, i2, new Object[(Integer.bitCount(i5) * 2) + Integer.bitCount(i2)]);
        int i7 = 0;
        int i8 = i2;
        int i9 = 0;
        while (i8 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i8);
            Object[] objArr = tVar.buffer;
            objArr[(objArr.length - 1) - i9] = A(otherNode, iLowestOneBit2, i, intersectionCounter, fVar);
            i9++;
            i8 ^= iLowestOneBit2;
            i = shift;
            fVar = mutator;
        }
        while (i5 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i5);
            int i10 = i7 * 2;
            if (otherNode.n(iLowestOneBit3)) {
                int iJ = otherNode.j(iLowestOneBit3);
                tVar.buffer[i10] = otherNode.p(iJ);
                tVar.buffer[i10 + 1] = otherNode.K(iJ);
                if (n(iLowestOneBit3)) {
                    intersectionCounter.c(intersectionCounter.getCount() + 1);
                }
            } else {
                int iJ2 = j(iLowestOneBit3);
                tVar.buffer[i10] = p(iJ2);
                tVar.buffer[i10 + 1] = K(iJ2);
            }
            i7++;
            i5 ^= iLowestOneBit3;
        }
        if (h(tVar)) {
            return this;
        }
        return otherNode.h(tVar) ? otherNode : tVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t(int i, int i2, @NotNull Object[] objArr) {
        this(i, i2, objArr, null);
        Intrinsics.checkNotNullParameter(objArr, "buffer");
    }
}
