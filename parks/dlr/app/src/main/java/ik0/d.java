package ik0;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016JK\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u001e\u0010\u0018\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0011\"\u00020\u0007H\u0007¢\u0006\u0004\b\u001a\u0010\u001bR>\u0010 \u001a,\u0012\u0004\u0012\u00020\u0004\u0012\"\u0012 \u0012\u001c\u0012\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\n0\u00170\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lik0/d;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", Utils.Str.EMPTY_STRING, "requestCode", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "results", Utils.Str.EMPTY_STRING, "R", "(ILjava/util/Map;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", Utils.Str.EMPTY_STRING, "permissions", Utils.Str.EMPTY_STRING, "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Lkotlin/Function1;", "callback", "Ljava/io/Closeable;", "S", "(ILkotlin/jvm/functions/Function1;[Ljava/lang/String;)Ljava/io/Closeable;", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "a", "Ljava/util/Map;", "pendingRequestCallbacks", "camera-kit-support-permissions_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@Instrumented
@SourceDebugExtension({"SMAP\nPermisssions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Permisssions.kt\ncom/snap/camerakit/support/permissions/PermissionRequestFragment\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 Permisssions.kt\ncom/snap/camerakit/support/permissions/PermisssionsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,150:1\n11455#2:151\n11575#2,4:152\n126#3:156\n1855#4,2:157\n*S KotlinDebug\n*F\n+ 1 Permisssions.kt\ncom/snap/camerakit/support/permissions/PermissionRequestFragment\n*L\n88#1:151\n88#1:152,4\n109#1:156\n117#1:157,2\n*E\n"})
public final class d extends Fragment implements TraceFieldInterface {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Map<Integer, List<Function1<Map<String, Boolean>, Unit>>> pendingRequestCallbacks = new LinkedHashMap();
    public Trace b;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {Utils.Str.EMPTY_STRING, "close", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nPermisssions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Permisssions.kt\ncom/snap/camerakit/support/permissions/PermisssionsKt$closeOnMainThread$1\n+ 2 Permisssions.kt\ncom/snap/camerakit/support/permissions/PermisssionsKt\n+ 3 Permisssions.kt\ncom/snap/camerakit/support/permissions/PermissionRequestFragment\n*L\n1#1,150:1\n135#2,13:151\n110#3,2:164\n*S KotlinDebug\n*F\n+ 1 Permisssions.kt\ncom/snap/camerakit/support/permissions/PermisssionsKt$closeOnMainThread$1\n*L\n127#1:151,13\n*E\n"})
    public static final class a implements Closeable {
        final /* synthetic */ Ref.ObjectRef a;
        final /* synthetic */ Function1 b;

        /* JADX INFO: renamed from: ik0.d$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {Utils.Str.EMPTY_STRING, "run", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @SourceDebugExtension({"SMAP\nPermisssions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Permisssions.kt\ncom/snap/camerakit/support/permissions/PermisssionsKt$runOnMainThread$runnable$1\n+ 2 Permisssions.kt\ncom/snap/camerakit/support/permissions/PermisssionsKt$closeOnMainThread$1\n+ 3 Permisssions.kt\ncom/snap/camerakit/support/permissions/PermissionRequestFragment\n*L\n1#1,150:1\n128#2:151\n129#2:154\n110#3,2:152\n*E\n"})
        public static final class RunnableC0027a implements Runnable {
            final /* synthetic */ Ref.ObjectRef a;
            final /* synthetic */ Ref.ObjectRef b;
            final /* synthetic */ Function1 c;

            public RunnableC0027a(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Function1 function1) {
                this.a = objectRef;
                this.b = objectRef2;
                this.c = function1;
            }

            /* JADX WARN: Type inference failed for: r2v2, types: [T, java.io.Closeable] */
            @Override // java.lang.Runnable
            public final void run() {
                Ref.ObjectRef objectRef = this.a;
                ((List) this.b.element).remove(this.c);
                objectRef.element = ik0.b.c();
            }
        }

        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {Utils.Str.EMPTY_STRING, "close", "()V", "ik0/e", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @SourceDebugExtension({"SMAP\nPermisssions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Permisssions.kt\ncom/snap/camerakit/support/permissions/PermisssionsKt$runOnMainThread$1\n*L\n1#1,150:1\n*E\n"})
        public static final class b implements Closeable {
            final /* synthetic */ Handler a;
            final /* synthetic */ Runnable b;
            final /* synthetic */ Ref.ObjectRef c;

            public b(Handler handler, Runnable runnable, Ref.ObjectRef objectRef) {
                this.a = handler;
                this.b = runnable;
                this.c = objectRef;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                this.a.removeCallbacks(this.b);
                ((Closeable) this.c.element).close();
            }
        }

        public a(Ref.ObjectRef objectRef, Function1 function1) {
            this.a = objectRef;
            this.b = function1;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [T, java.io.Closeable] */
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                ((List) this.a.element).remove(this.b);
                ik0.b.c();
                return;
            }
            Handler handler = new Handler(Looper.getMainLooper());
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = ik0.b.c();
            RunnableC0027a runnableC0027a = new RunnableC0027a(objectRef, this.a, this.b);
            handler.post(runnableC0027a);
            new b(handler, runnableC0027a, objectRef);
        }
    }

    private final void R(int requestCode, Map<String, Boolean> results) {
        List<Function1<Map<String, Boolean>, Unit>> listRemove = this.pendingRequestCallbacks.remove(Integer.valueOf(requestCode));
        if (listRemove != null) {
            Iterator<T> it = listRemove.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(results);
            }
            listRemove.clear();
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.util.List] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @NotNull
    public final Closeable S(int requestCode, @NotNull Function1<? super Map<String, Boolean>, Unit> callback, @NotNull String... permissions) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r1 = this.pendingRequestCallbacks.get(Integer.valueOf(requestCode));
        objectRef.element = r1;
        if (r1 != 0) {
            ((List) r1).add(callback);
        } else {
            objectRef.element = CollectionsKt.mutableListOf(callback);
            this.pendingRequestCallbacks.put(Integer.valueOf(requestCode), (List<Function1<Map<String, Boolean>, Unit>>) objectRef.element);
            requestPermissions(permissions, requestCode);
        }
        return new a(objectRef, callback);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("PermissionRequestFragment");
        try {
            TraceMachine.enterMethod(this.b, "PermissionRequestFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "PermissionRequestFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        setRetainInstance(true);
        TraceMachine.exitMethod();
    }

    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        ArrayList arrayList = new ArrayList(grantResults.length);
        int length = grantResults.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i2 + 1;
            arrayList.add(TuplesKt.to(permissions[i2], Boolean.valueOf(grantResults[i] == 0)));
            i++;
            i2 = i3;
        }
        R(requestCode, MapsKt.toMap(arrayList));
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }
}
