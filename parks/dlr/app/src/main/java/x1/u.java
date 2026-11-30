package x1;

import androidx.collection.g1;
import androidx.collection.t0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u001c\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0018\u00010\u0002\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00032\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R*\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR2\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00120\u001c\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, d2 = {"Lx1/u;", "Lx1/t;", "", "", "", "", "restored", "Lkotlin/Function1;", "", "canBeSaved", "<init>", "(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "value", "a", "(Ljava/lang/Object;)Z", "key", "f", "(Ljava/lang/String;)Ljava/lang/Object;", "Lkotlin/Function0;", "valueProvider", "Lx1/t$a;", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lx1/t$a;", "d", "()Ljava/util/Map;", "Lkotlin/jvm/functions/Function1;", "Landroidx/collection/t0;", "Landroidx/collection/t0;", "", "c", "valueProviders", "runtime-saveable"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSaveableStateRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateRegistry.kt\nandroidx/compose/runtime/saveable/SaveableStateRegistryImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,186:1\n1#2:187\n1#2:189\n683#3:188\n357#4,4:190\n329#4,6:194\n339#4,3:201\n342#4,9:205\n361#4:214\n357#4,4:215\n329#4,6:219\n339#4,3:226\n342#4,9:230\n361#4:239\n1399#5:200\n1270#5:204\n1399#5:225\n1270#5:229\n*S KotlinDebug\n*F\n+ 1 SaveableStateRegistry.kt\nandroidx/compose/runtime/saveable/SaveableStateRegistryImpl\n*L\n136#1:189\n136#1:188\n158#1:190,4\n158#1:194,6\n158#1:201,3\n158#1:205,9\n158#1:214\n160#1:215,4\n160#1:219,6\n160#1:226,3\n160#1:230,9\n160#1:239\n158#1:200\n158#1:204\n160#1:225\n160#1:229\n*E\n"})
final class u implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<Object, Boolean> canBeSaved;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final t0<String, List<Object>> restored;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private t0<String, List<Function0<Object>>> valueProviders;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"x1/u$a", "Lx1/t$a;", "", "unregister", "()V", "runtime-saveable"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements t.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t0<String, List<Function0<Object>>> f22711a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f22712b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Object> f22713c;

        a(t0<String, List<Function0<Object>>> t0Var, String str, Function0<? extends Object> function0) {
            this.f22711a = t0Var;
            this.f22712b = str;
            this.f22713c = function0;
        }

        @Override // x1.t.a
        public void unregister() {
            List<Function0<Object>> listU = this.f22711a.u(this.f22712b);
            if (listU != null) {
                listU.remove(this.f22713c);
            }
            List<Function0<Object>> list = listU;
            if (list == null || list.isEmpty()) {
                return;
            }
            this.f22711a.x(this.f22712b, listU);
        }
    }

    public u(@Nullable Map<String, ? extends List<? extends Object>> map, @NotNull Function1<Object, Boolean> function1) {
        this.canBeSaved = function1;
        this.restored = (map == null || map.isEmpty()) ? null : w.h(map);
    }

    @Override // x1.t
    public boolean a(@NotNull Object value) {
        return ((Boolean) this.canBeSaved.invoke(value)).booleanValue();
    }

    @Override // x1.t
    @NotNull
    public t.a b(@NotNull String key, @NotNull Function0<? extends Object> valueProvider) {
        if (w.f(key)) {
            throw new IllegalArgumentException("Registered key is empty or blank");
        }
        t0<String, List<Function0<Object>>> t0VarC = this.valueProviders;
        if (t0VarC == null) {
            t0VarC = g1.c();
            this.valueProviders = t0VarC;
        }
        List<Function0<Object>> listE = t0VarC.e(key);
        if (listE == null) {
            listE = new ArrayList<>();
            t0VarC.x(key, listE);
        }
        listE.add(valueProvider);
        return new a(t0VarC, key, valueProvider);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0096  */
    @Override // x1.t
    @NotNull
    public Map<String, List<Object>> d() {
        char c6;
        long j6;
        long j7;
        long j8;
        long[] jArr;
        int i6;
        long[] jArr2;
        int i7;
        t0<String, List<Object>> t0Var = this.restored;
        if (t0Var == null && this.valueProviders == null) {
            return MapsKt.emptyMap();
        }
        int i8 = 0;
        int i9 = t0Var != null ? t0Var.get_size() : 0;
        t0<String, List<Function0<Object>>> t0Var2 = this.valueProviders;
        HashMap map = new HashMap(i9 + (t0Var2 != null ? t0Var2.get_size() : 0));
        t0<String, List<Object>> t0Var3 = this.restored;
        char c7 = 7;
        long j9 = -9187201950435737472L;
        int i10 = 8;
        if (t0Var3 != null) {
            Object[] objArr = t0Var3.keys;
            Object[] objArr2 = t0Var3.values;
            long[] jArr3 = t0Var3.metadata;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i11 = 0;
                j7 = 128;
                while (true) {
                    long j10 = jArr3[i11];
                    j8 = 255;
                    if ((((~j10) << c7) & j10 & j9) != j9) {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        int i13 = 0;
                        while (i13 < i12) {
                            if ((j10 & 255) < 128) {
                                int i14 = (i11 << 3) + i13;
                                map.put((String) objArr[i14], (List) objArr2[i14]);
                            }
                            j10 >>= 8;
                            i13++;
                            c7 = c7;
                            j9 = j9;
                        }
                        c6 = c7;
                        j6 = j9;
                        if (i12 != 8) {
                            break;
                        }
                    } else {
                        c6 = c7;
                        j6 = j9;
                    }
                    if (i11 == length) {
                        break;
                    }
                    i11++;
                    c7 = c6;
                    j9 = j6;
                }
            } else {
                c6 = 7;
                j6 = -9187201950435737472L;
                j7 = 128;
                j8 = 255;
            }
        } else {
            c6 = 7;
            j6 = -9187201950435737472L;
            j7 = 128;
            j8 = 255;
        }
        t0<String, List<Function0<Object>>> t0Var4 = this.valueProviders;
        if (t0Var4 != null) {
            Object[] objArr3 = t0Var4.keys;
            Object[] objArr4 = t0Var4.values;
            long[] jArr4 = t0Var4.metadata;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                int i15 = 0;
                while (true) {
                    long j11 = jArr4[i15];
                    if ((((~j11) << c6) & j11 & j6) != j6) {
                        int i16 = 8 - ((~(i15 - length2)) >>> 31);
                        int i17 = i8;
                        while (i17 < i16) {
                            if ((j11 & j8) < j7) {
                                int i18 = (i15 << 3) + i17;
                                Object obj = objArr3[i18];
                                List list = (List) objArr4[i18];
                                String str = (String) obj;
                                i7 = i10;
                                if (list.size() == 1) {
                                    Object objInvoke = ((Function0) list.get(i8)).invoke();
                                    if (objInvoke != null) {
                                        if (!a(objInvoke)) {
                                            throw new IllegalStateException(h.d(objInvoke).toString());
                                        }
                                        map.put(str, CollectionsKt.arrayListOf(new Object[]{objInvoke}));
                                    }
                                    jArr2 = jArr4;
                                } else {
                                    int size = list.size();
                                    ArrayList arrayList = new ArrayList(size);
                                    while (i8 < size) {
                                        long[] jArr5 = jArr4;
                                        Object objInvoke2 = ((Function0) list.get(i8)).invoke();
                                        if (objInvoke2 != null && !a(objInvoke2)) {
                                            throw new IllegalStateException(h.d(objInvoke2).toString());
                                        }
                                        arrayList.add(objInvoke2);
                                        i8++;
                                        jArr4 = jArr5;
                                    }
                                    jArr2 = jArr4;
                                    map.put(str, arrayList);
                                }
                            } else {
                                jArr2 = jArr4;
                                i7 = i10;
                            }
                            j11 >>= i7;
                            i17++;
                            i10 = i7;
                            jArr4 = jArr2;
                            i8 = 0;
                        }
                        jArr = jArr4;
                        i6 = i10;
                        if (i16 != i6) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                        i6 = i10;
                    }
                    if (i15 == length2) {
                        break;
                    }
                    i15++;
                    i10 = i6;
                    jArr4 = jArr;
                    i8 = 0;
                }
            }
        }
        return map;
    }

    @Override // x1.t
    @Nullable
    public Object f(@NotNull String key) {
        t0<String, List<Object>> t0Var;
        t0<String, List<Object>> t0Var2 = this.restored;
        List<Object> listU = t0Var2 != null ? t0Var2.u(key) : null;
        List<Object> list = listU;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (listU.size() > 1 && (t0Var = this.restored) != null) {
            t0Var.r(key, listU.subList(1, listU.size()));
        }
        return listU.get(0);
    }
}
