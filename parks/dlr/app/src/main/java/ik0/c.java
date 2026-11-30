package ik0;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002i\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\b\u0012+\u0012)\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\t¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u0001j\u0002`\u000fB\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011JF\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u001e\u0010\r\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\tH\u0097\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lik0/c;", "Lkotlin/Function3;", "Landroid/content/Context;", "Lkotlin/ParameterName;", "name", "context", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "permissions", "Lkotlin/Function1;", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "callback", "Ljava/io/Closeable;", "Lcom/snap/camerakit/support/permissions/PermissionsRequester;", "<init>", "()V", "a", "(Landroid/content/Context;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)Ljava/io/Closeable;", "camera-kit-support-permissions_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@SourceDebugExtension({"SMAP\nPermisssions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Permisssions.kt\ncom/snap/camerakit/support/permissions/HeadlessFragmentPermissionRequester\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 Permisssions.kt\ncom/snap/camerakit/support/permissions/PermisssionsKt\n*L\n1#1,150:1\n766#2:151\n857#2,2:152\n1549#2:156\n1620#2,3:157\n37#3,2:154\n37#3,2:160\n135#4,13:162\n*S KotlinDebug\n*F\n+ 1 Permisssions.kt\ncom/snap/camerakit/support/permissions/HeadlessFragmentPermissionRequester\n*L\n40#1:151\n40#1:152,2\n44#1:156\n44#1:157,3\n42#1:154,2\n50#1:160,2\n52#1:162,13\n*E\n"})
public final class c implements Function3<Context, Set<? extends String>, Function1<? super Map<String, ? extends Boolean>, ? extends Unit>, Closeable> {

    @NotNull
    public static final c a = new c();

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {Utils.Str.EMPTY_STRING, "run", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nPermisssions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Permisssions.kt\ncom/snap/camerakit/support/permissions/PermisssionsKt$runOnMainThread$runnable$1\n+ 2 Permisssions.kt\ncom/snap/camerakit/support/permissions/HeadlessFragmentPermissionRequester\n*L\n1#1,150:1\n53#2,15:151\n*E\n"})
    public static final class a implements Runnable {
        final /* synthetic */ Ref.ObjectRef a;
        final /* synthetic */ Context b;
        final /* synthetic */ int c;
        final /* synthetic */ Function1 d;
        final /* synthetic */ String[] e;

        public a(Ref.ObjectRef objectRef, Context context, int i, Function1 function1, String[] strArr) {
            this.a = objectRef;
            this.b = context;
            this.c = i;
            this.d = function1;
            this.e = strArr;
        }

        /* JADX WARN: Type inference failed for: r5v6, types: [T, java.io.Closeable] */
        @Override // java.lang.Runnable
        public final void run() {
            d dVar;
            Ref.ObjectRef objectRef = this.a;
            androidx.appcompat.app.d dVar2 = this.b;
            if (!(dVar2 instanceof androidx.appcompat.app.d)) {
                throw new IllegalArgumentException("Only AppCompatActivity based Context is supported but got: " + this.b);
            }
            FragmentManager supportFragmentManager = dVar2.getSupportFragmentManager();
            Fragment fragmentO0 = supportFragmentManager.o0("HeadlessFragmentPermissionRequester");
            if (fragmentO0 != null) {
                Intrinsics.checkNotNull(fragmentO0, "null cannot be cast to non-null type com.snap.camerakit.support.permissions.PermissionRequestFragment");
                dVar = (d) fragmentO0;
            } else {
                c cVar = c.a;
                dVar = new d();
                supportFragmentManager.r().f(dVar, "HeadlessFragmentPermissionRequester").m();
            }
            int i = this.c;
            Function1<? super Map<String, Boolean>, Unit> function1 = this.d;
            String[] strArr = this.e;
            objectRef.element = dVar.S(i, function1, (String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }

    private c() {
    }

    /* JADX WARN: Type inference failed for: r8v10, types: [T, java.io.Closeable] */
    @Override // kotlin.jvm.functions.Function3
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Closeable invoke(@NotNull Context context, @NotNull Set<String> permissions, @NotNull Function1<? super Map<String, Boolean>, Unit> callback) {
        d dVar;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Set<String> set = permissions;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (androidx.core.content.a.checkSelfPermission(context, (String) obj) != 0) {
                arrayList.add(obj);
            }
        }
        if (((String[]) arrayList.toArray(new String[0])).length == 0) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                arrayList2.add(TuplesKt.to((String) it.next(), Boolean.TRUE));
            }
            callback.invoke(MapsKt.toMap(arrayList2));
            return b.c();
        }
        String[] strArr = (String[]) permissions.toArray(new String[0]);
        int iHashCode = Arrays.hashCode(strArr) & 65535;
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            Handler handler = new Handler(Looper.getMainLooper());
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = b.c();
            a aVar = new a(objectRef, context, iHashCode, callback, strArr);
            handler.post(aVar);
            return new e(handler, aVar, objectRef);
        }
        if (!(context instanceof androidx.appcompat.app.d)) {
            throw new IllegalArgumentException("Only AppCompatActivity based Context is supported but got: " + context);
        }
        FragmentManager supportFragmentManager = ((androidx.appcompat.app.d) context).getSupportFragmentManager();
        Fragment fragmentO0 = supportFragmentManager.o0("HeadlessFragmentPermissionRequester");
        if (fragmentO0 != null) {
            Intrinsics.checkNotNull(fragmentO0, "null cannot be cast to non-null type com.snap.camerakit.support.permissions.PermissionRequestFragment");
            dVar = (d) fragmentO0;
        } else {
            dVar = new d();
            supportFragmentManager.r().f(dVar, "HeadlessFragmentPermissionRequester").m();
        }
        return dVar.S(iHashCode, callback, (String[]) Arrays.copyOf(strArr, strArr.length));
    }
}
