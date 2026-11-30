package com.disney.wdpro.photopasslib.ui.linker;

import android.content.SharedPreferences;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.photopass.services.dto.AssociationRequestDTO;
import com.disney.wdpro.photopass.services.model.Association;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.business.PhotoPassLinkManager;
import com.disney.wdpro.photopasslib.domain.PhotoPassQR;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R \u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR&\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\r0\u001d0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001cR\u001d\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R#\u0010'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\r0\u001d0\u00188F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0!8F¢\u0006\u0006\u001a\u0004\b(\u0010#¨\u0006*"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/business/PhotoPassLinkManager;", "linkManager", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lkotlin/coroutines/CoroutineContext;", "coroutineContextScope", "<init>", "(Lcom/disney/wdpro/photopasslib/business/PhotoPassLinkManager;Landroid/content/SharedPreferences;Lkotlin/coroutines/CoroutineContext;)V", "Lkotlinx/coroutines/f2;", "fetchQRCode", "()Lkotlinx/coroutines/f2;", "", "id", "associateId", "(Ljava/lang/String;)Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/photopasslib/business/PhotoPassLinkManager;", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "Lkotlin/coroutines/CoroutineContext;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopasslib/domain/PhotoPassQR;", "_qrCodeUIState", "Landroidx/lifecycle/r0;", "Lkotlin/Pair;", "Lcom/disney/wdpro/photopass/services/model/Association;", "_associationSuccessLiveData", "_associationErrorLiveData", "Landroidx/lifecycle/m0;", "getQrCodeUIState", "()Landroidx/lifecycle/m0;", "qrCodeUIState", "getAssociationSuccessLiveData", "()Landroidx/lifecycle/r0;", "associationSuccessLiveData", "getAssociationErrorLiveData", "associationErrorLiveData", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassLinkViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<String> _associationErrorLiveData;

    @NotNull
    private final r0<Pair<Association, String>> _associationSuccessLiveData;

    @NotNull
    private final r0<m<PhotoPassQR>> _qrCodeUIState;

    @NotNull
    private final CoroutineContext coroutineContextScope;

    @NotNull
    private final PhotoPassLinkManager linkManager;

    @NotNull
    private SharedPreferences sharedPreferences;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkViewModel$associateId$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkViewModel$associateId$1", f = "PhotoPassLinkViewModel.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkViewModel$associateId$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkViewModel$associateId$1$1", f = "PhotoPassLinkViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00311 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $id;
            int label;
            final /* synthetic */ PhotoPassLinkViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00311(String str, PhotoPassLinkViewModel photoPassLinkViewModel, Continuation<? super C00311> continuation) {
                super(2, continuation);
                this.$id = str;
                this.this$0 = photoPassLinkViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00311(this.$id, this.this$0, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException, NotImplementedError {
                String message;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                m.c cVarAssociatePhotoPassId = this.this$0.linkManager.associatePhotoPassId(new AssociationRequestDTO(CollectionsKt.listOf(PhotoPassExtensionsUtils.removeSpaceAndPrependPaddingIfNeeded(this.$id))));
                if (cVarAssociatePhotoPassId instanceof m.c) {
                    this.this$0._associationSuccessLiveData.postValue(new Pair(cVarAssociatePhotoPassId.a(), this.$id));
                } else {
                    if (!(cVarAssociatePhotoPassId instanceof m.a)) {
                        if (cVarAssociatePhotoPassId instanceof m.b) {
                            throw new NotImplementedError((String) null, 1, (DefaultConstructorMarker) null);
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    m.a aVar = (m.a) cVarAssociatePhotoPassId;
                    Throwable thA = aVar.a();
                    if (thA != null) {
                        thA.getMessage();
                    }
                    r0 r0Var = this.this$0._associationErrorLiveData;
                    Throwable thA2 = aVar.a();
                    if (thA2 == null || (message = thA2.getMessage()) == null) {
                        message = "PhotoPass AssociationId Response";
                    }
                    r0Var.postValue(message);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhotoPassLinkViewModel.this.new AnonymousClass1(this.$id, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContext = PhotoPassLinkViewModel.this.coroutineContextScope;
                C00311 c00311 = new C00311(this.$id, PhotoPassLinkViewModel.this, null);
                this.label = 1;
                if (i.g(coroutineContext, c00311, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkViewModel$fetchQRCode$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkViewModel$fetchQRCode$1", f = "PhotoPassLinkViewModel.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00861 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkViewModel$fetchQRCode$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkViewModel$fetchQRCode$1$1", f = "PhotoPassLinkViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00321 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ PhotoPassLinkViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00321(PhotoPassLinkViewModel photoPassLinkViewModel, Continuation<? super C00321> continuation) {
                super(2, continuation);
                this.this$0 = photoPassLinkViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00321(this.this$0, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException, NotImplementedError {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0._qrCodeUIState.postValue(new m.b((Object) null, 1, (DefaultConstructorMarker) null));
                String string = this.this$0.getSharedPreferences().getString(PhotoPassExtensionsUtils.USER_PHOTO_PASS_ID, "");
                String str = string != null ? string : "";
                if (str.length() > 0) {
                    this.this$0._qrCodeUIState.postValue(new m.c(new PhotoPassQR(str, this.this$0.linkManager.generateQRBitmap(str))));
                } else {
                    m.c cVarFetchPhotoPassQRCode = this.this$0.linkManager.fetchPhotoPassQRCode();
                    if (cVarFetchPhotoPassQRCode instanceof m.c) {
                        m.c cVar = cVarFetchPhotoPassQRCode;
                        this.this$0.getSharedPreferences().edit().putString(PhotoPassExtensionsUtils.USER_PHOTO_PASS_ID, ((PhotoPassQR) cVar.a()).getPhotoPassId()).apply();
                        this.this$0._qrCodeUIState.postValue(new m.c(cVar.a()));
                    } else {
                        if (!(cVarFetchPhotoPassQRCode instanceof m.a)) {
                            if (cVarFetchPhotoPassQRCode instanceof m.b) {
                                throw new NotImplementedError((String) null, 1, (DefaultConstructorMarker) null);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        Throwable thA = ((m.a) cVarFetchPhotoPassQRCode).a();
                        if (thA != null) {
                            thA.getMessage();
                        }
                        this.this$0._qrCodeUIState.postValue(new m.a((Object) null, (Throwable) null, 3, (DefaultConstructorMarker) null));
                    }
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        C00861(Continuation<? super C00861> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhotoPassLinkViewModel.this.new C00861(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContext = PhotoPassLinkViewModel.this.coroutineContextScope;
                C00321 c00321 = new C00321(PhotoPassLinkViewModel.this, null);
                this.label = 1;
                if (i.g(coroutineContext, c00321, this) == coroutine_suspended) {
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

    @Inject
    public PhotoPassLinkViewModel(@NotNull PhotoPassLinkManager photoPassLinkManager, @NotNull SharedPreferences sharedPreferences, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(photoPassLinkManager, "linkManager");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContextScope");
        this.linkManager = photoPassLinkManager;
        this.sharedPreferences = sharedPreferences;
        this.coroutineContextScope = coroutineContext;
        this._qrCodeUIState = new r0<>();
        this._associationSuccessLiveData = new r0<>();
        this._associationErrorLiveData = new r0<>();
    }

    @NotNull
    public final f2 associateId(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(id, null), 3, (Object) null);
    }

    @NotNull
    public final f2 fetchQRCode() {
        return i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00861(null), 3, (Object) null);
    }

    @NotNull
    public final m0<String> getAssociationErrorLiveData() {
        return this._associationErrorLiveData;
    }

    @NotNull
    public final r0<Pair<Association, String>> getAssociationSuccessLiveData() {
        return this._associationSuccessLiveData;
    }

    @NotNull
    public final m0<m<PhotoPassQR>> getQrCodeUIState() {
        return this._qrCodeUIState;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        return this.sharedPreferences;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }
}
