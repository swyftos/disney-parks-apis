package com.disney.commerce.hkdlcommercelib.features.voucher.camera;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.Preview;
import androidx.camera.core.UseCase;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.fragment.app.r0;
import androidx.lifecycle.f0;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceVoucherCameraBinding;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherViewModel;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.common.util.concurrent.p;
import h.h;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import ln0.i;
import ln0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u0005*\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\"\u0010%\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\u000b0\u000b0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/camera/VoucherCameraFragment;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceVoucherCameraBinding;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "initCamera", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "cameraProvider", "bindCameraPreview", "(Landroidx/camera/lifecycle/ProcessCameraProvider;)V", C4Constants.LogDomain.DEFAULT, "message", C4Constants.LogDomain.DEFAULT, "isValid", "showScanPrompt", "(Ljava/lang/String;Z)V", "Landroid/view/LayoutInflater;", "layoutInflater", "createViewBinding", "(Landroid/view/LayoutInflater;)Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceVoucherCameraBinding;", "getAnalyticsPageName", "()Ljava/lang/String;", "onViewCreated", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceVoucherCameraBinding;)V", "onResume", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherViewModel;", "viewModel", "Lcom/google/common/util/concurrent/p;", "cameraProviderFuture", "Lcom/google/common/util/concurrent/p;", "Lg/b;", "kotlin.jvm.PlatformType", "cameraPermissionLauncher", "Lg/b;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVoucherCameraFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherCameraFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/camera/VoucherCameraFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,256:1\n172#2,9:257\n257#3,2:266\n*S KotlinDebug\n*F\n+ 1 VoucherCameraFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/camera/VoucherCameraFragment\n*L\n36#1:257,9\n184#1:266,2\n*E\n"})
public final class VoucherCameraFragment extends HKDLBaseFragment<CommerceVoucherCameraBinding> {
    public static final int $stable = 8;
    private final g.b<String> cameraPermissionLauncher;
    private p<ProcessCameraProvider> cameraProviderFuture;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$onViewCreated$10, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$onViewCreated$10", f = "VoucherCameraFragment.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass10 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass10(Continuation<? super AnonymousClass10> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherCameraFragment.this.new AnonymousClass10(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                i<Unit> routeToSettingEvent = VoucherCameraFragment.this.getViewModel().getRouteToSettingEvent();
                final VoucherCameraFragment voucherCameraFragment = VoucherCameraFragment.this;
                j jVar = new j() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment.onViewCreated.10.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.fromParts("package", voucherCameraFragment.requireContext().getPackageName(), null));
                        voucherCameraFragment.startActivity(intent);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (routeToSettingEvent.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$onViewCreated$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$onViewCreated$2", f = "VoucherCameraFragment.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherCameraFragment.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                i<Unit> requestCameraPermissionEvent = VoucherCameraFragment.this.getViewModel().getRequestCameraPermissionEvent();
                final VoucherCameraFragment voucherCameraFragment = VoucherCameraFragment.this;
                j jVar = new j() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment.onViewCreated.2.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        voucherCameraFragment.cameraPermissionLauncher.a("android.permission.CAMERA");
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (requestCameraPermissionEvent.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$onViewCreated$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$onViewCreated$3", f = "VoucherCameraFragment.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherCameraFragment.this.new AnonymousClass3(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                i<Unit> initCameraEvent = VoucherCameraFragment.this.getViewModel().getInitCameraEvent();
                final VoucherCameraFragment voucherCameraFragment = VoucherCameraFragment.this;
                j jVar = new j() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment.onViewCreated.3.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        voucherCameraFragment.initCamera();
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (initCameraEvent.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$onViewCreated$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$onViewCreated$4", f = "VoucherCameraFragment.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherCameraBinding $this_onViewCreated;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(CommerceVoucherCameraBinding commerceVoucherCameraBinding, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherCameraBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherCameraFragment.this.new AnonymousClass4(this.$this_onViewCreated, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> stateFlowIsShowScanArea = VoucherCameraFragment.this.getViewModel().isShowScanArea();
                final CommerceVoucherCameraBinding commerceVoucherCameraBinding = this.$this_onViewCreated;
                j jVar = new j() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment.onViewCreated.4.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Boolean) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Boolean bool, Continuation<? super Unit> continuation) {
                        ScanAreaView scanAreaView = commerceVoucherCameraBinding.scanArea;
                        Intrinsics.checkNotNullExpressionValue(scanAreaView, "scanArea");
                        scanAreaView.setVisibility(bool != null && bool.booleanValue() ? 0 : 8);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (stateFlowIsShowScanArea.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$onViewCreated$5, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$onViewCreated$5", f = "VoucherCameraFragment.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherCameraBinding $this_onViewCreated;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(CommerceVoucherCameraBinding commerceVoucherCameraBinding, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherCameraBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherCameraFragment.this.new AnonymousClass5(this.$this_onViewCreated, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<String> cameraExceedLimitText = VoucherCameraFragment.this.getViewModel().getCameraExceedLimitText();
                final CommerceVoucherCameraBinding commerceVoucherCameraBinding = this.$this_onViewCreated;
                j jVar = new j() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment.onViewCreated.5.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        TextView textView = commerceVoucherCameraBinding.exceedLimit;
                        Intrinsics.checkNotNullExpressionValue(textView, "exceedLimit");
                        textView.setVisibility(str != null ? 0 : 8);
                        if (str == null) {
                            return Unit.INSTANCE;
                        }
                        commerceVoucherCameraBinding.exceedLimit.setText(str);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (cameraExceedLimitText.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$onViewCreated$6, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$onViewCreated$6", f = "VoucherCameraFragment.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass6 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherCameraBinding $this_onViewCreated;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(CommerceVoucherCameraBinding commerceVoucherCameraBinding, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherCameraBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherCameraFragment.this.new AnonymousClass6(this.$this_onViewCreated, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<String> cameraPermissionDeniedLabelText = VoucherCameraFragment.this.getViewModel().getCameraPermissionDeniedLabelText();
                final CommerceVoucherCameraBinding commerceVoucherCameraBinding = this.$this_onViewCreated;
                j jVar = new j() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment.onViewCreated.6.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        LinearLayout linearLayout = commerceVoucherCameraBinding.permissionDeniedContainer;
                        Intrinsics.checkNotNullExpressionValue(linearLayout, "permissionDeniedContainer");
                        linearLayout.setVisibility(str != null ? 0 : 8);
                        if (str == null) {
                            return Unit.INSTANCE;
                        }
                        commerceVoucherCameraBinding.permissionDeniedLabel.setText(str);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (cameraPermissionDeniedLabelText.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$onViewCreated$7, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$onViewCreated$7", f = "VoucherCameraFragment.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass7 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherCameraBinding $this_onViewCreated;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass7(CommerceVoucherCameraBinding commerceVoucherCameraBinding, Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherCameraBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherCameraFragment.this.new AnonymousClass7(this.$this_onViewCreated, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<String> cameraPermissionDeniedButtonText = VoucherCameraFragment.this.getViewModel().getCameraPermissionDeniedButtonText();
                final CommerceVoucherCameraBinding commerceVoucherCameraBinding = this.$this_onViewCreated;
                j jVar = new j() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment.onViewCreated.7.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        LinearLayout linearLayout = commerceVoucherCameraBinding.permissionDeniedContainer;
                        Intrinsics.checkNotNullExpressionValue(linearLayout, "permissionDeniedContainer");
                        linearLayout.setVisibility(str != null ? 0 : 8);
                        if (str == null) {
                            return Unit.INSTANCE;
                        }
                        commerceVoucherCameraBinding.permissionDeniedButton.setText(str);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (cameraPermissionDeniedButtonText.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$onViewCreated$8, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$onViewCreated$8", f = "VoucherCameraFragment.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass8 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherCameraBinding $this_onViewCreated;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass8(CommerceVoucherCameraBinding commerceVoucherCameraBinding, Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherCameraBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherCameraFragment.this.new AnonymousClass8(this.$this_onViewCreated, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Pair<Boolean, String>> scanPrompt = VoucherCameraFragment.this.getViewModel().getScanPrompt();
                final CommerceVoucherCameraBinding commerceVoucherCameraBinding = this.$this_onViewCreated;
                final VoucherCameraFragment voucherCameraFragment = VoucherCameraFragment.this;
                j jVar = new j() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment.onViewCreated.8.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Pair<Boolean, String>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Pair<Boolean, String> pair, Continuation<? super Unit> continuation) {
                        if (pair == null) {
                            return Unit.INSTANCE;
                        }
                        boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
                        String str = (String) pair.component2();
                        TextView textView = commerceVoucherCameraBinding.scanPrompt;
                        Intrinsics.checkNotNullExpressionValue(textView, "scanPrompt");
                        ViewXKt.setContentDesc(textView, AutomationID.GENERAL_CON_INPUT_CON_SCAN_CON_CAMERA_STATUS_CONDITION_LBL_DESCR, MapsKt.mapOf(TuplesKt.to("{condition}", zBooleanValue ? "voucherAdded" : "invalidVoucher")));
                        voucherCameraFragment.showScanPrompt(str, zBooleanValue);
                        voucherCameraFragment.getViewModel().onPromptShown();
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (scanPrompt.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$onViewCreated$9, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$onViewCreated$9", f = "VoucherCameraFragment.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass9 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommerceVoucherCameraBinding $this_onViewCreated;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass9(CommerceVoucherCameraBinding commerceVoucherCameraBinding, Continuation<? super AnonymousClass9> continuation) {
            super(2, continuation);
            this.$this_onViewCreated = commerceVoucherCameraBinding;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoucherCameraFragment.this.new AnonymousClass9(this.$this_onViewCreated, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<String> scanHintsText = VoucherCameraFragment.this.getViewModel().getScanHintsText();
                final CommerceVoucherCameraBinding commerceVoucherCameraBinding = this.$this_onViewCreated;
                j jVar = new j() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment.onViewCreated.9.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        commerceVoucherCameraBinding.scanHints.setText(str);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (scanHintsText.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public VoucherCameraFragment() {
        final Function0 function0 = null;
        this.viewModel = r0.b(this, Reflection.getOrCreateKotlinClass(VoucherViewModel.class), new Function0<w1>() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m231invoke() {
                w1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<t5.a>() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final t5.a invoke() {
                t5.a aVar;
                Function0 function1 = function0;
                if (function1 != null && (aVar = (t5.a) function1.invoke()) != null) {
                    return aVar;
                }
                t5.a defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.camera.a
            public final Object invoke() {
                return VoucherCameraFragment.viewModel_delegate$lambda$0(this.a);
            }
        });
        g.b<String> bVarRegisterForActivityResult = registerForActivityResult(new h(), new g.a() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.camera.b
            public final void a(Object obj) {
                VoucherCameraFragment.cameraPermissionLauncher$lambda$0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(bVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.cameraPermissionLauncher = bVarRegisterForActivityResult;
    }

    private final void bindCameraPreview(ProcessCameraProvider cameraProvider) {
        cameraProvider.unbindAll();
        getBinding().preview.setImplementationMode(PreviewView.ImplementationMode.PERFORMANCE);
        UseCase useCaseBuild = new Preview.Builder().build();
        Intrinsics.checkNotNullExpressionValue(useCaseBuild, "build(...)");
        CameraSelector cameraSelectorBuild = new CameraSelector.Builder().requireLensFacing(1).build();
        Intrinsics.checkNotNullExpressionValue(cameraSelectorBuild, "build(...)");
        useCaseBuild.setSurfaceProvider(getBinding().preview.getSurfaceProvider());
        UseCase useCaseBuild2 = new ImageAnalysis.Builder().build();
        Intrinsics.checkNotNullExpressionValue(useCaseBuild2, "build(...)");
        useCaseBuild2.setAnalyzer(androidx.core.content.a.getMainExecutor(getBinding().getRoot().getContext()), new QRCodeImageAnalyzer(new QRCodeFoundListener() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.camera.VoucherCameraFragment.bindCameraPreview.1
            @Override // com.disney.commerce.hkdlcommercelib.features.voucher.camera.QRCodeFoundListener
            public void onQRCodeFound(String qrCode) {
                Intrinsics.checkNotNullParameter(qrCode, "qrCode");
                VoucherCameraFragment.this.getViewModel().onScanQrCode(qrCode);
            }

            @Override // com.disney.commerce.hkdlcommercelib.features.voucher.camera.QRCodeFoundListener
            public void qrCodeNotFound() {
            }
        }));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        cameraProvider.bindToLifecycle(this, cameraSelectorBuild, new UseCase[]{useCaseBuild2, useCaseBuild});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cameraPermissionLauncher$lambda$0(VoucherCameraFragment voucherCameraFragment, boolean z) {
        if (z) {
            voucherCameraFragment.initCamera();
        }
        voucherCameraFragment.getViewModel().onCameraPermissionChanged(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VoucherViewModel getViewModel() {
        return (VoucherViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initCamera() {
        getBinding().scanArea.postDelayed(new Runnable() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.camera.d
            @Override // java.lang.Runnable
            public final void run() {
                VoucherCameraFragment.initCamera$lambda$0(this.a);
            }
        }, 550L);
        p<ProcessCameraProvider> pVar = this.cameraProviderFuture;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraProviderFuture");
            pVar = null;
        }
        pVar.addListener(new Runnable() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.camera.e
            @Override // java.lang.Runnable
            public final void run() {
                VoucherCameraFragment.initCamera$lambda$1(this.a);
            }
        }, androidx.core.content.a.getMainExecutor(getBinding().getRoot().getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initCamera$lambda$0(VoucherCameraFragment voucherCameraFragment) {
        float rectangleBottom = voucherCameraFragment.getBinding().scanArea.getRectangleBottom();
        TextView textView = voucherCameraFragment.getBinding().scanHints;
        Context context = voucherCameraFragment.getBinding().getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setPadding(0, (int) (rectangleBottom + ViewXKt.dpToPx(16, context)), 0, 0);
        TextView textView2 = voucherCameraFragment.getBinding().scanHints;
        Intrinsics.checkNotNullExpressionValue(textView2, "scanHints");
        CharSequence text = voucherCameraFragment.getBinding().scanHints.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        textView2.setVisibility(text.length() > 0 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initCamera$lambda$1(VoucherCameraFragment voucherCameraFragment) {
        try {
            Future future = voucherCameraFragment.cameraProviderFuture;
            if (future == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cameraProviderFuture");
                future = null;
            }
            Object obj = future.get();
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            voucherCameraFragment.bindCameraPreview((ProcessCameraProvider) obj);
        } catch (InterruptedException e) {
            Toast.makeText(voucherCameraFragment.getBinding().getRoot().getContext(), "Error starting camera " + e.getMessage(), 0).show();
        } catch (ExecutionException e2) {
            Toast.makeText(voucherCameraFragment.getBinding().getRoot().getContext(), "Error starting camera " + e2.getMessage(), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(VoucherCameraFragment voucherCameraFragment, View view) {
        voucherCameraFragment.getViewModel().onClickPermissionButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showScanPrompt(String message, boolean isValid) {
        TextView textView = getBinding().scanPrompt;
        textView.setText(message);
        textView.setBackgroundTintList(ColorStateList.valueOf(androidx.core.content.a.getColor(textView.getContext(), isValid ? R.color.hyperion_lime_700 : R.color.hyperion_orange_700)));
        Intrinsics.checkNotNull(textView);
        ViewXKt.slideUpWithFadeOut(textView, (7 & 1) != 0 ? 100L : 0L, (7 & 2) != 0 ? 1500L : 0L, (7 & 4) != 0 ? 500L : 0L, (7 & 8) != 0 ? null : new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.camera.c
            public final Object invoke() {
                return VoucherCameraFragment.showScanPrompt$lambda$0$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showScanPrompt$lambda$0$0(VoucherCameraFragment voucherCameraFragment) {
        voucherCameraFragment.getViewModel().onPromptShown();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c viewModel_delegate$lambda$0(VoucherCameraFragment voucherCameraFragment) {
        Application application = voucherCameraFragment.requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return new VoucherViewModel.VoucherViewModelFactory(application);
    }

    public String getAnalyticsPageName() {
        return C4Constants.LogDomain.DEFAULT;
    }

    public void onResume() throws ExecutionException, InterruptedException {
        super.onResume();
        boolean z = androidx.core.content.a.checkSelfPermission(getBinding().getRoot().getContext(), "android.permission.CAMERA") == 0;
        getViewModel().onCameraPermissionChanged(z);
        if (z) {
            Future future = this.cameraProviderFuture;
            if (future == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cameraProviderFuture");
                future = null;
            }
            Object obj = future.get();
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            bindCameraPreview((ProcessCameraProvider) obj);
        }
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public CommerceVoucherCameraBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        CommerceVoucherCameraBinding commerceVoucherCameraBindingInflate = CommerceVoucherCameraBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceVoucherCameraBindingInflate, "inflate(...)");
        return commerceVoucherCameraBindingInflate;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(CommerceVoucherCameraBinding commerceVoucherCameraBinding) {
        Intrinsics.checkNotNullParameter(commerceVoucherCameraBinding, "<this>");
        PreviewView previewView = commerceVoucherCameraBinding.preview;
        Intrinsics.checkNotNullExpressionValue(previewView, "preview");
        ViewXKt.setContentDesc$default(previewView, AutomationID.GENERAL_CON_INPUT_CON_SCAN_CON_CAMERA, null, 2, null);
        ScanAreaView scanAreaView = commerceVoucherCameraBinding.scanArea;
        Intrinsics.checkNotNullExpressionValue(scanAreaView, "scanArea");
        ViewXKt.setContentDesc$default(scanAreaView, AutomationID.GENERAL_CON_INPUT_CON_SCAN_CON_CAMERA_QR, null, 2, null);
        TextView textView = commerceVoucherCameraBinding.scanHints;
        Intrinsics.checkNotNullExpressionValue(textView, "scanHints");
        AutomationID automationID = AutomationID.GENERAL_CON_INPUT_CON_SCAN_CON_CAMERA_CONDITION_LBL_DESCR;
        ViewXKt.setContentDesc(textView, automationID, MapsKt.mapOf(TuplesKt.to("{condition}", VoucherFragmentV2.BUNDLE_KEY_SCAN_CODE)));
        TextView textView2 = commerceVoucherCameraBinding.exceedLimit;
        Intrinsics.checkNotNullExpressionValue(textView2, "exceedLimit");
        ViewXKt.setContentDesc(textView2, automationID, MapsKt.mapOf(TuplesKt.to("{condition}", "exceedMax")));
        TextView textView3 = commerceVoucherCameraBinding.permissionDeniedLabel;
        Intrinsics.checkNotNullExpressionValue(textView3, "permissionDeniedLabel");
        ViewXKt.setContentDesc(textView3, automationID, MapsKt.mapOf(TuplesKt.to("{condition}", "enableCamera")));
        HyperionButton hyperionButton = commerceVoucherCameraBinding.permissionDeniedButton;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "permissionDeniedButton");
        ViewXKt.setContentDesc$default(hyperionButton, AutomationID.GENERAL_CON_INPUT_CON_SCAN_CON_CAMERA_BTN_SETTING, null, 2, null);
        p<ProcessCameraProvider> processCameraProvider = ProcessCameraProvider.getInstance(commerceVoucherCameraBinding.getRoot().getContext());
        Intrinsics.checkNotNullExpressionValue(processCameraProvider, "getInstance(...)");
        this.cameraProviderFuture = processCameraProvider;
        commerceVoucherCameraBinding.permissionDeniedButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.camera.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VoucherCameraFragment.onViewCreated$lambda$0(this.a, view);
            }
        });
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass2(null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass3(null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass4(commerceVoucherCameraBinding, null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass5(commerceVoucherCameraBinding, null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass6(commerceVoucherCameraBinding, null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass7(commerceVoucherCameraBinding, null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass8(commerceVoucherCameraBinding, null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass9(commerceVoucherCameraBinding, null), 3, (Object) null);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass10(null), 3, (Object) null);
    }
}
