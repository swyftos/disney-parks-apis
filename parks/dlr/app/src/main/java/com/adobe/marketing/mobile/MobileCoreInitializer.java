package com.adobe.marketing.mobile;

import android.app.Application;
import android.os.UserManager;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import androidx.lifecycle.x0;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import ld.k0;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 32\u00020\u0001:\u00014B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015J5\u0010\u001c\u001a\u00020\u00102\u0018\u0010\u0019\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\b\u0001\u0012\u00020\u0018\u0018\u00010\u0017\u0018\u00010\u00162\f\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010&R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010(R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010(R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00065"}, d2 = {"Lcom/adobe/marketing/mobile/MobileCoreInitializer;", "", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/l0;", "mainDispatcher", "Landroidx/lifecycle/e0;", "lifecycleOwner", "Lcom/adobe/marketing/mobile/ExtensionDiscovery;", "extensionDiscovery", "Lkotlin/Function1;", "Landroid/app/Application;", "", "isUserUnlocked", "<init>", "(Lkotlinx/coroutines/p0;Lkotlinx/coroutines/l0;Landroidx/lifecycle/e0;Lcom/adobe/marketing/mobile/ExtensionDiscovery;Lkotlin/jvm/functions/Function1;)V", "", "e", "()V", "application", "g", "(Landroid/app/Application;)V", "", "Ljava/lang/Class;", "Lcom/adobe/marketing/mobile/Extension;", "extensions", "Lcom/adobe/marketing/mobile/AdobeCallback;", "completionCallback", "f", "(Ljava/util/List;Lcom/adobe/marketing/mobile/AdobeCallback;)V", "a", "Lkotlinx/coroutines/p0;", "b", "Lkotlinx/coroutines/l0;", "c", "Landroidx/lifecycle/e0;", "d", "Lcom/adobe/marketing/mobile/ExtensionDiscovery;", "Lkotlin/jvm/functions/Function1;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "setApplicationCalled", "initializeCalled", "Lgn0/a;", "h", "Lgn0/a;", "mutex", "Landroidx/lifecycle/DefaultLifecycleObserver;", "i", "Landroidx/lifecycle/DefaultLifecycleObserver;", "lifecycleObserver", "j", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileCoreInitializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileCoreInitializer.kt\ncom/adobe/marketing/mobile/MobileCoreInitializer\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,246:1\n49#2,4:247\n*S KotlinDebug\n*F\n+ 1 MobileCoreInitializer.kt\ncom/adobe/marketing/mobile/MobileCoreInitializer\n*L\n53#1:247,4\n*E\n"})
public final class MobileCoreInitializer {

    @NotNull
    private static final m0 k;

    @NotNull
    private static final Function1<Application, Boolean> l;

    @JvmField
    @NotNull
    public static MobileCoreInitializer m;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final p0 scope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final l0 mainDispatcher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final e0 lifecycleOwner;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final ExtensionDiscovery extensionDiscovery;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final Function1<Application, Boolean> isUserUnlocked;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final AtomicBoolean setApplicationCalled;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final AtomicBoolean initializeCalled;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final gn0.a mutex;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private DefaultLifecycleObserver lifecycleObserver;

    static {
        MobileCoreInitializer$special$$inlined$CoroutineExceptionHandler$1 mobileCoreInitializer$special$$inlined$CoroutineExceptionHandler$1 = new MobileCoreInitializer$special$$inlined$CoroutineExceptionHandler$1(m0.e0);
        k = mobileCoreInitializer$special$$inlined$CoroutineExceptionHandler$1;
        MobileCoreInitializer$Companion$isUserUnlocked$1 mobileCoreInitializer$Companion$isUserUnlocked$1 = new Function1<Application, Boolean>() { // from class: com.adobe.marketing.mobile.MobileCoreInitializer$Companion$isUserUnlocked$1
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(@NotNull Application application) {
                Intrinsics.checkNotNullParameter(application, "application");
                Object systemService = application.getSystemService("user");
                UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
                return Boolean.valueOf(userManager != null ? userManager.isUserUnlocked() : true);
            }
        };
        l = mobileCoreInitializer$Companion$isUserUnlocked$1;
        m = new MobileCoreInitializer(q0.a(g1.b().plus(b3.b((f2) null, 1, (Object) null)).plus(mobileCoreInitializer$special$$inlined$CoroutineExceptionHandler$1)), g1.c().getImmediate(), x0.i.a(), new ExtensionDiscovery(), mobileCoreInitializer$Companion$isUserUnlocked$1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MobileCoreInitializer(@NotNull p0 p0Var, @NotNull l0 l0Var, @NotNull e0 e0Var, @NotNull ExtensionDiscovery extensionDiscovery, @NotNull Function1<? super Application, Boolean> function1) {
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        Intrinsics.checkNotNullParameter(l0Var, "mainDispatcher");
        Intrinsics.checkNotNullParameter(e0Var, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(extensionDiscovery, "extensionDiscovery");
        Intrinsics.checkNotNullParameter(function1, "isUserUnlocked");
        this.scope = p0Var;
        this.mainDispatcher = l0Var;
        this.lifecycleOwner = e0Var;
        this.extensionDiscovery = extensionDiscovery;
        this.isUserUnlocked = function1;
        this.setApplicationCalled = new AtomicBoolean(false);
        this.initializeCalled = new AtomicBoolean(false);
        this.mutex = gn0.g.b(false, 1, (Object) null);
    }

    private final void e() {
    }

    public final void f(@Nullable List<? extends Class<? extends Extension>> extensions, @Nullable AdobeCallback<?> completionCallback) {
        List listFilterNotNull;
        if (!this.setApplicationCalled.get()) {
            t.b("MobileCore", "MobileCoreInitializer", "Failed to registerExtensions - setApplication not called", new Object[0]);
            return;
        }
        Set setMutableSetOf = SetsKt.mutableSetOf(new Class[]{ConfigurationExtension.class});
        if (extensions != null && (listFilterNotNull = CollectionsKt.filterNotNull(extensions)) != null) {
            setMutableSetOf.addAll(listFilterNotNull);
        }
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new MobileCoreInitializer$registerExtensions$2(this, setMutableSetOf, completionCallback, null), 3, (Object) null);
    }

    public final void g(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (!((Boolean) this.isUserUnlocked.invoke(application)).booleanValue()) {
            t.b("MobileCore", "MobileCoreInitializer", "setApplication failed - device is in direct boot mode, SDK will not be initialized.", new Object[0]);
            return;
        }
        e();
        if (this.setApplicationCalled.getAndSet(true)) {
            t.a("MobileCore", "MobileCoreInitializer", "setApplication failed - ignoring as setApplication was already called.", new Object[0]);
            return;
        }
        k0.f().a().f(application);
        od.a.a.a(new LaunchInfoCollector());
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new MobileCoreInitializer$setApplication$1(this, null), 3, (Object) null);
    }
}
