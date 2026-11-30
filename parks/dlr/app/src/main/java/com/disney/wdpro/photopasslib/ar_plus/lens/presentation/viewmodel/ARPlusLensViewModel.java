package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.media.ar.plus.model.DisneyLens;
import com.disney.media.ar.plus.model.DisneyLensConfiguration;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.dto.CBAffiliation;
import com.disney.wdpro.photopass.services.dto.CBCameraScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBExploreContent;
import com.disney.wdpro.photopass.services.dto.CBExploreCta;
import com.disney.wdpro.photopass.services.dto.CBExploreScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBGating;
import com.disney.wdpro.photopass.services.dto.CBGatingErrorMessage;
import com.disney.wdpro.photopass.services.dto.CBGatings;
import com.disney.wdpro.photopass.services.dto.CBLens;
import com.disney.wdpro.photopass.services.dto.CBMedia;
import com.disney.wdpro.photopass.services.dto.CBRestrictionsDocument;
import com.disney.wdpro.photopass.services.dto.CBText;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.ar_plus.common.ARPlusLensesUtils;
import com.disney.wdpro.photopasslib.ar_plus.common.CBLensExtKt;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ARPlusLocationServicesManager;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.ARPlusUnlockLensManager;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.RestrictionType;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.ARPlusLensInfoManager;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidator;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserValidator;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusCameraScreenViewType;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensInfoDrawerState;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensInfoDrawerUI;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensNavigation;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLoaderState;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusUnlockedLens;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusUserRestriction;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.HideInfoDrawerView;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ShowBipaJurisdictionRestrictionView;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ShowConsentRequiredView;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ShowGateRestrictionView;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ShowGeoLocatedLensRestrictionView;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ShowLensDescriptionView;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ShowUnderAgeView;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import com.disney.wdpro.photopasslib.lal.lens.presentation.data.repository.FileManager;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.snap.camerakit.lenses.LensesComponent;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\bO\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u007f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J1\u0010)\u001a\b\u0012\u0004\u0012\u00020%0$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0$H\u0002¢\u0006\u0004\b)\u0010*J#\u0010+\u001a\b\u0012\u0004\u0012\u00020%0$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020!H\u0002¢\u0006\u0004\b-\u0010#J\u000f\u0010.\u001a\u00020!H\u0002¢\u0006\u0004\b.\u0010#J\u000f\u0010/\u001a\u00020!H\u0002¢\u0006\u0004\b/\u0010#J<\u00107\u001a\u00020!2\f\u00102\u001a\b\u0012\u0004\u0012\u000201002\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u00105\u001a\u0002032\b\b\u0002\u00106\u001a\u000203H\u0082@¢\u0006\u0004\b7\u00108J%\u0010<\u001a\u00020!2\f\u00102\u001a\b\u0012\u0004\u0012\u000209002\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J.\u0010B\u001a\u00020!2\u001c\u0010A\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0?\u0012\u0006\u0012\u0004\u0018\u00010@0>H\u0082@¢\u0006\u0004\bB\u0010CJ\u001f\u0010G\u001a\u00020!2\u0006\u0010D\u001a\u0002012\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u001f\u0010I\u001a\u00020!2\u0006\u0010D\u001a\u0002012\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bI\u0010HJ\u000f\u0010J\u001a\u000203H\u0002¢\u0006\u0004\bJ\u0010KJ\u001d\u0010M\u001a\u00020!2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020!H\u0002¢\u0006\u0004\bO\u0010#J\u0017\u0010R\u001a\u00020!2\u0006\u0010Q\u001a\u00020PH\u0002¢\u0006\u0004\bR\u0010SJ)\u0010V\u001a\u00020!2\u0006\u0010Q\u001a\u00020P2\u0006\u0010T\u001a\u00020:2\b\b\u0002\u0010U\u001a\u00020:H\u0002¢\u0006\u0004\bV\u0010WJ#\u0010X\u001a\b\u0012\u0004\u0012\u00020%0$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\bX\u0010,J)\u0010]\u001a\u00020!2\u0006\u0010Z\u001a\u00020Y2\u0010\b\u0002\u0010\\\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010[H\u0002¢\u0006\u0004\b]\u0010^J\u001d\u0010`\u001a\u00020!2\u0006\u0010_\u001a\u0002092\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b`\u0010aJ\r\u0010b\u001a\u00020!¢\u0006\u0004\bb\u0010#J\r\u0010c\u001a\u00020!¢\u0006\u0004\bc\u0010#J\u0015\u0010f\u001a\u00020!2\u0006\u0010e\u001a\u00020d¢\u0006\u0004\bf\u0010gJ\r\u0010h\u001a\u00020!¢\u0006\u0004\bh\u0010#J\r\u0010i\u001a\u00020!¢\u0006\u0004\bi\u0010#J\r\u0010j\u001a\u00020!¢\u0006\u0004\bj\u0010#J\u0017\u0010l\u001a\u00020!2\b\u0010k\u001a\u0004\u0018\u00010:¢\u0006\u0004\bl\u0010mJ\u001d\u0010p\u001a\u00020!2\u0006\u0010o\u001a\u00020n2\u0006\u0010;\u001a\u00020:¢\u0006\u0004\bp\u0010qJ\u000f\u0010r\u001a\u0004\u0018\u00010P¢\u0006\u0004\br\u0010sJ\u0015\u0010u\u001a\u00020!2\u0006\u0010t\u001a\u000203¢\u0006\u0004\bu\u0010vJ\r\u0010w\u001a\u00020!¢\u0006\u0004\bw\u0010#J\r\u0010x\u001a\u00020!¢\u0006\u0004\bx\u0010#J\u0015\u0010z\u001a\u00020!2\u0006\u0010y\u001a\u000203¢\u0006\u0004\bz\u0010vJ\r\u0010{\u001a\u00020!¢\u0006\u0004\b{\u0010#J;\u0010~\u001a\u00020!2\u0006\u0010|\u001a\u00020P2\u0006\u0010}\u001a\u00020:2\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u00105\u001a\u0002032\b\b\u0002\u00106\u001a\u000203¢\u0006\u0004\b~\u0010\u007fJ\u000f\u0010\u0080\u0001\u001a\u00020!¢\u0006\u0005\b\u0080\u0001\u0010#J\u000f\u0010\u0081\u0001\u001a\u00020!¢\u0006\u0005\b\u0081\u0001\u0010#J\u000f\u0010\u0082\u0001\u001a\u00020!¢\u0006\u0005\b\u0082\u0001\u0010#J\u0017\u0010\u0083\u0001\u001a\u00020!2\u0006\u0010D\u001a\u00020P¢\u0006\u0005\b\u0083\u0001\u0010SJ\u000f\u0010\u0084\u0001\u001a\u00020!¢\u0006\u0005\b\u0084\u0001\u0010#J\u000f\u0010\u0085\u0001\u001a\u00020!¢\u0006\u0005\b\u0085\u0001\u0010#J\u000f\u0010\u0086\u0001\u001a\u00020!¢\u0006\u0005\b\u0086\u0001\u0010#J\u000f\u0010\u0087\u0001\u001a\u000203¢\u0006\u0005\b\u0087\u0001\u0010KJ\"\u0010\u0088\u0001\u001a\u00020!2\u0006\u0010F\u001a\u00020E2\u0006\u0010Z\u001a\u00020YH\u0007¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001a\u0010\u008a\u0001\u001a\u00020!2\u0006\u0010Z\u001a\u00020YH\u0007¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J*\u0010\u008c\u0001\u001a\u00020!2\u0006\u0010D\u001a\u0002012\u0006\u0010F\u001a\u00020E2\u0006\u00105\u001a\u000203H\u0007¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J4\u0010\u008e\u0001\u001a\u00020!2\u0006\u0010D\u001a\u0002012\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u0002032\b\b\u0002\u00106\u001a\u000203H\u0007¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0018\u0010\u0090\u0001\u001a\u0002032\u0006\u0010Q\u001a\u00020P¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001e\u0010\u0093\u0001\u001a\u00020!2\r\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020P0$¢\u0006\u0005\b\u0093\u0001\u0010NJ\u001e\u0010\u0095\u0001\u001a\u00020!2\r\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020P0$¢\u0006\u0005\b\u0095\u0001\u0010NJ$\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020%0$2\r\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020%0$¢\u0006\u0005\b\u0097\u0001\u0010,J1\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020%0$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0$¢\u0006\u0005\b\u0098\u0001\u0010*R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u0099\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u009a\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u009b\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u009c\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u009d\u0001R\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010\u009e\u0001R\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010\u009f\u0001R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010 \u0001R\u0015\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010¡\u0001R\u0015\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010¢\u0001R\u0015\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0018\u0010£\u0001R\u0015\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010¤\u0001R\u0015\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001c\u0010¥\u0001R\u0015\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001e\u0010¦\u0001R+\u0010§\u0001\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R(\u0010\u00ad\u0001\u001a\u00020:8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0005\b±\u0001\u0010mR.\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020P0$8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0092\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0005\bµ\u0001\u0010NR.\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020P0$8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0094\u0001\u0010²\u0001\u001a\u0006\b¶\u0001\u0010´\u0001\"\u0005\b·\u0001\u0010NR'\u0010¸\u0001\u001a\u0002038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0005\bº\u0001\u0010K\"\u0005\b»\u0001\u0010vR%\u00105\u001a\u0002038\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b5\u0010¹\u0001\u001a\u0005\b¼\u0001\u0010K\"\u0005\b½\u0001\u0010vR!\u0010Ã\u0001\u001a\u00030¾\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001R&\u0010U\u001a\u00020:8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bU\u0010®\u0001\u001a\u0006\bÄ\u0001\u0010°\u0001\"\u0005\bÅ\u0001\u0010mR(\u0010Æ\u0001\u001a\u00020:8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÆ\u0001\u0010®\u0001\u001a\u0006\bÇ\u0001\u0010°\u0001\"\u0005\bÈ\u0001\u0010mR\u001f\u0010Ë\u0001\u001a\n\u0012\u0005\u0012\u00030Ê\u00010É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u001f\u0010Î\u0001\u001a\n\u0012\u0005\u0012\u00030Í\u00010É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010Ì\u0001R\u001f\u0010Ð\u0001\u001a\n\u0012\u0005\u0012\u00030Ï\u00010É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010Ì\u0001R\u001e\u0010Ñ\u0001\u001a\t\u0012\u0004\u0012\u00020d0É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010Ì\u0001R&\u0010Ô\u0001\u001a\b\u0012\u0004\u0012\u00020%0$8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÒ\u0001\u0010À\u0001\u001a\u0006\bÓ\u0001\u0010´\u0001R!\u0010Ù\u0001\u001a\u00030Õ\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÖ\u0001\u0010À\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001R\u001c\u0010Ý\u0001\u001a\n\u0012\u0005\u0012\u00030Ê\u00010Ú\u00018F¢\u0006\b\u001a\u0006\bÛ\u0001\u0010Ü\u0001R\u001c\u0010ß\u0001\u001a\n\u0012\u0005\u0012\u00030Í\u00010Ú\u00018F¢\u0006\b\u001a\u0006\bÞ\u0001\u0010Ü\u0001R\u001c\u0010á\u0001\u001a\n\u0012\u0005\u0012\u00030Ï\u00010Ú\u00018F¢\u0006\b\u001a\u0006\bà\u0001\u0010Ü\u0001R\u001b\u0010ã\u0001\u001a\t\u0012\u0004\u0012\u00020d0Ú\u00018F¢\u0006\b\u001a\u0006\bâ\u0001\u0010Ü\u0001¨\u0006ä\u0001"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/viewmodel/ARPlusLensViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/FileManager;", "fileManager", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/ARPlusLensInfoManager;", "infoLensManager", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ARPlusLocationServicesManager;", "arPlusLocationServicesManager", "Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "photoPassSecretConfig", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBCameraScreenDocument;", "cbCameraScreen", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "photoPassServicesConfig", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LensValidator;", "lensValidator", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;", "userInteractor", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserValidator;", "userValidator", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/ARPlusUnlockLensManager;", "unlockLensManager", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Lcom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/FileManager;Lkotlin/coroutines/CoroutineContext;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/ARPlusLensInfoManager;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ARPlusLocationServicesManager;Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;Landroid/content/SharedPreferences;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LensValidator;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserValidator;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/ARPlusUnlockLensManager;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;)V", "", "hideLoaderView", "()V", "", "Lcom/disney/wdpro/photopass/services/dto/CBLens;", "lenses", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUnlockedLens;", "unlockedLenses", "filterUnlockedLenses", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "filterOutHiddenLenses", "(Ljava/util/List;)Ljava/util/List;", "applyLensNavigation", "restartLensNavigation", "handleTooltipBubble", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;", "result", "", "fromInfo", "fromDeeplink", "fromTip", "manageLensFlowResponse", "(Lcom/disney/wdpro/photopasscommons/ext/m;ZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/File;", "", "fileName", "manageResponse", "(Lcom/disney/wdpro/photopasscommons/ext/m;Ljava/lang/String;)V", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "function", "executeValidationAndHandleErrors", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lens", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/RestrictionType;", "restrictionType", "lensValidationFailureWithInfoDrawer", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/RestrictionType;)V", "lensValidationFailureWithGateModal", "isUnlockedLens", "()Z", "finalLensesUI", "notifyUpdateItemsCarousel", "(Ljava/util/List;)V", "findAndSelectLensNavigation", "Lyk/a;", "disneyLens", "unlockModalValidation", "(Lyk/a;)V", "errorMessage", "genericLensIconUri", "gateModalValidation", "(Lyk/a;Ljava/lang/String;Ljava/lang/String;)V", "limitLenses", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;", "userRestriction", "Lkotlin/Function0;", "onCompletionListener", "buildCarouselData", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;Lkotlin/jvm/functions/Function0;)V", "file", "navigateToPreview", "(Ljava/io/File;Ljava/lang/String;)V", "navigateToBack", "navigateToTutorial", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusCameraScreenViewType;", "state", "setScreenState", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusCameraScreenViewType;)V", "navigateToExploreLensesFooter", "navigateToExploreLensesCarousel", "navigateToConsent", "deepLink", "navigateToDeepLink", "(Ljava/lang/String;)V", "Landroid/graphics/Bitmap;", "image", "getFileFromImage", "(Landroid/graphics/Bitmap;Ljava/lang/String;)V", "findDisneyCarouselLensInLists", "()Lyk/a;", "showWithBackground", "showLoaderView", "(Z)V", "initializeValidator", "validateUserRestrictions", "value", "updateBipaConsentAndInitializeCamera", "startLocationTracking", "disneyCarouselLens", "iconUri", "validateLens", "(Lyk/a;Ljava/lang/String;ZZZ)V", "closeInfoDrawer", "showLensInfoView", "clickTip", "unlockLens", "resetUnlockedLens", "validateUnlockedLens", "handleFirstTimeUiElements", "shouldShowTutorial", "onUserValidationFailed", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/RestrictionType;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;)V", "onUserValidationPassed", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;)V", "onLensValidationFailed", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/RestrictionType;Z)V", "onLensValidationsPassed", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;ZZZ)V", "isLensUnlockable", "(Lyk/a;)Z", "unfilteredDisneyLenses", "updateUnfilteredDisneyLenses", "filteredDisneyLenses", "updateFilteredDisneyLenses", "disneyLenses", "matchDisneyWithSnapLenses", "orderByUnlockedLenses", "Lcom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/FileManager;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/ARPlusLensInfoManager;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ARPlusLocationServicesManager;", "Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Landroid/content/SharedPreferences;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LensValidator;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserValidator;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/ARPlusUnlockLensManager;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "selectedLens", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;", "getSelectedLens", "()Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;", "setSelectedLens", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;)V", ARPlusLensActivity.LENS_ID, "Ljava/lang/String;", "getLensId", "()Ljava/lang/String;", "setLensId", "Ljava/util/List;", "getUnfilteredDisneyLenses", "()Ljava/util/List;", "setUnfilteredDisneyLenses", "getFilteredDisneyLenses", "setFilteredDisneyLenses", "carouselAlreadyUpdated", "Z", "getCarouselAlreadyUpdated", "setCarouselAlreadyUpdated", "getFromDeeplink", "setFromDeeplink", "Lcom/disney/media/ar/plus/model/DisneyLensConfiguration;", "lensConfiguration$delegate", "Lkotlin/Lazy;", "getLensConfiguration", "()Lcom/disney/media/ar/plus/model/DisneyLensConfiguration;", "lensConfiguration", "getGenericLensIconUri", "setGenericLensIconUri", "lensNotFoundErrorMessage", "getLensNotFoundErrorMessage", "setLensNotFoundErrorMessage", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "_lensNavigation", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLoaderState;", "_showProgressState", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerState;", "_updateLensInfoDrawerView", "_screenState", "lensAnalytics$delegate", "getLensAnalytics", "lensAnalytics", "Lcom/disney/wdpro/photopass/services/dto/CBExploreContent;", "exploreContent$delegate", "getExploreContent", "()Lcom/disney/wdpro/photopass/services/dto/CBExploreContent;", "exploreContent", "Landroidx/lifecycle/m0;", "getLensNavigation", "()Landroidx/lifecycle/m0;", "lensNavigation", "getShowProgressState", "showProgressState", "getUpdateLensInfoDrawerView", "updateLensInfoDrawerView", "getScreenState", "screenState", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nARPlusLensViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusLensViewModel.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/viewmodel/ARPlusLensViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,695:1\n295#2,2:696\n295#2,2:698\n1869#2,2:701\n774#2:703\n865#2:704\n295#2,2:705\n866#2:707\n774#2:708\n865#2,2:709\n1761#2,3:711\n1056#2:714\n1869#2:715\n360#2,7:716\n1870#2:723\n1#3:700\n*S KotlinDebug\n*F\n+ 1 ARPlusLensViewModel.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/viewmodel/ARPlusLensViewModel\n*L\n184#1:696,2\n186#1:698,2\n302#1:701,2\n311#1:703\n311#1:704\n314#1:705,2\n311#1:707\n327#1:708\n327#1:709,2\n562#1:711,3\n617#1:714\n617#1:715\n618#1:716,7\n617#1:723\n*E\n"})
public final class ARPlusLensViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<ARPlusLensNavigation> _lensNavigation;

    @NotNull
    private final r0<ARPlusCameraScreenViewType> _screenState;

    @NotNull
    private final r0<ARPlusLoaderState> _showProgressState;

    @NotNull
    private final r0<ARPlusLensInfoDrawerState> _updateLensInfoDrawerView;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final ARPlusLocationServicesManager arPlusLocationServicesManager;
    private boolean carouselAlreadyUpdated;

    @NotNull
    private final CBPhotoPassDocumentRepository<CBCameraScreenDocument> cbCameraScreen;

    @NotNull
    private final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: exploreContent$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy exploreContent;

    @NotNull
    private final FileManager fileManager;

    @NotNull
    private List<yk.a> filteredDisneyLenses;
    private boolean fromDeeplink;

    @NotNull
    private String genericLensIconUri;

    @NotNull
    private final ARPlusLensInfoManager infoLensManager;

    /* JADX INFO: renamed from: lensAnalytics$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lensAnalytics;

    /* JADX INFO: renamed from: lensConfiguration$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lensConfiguration;

    @NotNull
    private String lensId;

    @NotNull
    private String lensNotFoundErrorMessage;

    @NotNull
    private final LensValidator lensValidator;

    @NotNull
    private final PhotoPassSecretConfig photoPassSecretConfig;

    @NotNull
    private final PhotoPassServicesConfig photoPassServicesConfig;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @Nullable
    private ARPlusLensInfoDrawerUI selectedLens;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private List<yk.a> unfilteredDisneyLenses;

    @NotNull
    private final ARPlusUnlockLensManager unlockLensManager;

    @NotNull
    private final UserInteractor userInteractor;

    @NotNull
    private final UserValidator userValidator;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RestrictionType.values().length];
            try {
                iArr[RestrictionType.USER_UNDER_AGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RestrictionType.NO_CONSENT_APPROVED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RestrictionType.BIPA_JURISDICTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RestrictionType.GENIE_PLUS_RESTRICTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RestrictionType.GEO_LOCATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RestrictionType.NO_AFFILIATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$buildCarouselData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$buildCarouselData$1", f = "ARPlusLensViewModel.kt", i = {1, 1}, l = {647, 691}, m = "invokeSuspend", n = {"guestLocations", "unlockedLenses"}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<List<CBLens>> $lenses;
        final /* synthetic */ Function0<Unit> $onCompletionListener;
        final /* synthetic */ ARPlusUserRestriction $userRestriction;
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$buildCarouselData$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$buildCarouselData$1$1", f = "ARPlusLensViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00071 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function0<Unit> $onCompletionListener;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00071(Function0<Unit> function0, Continuation<? super C00071> continuation) {
                super(2, continuation);
                this.$onCompletionListener = function0;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00071(this.$onCompletionListener, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Function0<Unit> function0 = this.$onCompletionListener;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Ref.ObjectRef<List<CBLens>> objectRef, ARPlusUserRestriction aRPlusUserRestriction, Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$lenses = objectRef;
            this.$userRestriction = aRPlusUserRestriction;
            this.$onCompletionListener = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ARPlusLensViewModel.this.new AnonymousClass1(this.$lenses, this.$userRestriction, this.$onCompletionListener, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0139, code lost:
        
            if (kotlinx.coroutines.i.g(r3, r5, r9) == r0) goto L28;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException, NotImplementedError {
            Set<String> set;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ARPlusLocationServicesManager aRPlusLocationServicesManager = ARPlusLensViewModel.this.arPlusLocationServicesManager;
                this.label = 1;
                obj = aRPlusLocationServicesManager.getEnteredRegions(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            m.c cVar = (m) obj;
            if (cVar instanceof m.c) {
                set = (Set) cVar.a();
            } else {
                if (!(cVar instanceof m.a)) {
                    if (cVar instanceof m.b) {
                        throw new NotImplementedError((String) null, 1, (DefaultConstructorMarker) null);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                set = null;
            }
            List<ARPlusUnlockedLens> unlockedLenses = ARPlusLensViewModel.this.unlockLensManager.getUnlockedLenses();
            Ref.ObjectRef<List<CBLens>> objectRef = this.$lenses;
            objectRef.element = ARPlusLensViewModel.this.matchDisneyWithSnapLenses((List) objectRef.element);
            this.$lenses.element = PhotoPassExtensionsUtils.isARPlusUnlockEnabled(ARPlusLensViewModel.this.photoPassSecretConfig, ARPlusLensViewModel.this.remoteConfiguration, ARPlusLensViewModel.this.appVersionUtils) ? ARPlusLensViewModel.this.filterUnlockedLenses((List) this.$lenses.element, unlockedLenses) : ARPlusLensViewModel.this.filterOutHiddenLenses((List) this.$lenses.element);
            Ref.ObjectRef<List<CBLens>> objectRef2 = this.$lenses;
            ARPlusLensesUtils aRPlusLensesUtils = ARPlusLensesUtils.INSTANCE;
            objectRef2.element = aRPlusLensesUtils.filterOutGateUnder18Lenses((List) objectRef2.element);
            if (Intrinsics.areEqual(this.$userRestriction.isUserUnderAge(), Boxing.boxBoolean(true))) {
                Ref.ObjectRef<List<CBLens>> objectRef3 = this.$lenses;
                objectRef3.element = aRPlusLensesUtils.filterOutBiometricLenses((List) objectRef3.element);
            }
            Ref.ObjectRef<List<CBLens>> objectRef4 = this.$lenses;
            objectRef4.element = aRPlusLensesUtils.filterLensesByGuestAffiliations((List) objectRef4.element, this.$userRestriction.getAffiliations());
            Ref.ObjectRef<List<CBLens>> objectRef5 = this.$lenses;
            objectRef5.element = aRPlusLensesUtils.orderByGeolocation((List) objectRef5.element, set);
            Ref.ObjectRef<List<CBLens>> objectRef6 = this.$lenses;
            objectRef6.element = ARPlusLensViewModel.this.orderByUnlockedLenses((List) objectRef6.element, unlockedLenses);
            Ref.ObjectRef<List<CBLens>> objectRef7 = this.$lenses;
            objectRef7.element = aRPlusLensesUtils.orderByIsForced((List) objectRef7.element);
            Ref.ObjectRef<List<CBLens>> objectRef8 = this.$lenses;
            objectRef8.element = ARPlusLensViewModel.this.limitLenses((List) objectRef8.element);
            ARPlusLensViewModel.this.notifyUpdateItemsCarousel((List) this.$lenses.element);
            ARPlusLensViewModel.this.hideLoaderView();
            p2 p2VarC = g1.c();
            C00071 c00071 = new C00071(this.$onCompletionListener, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(set);
            this.L$1 = SpillingKt.nullOutSpilledVariable(unlockedLenses);
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$executeValidationAndHandleErrors$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel", f = "ARPlusLensViewModel.kt", i = {0}, l = {400}, m = "executeValidationAndHandleErrors", n = {"function"}, s = {"L$0"}, v = 1)
    static final class C00561 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00561(Continuation<? super C00561> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ARPlusLensViewModel.this.executeValidationAndHandleErrors(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$getFileFromImage$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$getFileFromImage$1", f = "ARPlusLensViewModel.kt", i = {0, 0}, l = {176}, m = "invokeSuspend", n = {"$this$launch", "result"}, s = {"L$0", "L$1"}, v = 1)
    static final class C00571 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $fileName;
        final /* synthetic */ Bitmap $image;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$getFileFromImage$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$getFileFromImage$1$1", f = "ARPlusLensViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00081 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $fileName;
            final /* synthetic */ m<File> $result;
            int label;
            final /* synthetic */ ARPlusLensViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C00081(ARPlusLensViewModel aRPlusLensViewModel, m<? extends File> mVar, String str, Continuation<? super C00081> continuation) {
                super(2, continuation);
                this.this$0 = aRPlusLensViewModel;
                this.$result = mVar;
                this.$fileName = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00081(this.this$0, this.$result, this.$fileName, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException, NotImplementedError {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.manageResponse(this.$result, this.$fileName);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00571(Bitmap bitmap, String str, Continuation<? super C00571> continuation) {
            super(2, continuation);
            this.$image = bitmap;
            this.$fileName = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00571 c00571 = ARPlusLensViewModel.this.new C00571(this.$image, this.$fileName, continuation);
            c00571.L$0 = obj;
            return c00571;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                m<File> fileFromImage = ARPlusLensViewModel.this.fileManager.getFileFromImage(this.$image);
                CoroutineContext coroutineContext = p0Var.getCoroutineContext();
                C00081 c00081 = new C00081(ARPlusLensViewModel.this, fileFromImage, this.$fileName, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = SpillingKt.nullOutSpilledVariable(fileFromImage);
                this.label = 1;
                if (i.g(coroutineContext, c00081, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$initializeValidator$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$initializeValidator$1", f = "ARPlusLensViewModel.kt", i = {}, l = {200, 201}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00581 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00581(Continuation<? super C00581> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ARPlusLensViewModel.this.new C00581(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
        
            if (r5.initializeValidations(r4) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LensValidator lensValidator = ARPlusLensViewModel.this.lensValidator;
                this.label = 1;
                if (lensValidator.initializeValidations(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            UserValidator userValidator = ARPlusLensViewModel.this.userValidator;
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$manageLensFlowResponse$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$manageLensFlowResponse$2", f = "ARPlusLensViewModel.kt", i = {}, l = {372}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $fromDeeplink;
        final /* synthetic */ boolean $fromInfo;
        final /* synthetic */ boolean $fromTip;
        final /* synthetic */ m<ARPlusLensInfoDrawerUI> $result;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$manageLensFlowResponse$2$1, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<ARPlusLensInfoDrawerUI, RestrictionType, Boolean, Unit> {
            AnonymousClass1(Object obj) {
                super(3, obj, ARPlusLensViewModel.class, "onLensValidationFailed", "onLensValidationFailed(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/RestrictionType;Z)V", 0);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws NoWhenBranchMatchedException {
                invoke((ARPlusLensInfoDrawerUI) obj, (RestrictionType) obj2, ((Boolean) obj3).booleanValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void invoke(ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, RestrictionType restrictionType, boolean z) throws NoWhenBranchMatchedException {
                Intrinsics.checkNotNullParameter(aRPlusLensInfoDrawerUI, "p0");
                Intrinsics.checkNotNullParameter(restrictionType, "p1");
                ((ARPlusLensViewModel) ((CallableReference) this).receiver).onLensValidationFailed(aRPlusLensInfoDrawerUI, restrictionType, z);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(m<ARPlusLensInfoDrawerUI> mVar, boolean z, boolean z2, boolean z3, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$result = mVar;
            this.$fromInfo = z;
            this.$fromDeeplink = z2;
            this.$fromTip = z3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(ARPlusLensViewModel aRPlusLensViewModel, boolean z, ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, boolean z2, boolean z3) {
            aRPlusLensViewModel.onLensValidationsPassed(aRPlusLensInfoDrawerUI, z2, z3, z);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ARPlusLensViewModel.this.new AnonymousClass2(this.$result, this.$fromInfo, this.$fromDeeplink, this.$fromTip, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LensValidator lensValidator = ARPlusLensViewModel.this.lensValidator;
                ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI = (ARPlusLensInfoDrawerUI) this.$result.a();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ARPlusLensViewModel.this);
                final ARPlusLensViewModel aRPlusLensViewModel = ARPlusLensViewModel.this;
                final boolean z = this.$fromTip;
                Function3<? super ARPlusLensInfoDrawerUI, ? super Boolean, ? super Boolean, Unit> function3 = new Function3() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.f
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return ARPlusLensViewModel.AnonymousClass2.invokeSuspend$lambda$0(aRPlusLensViewModel, z, (ARPlusLensInfoDrawerUI) obj2, ((Boolean) obj3).booleanValue(), ((Boolean) obj4).booleanValue());
                    }
                };
                boolean z2 = this.$fromInfo;
                boolean z3 = this.$fromDeeplink;
                this.label = 1;
                if (lensValidator.executeValidations(aRPlusLensInfoDrawerUI, anonymousClass1, function3, z2, z3, this) == coroutine_suspended) {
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

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$validateLens$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$validateLens$2", f = "ARPlusLensViewModel.kt", i = {0, 0}, l = {257}, m = "invokeSuspend", n = {"$this$launch", "result"}, s = {"L$0", "L$1"}, v = 1)
    static final class C00592 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $fromDeeplink;
        final /* synthetic */ boolean $fromInfo;
        final /* synthetic */ boolean $fromTip;
        final /* synthetic */ String $iconUri;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$validateLens$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$validateLens$2$1", f = "ARPlusLensViewModel.kt", i = {}, l = {258}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $fromDeeplink;
            final /* synthetic */ boolean $fromInfo;
            final /* synthetic */ boolean $fromTip;
            final /* synthetic */ m<ARPlusLensInfoDrawerUI> $result;
            int label;
            final /* synthetic */ ARPlusLensViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ARPlusLensViewModel aRPlusLensViewModel, m<ARPlusLensInfoDrawerUI> mVar, boolean z, boolean z2, boolean z3, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = aRPlusLensViewModel;
                this.$result = mVar;
                this.$fromInfo = z;
                this.$fromDeeplink = z2;
                this.$fromTip = z3;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$result, this.$fromInfo, this.$fromDeeplink, this.$fromTip, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ARPlusLensViewModel aRPlusLensViewModel = this.this$0;
                    m<ARPlusLensInfoDrawerUI> mVar = this.$result;
                    boolean z = this.$fromInfo;
                    boolean z2 = this.$fromDeeplink;
                    boolean z3 = this.$fromTip;
                    this.label = 1;
                    if (aRPlusLensViewModel.manageLensFlowResponse(mVar, z, z2, z3, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00592(String str, boolean z, boolean z2, boolean z3, Continuation<? super C00592> continuation) {
            super(2, continuation);
            this.$iconUri = str;
            this.$fromInfo = z;
            this.$fromDeeplink = z2;
            this.$fromTip = z3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00592 c00592 = ARPlusLensViewModel.this.new C00592(this.$iconUri, this.$fromInfo, this.$fromDeeplink, this.$fromTip, continuation);
            c00592.L$0 = obj;
            return c00592;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ARPlusLensViewModel.this.showLoaderView(false);
                    m<ARPlusLensInfoDrawerUI> lensDrawerDataUi = ARPlusLensViewModel.this.infoLensManager.getLensDrawerDataUi(ARPlusLensViewModel.this.getLensId(), this.$iconUri);
                    CoroutineContext coroutineContext = p0Var.getCoroutineContext();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(ARPlusLensViewModel.this, lensDrawerDataUi, this.$fromInfo, this.$fromDeeplink, this.$fromTip, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(lensDrawerDataUi);
                    this.label = 1;
                    if (i.g(coroutineContext, anonymousClass1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                ARPlusLensViewModel.this.hideLoaderView();
            } catch (CancellationException e) {
                e.printStackTrace();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$validateUserRestrictions$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$validateUserRestrictions$1", f = "ARPlusLensViewModel.kt", i = {0}, l = {207}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class C00601 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$validateUserRestrictions$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$validateUserRestrictions$1$1", f = "ARPlusLensViewModel.kt", i = {}, l = {208}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00101 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ARPlusLensViewModel this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$validateUserRestrictions$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
            @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$validateUserRestrictions$1$1$1", f = "ARPlusLensViewModel.kt", i = {}, l = {209, 209}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00111 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
                Object L$0;
                int label;
                final /* synthetic */ ARPlusLensViewModel this$0;

                /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$validateUserRestrictions$1$1$1$1, reason: invalid class name and collision with other inner class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                static final /* synthetic */ class C00121 extends FunctionReferenceImpl implements Function2<RestrictionType, ARPlusUserRestriction, Unit> {
                    C00121(Object obj) {
                        super(2, obj, ARPlusLensViewModel.class, "onUserValidationFailed", "onUserValidationFailed(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/RestrictionType;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;)V", 0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((RestrictionType) obj, (ARPlusUserRestriction) obj2);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RestrictionType restrictionType, ARPlusUserRestriction aRPlusUserRestriction) {
                        Intrinsics.checkNotNullParameter(restrictionType, "p0");
                        Intrinsics.checkNotNullParameter(aRPlusUserRestriction, "p1");
                        ((ARPlusLensViewModel) ((CallableReference) this).receiver).onUserValidationFailed(restrictionType, aRPlusUserRestriction);
                    }
                }

                /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$validateUserRestrictions$1$1$1$2, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<ARPlusUserRestriction, Unit> {
                    AnonymousClass2(Object obj) {
                        super(1, obj, ARPlusLensViewModel.class, "onUserValidationPassed", "onUserValidationPassed(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;)V", 0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((ARPlusUserRestriction) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ARPlusUserRestriction aRPlusUserRestriction) {
                        Intrinsics.checkNotNullParameter(aRPlusUserRestriction, "p0");
                        ((ARPlusLensViewModel) ((CallableReference) this).receiver).onUserValidationPassed(aRPlusUserRestriction);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00111(ARPlusLensViewModel aRPlusLensViewModel, Continuation<? super C00111> continuation) {
                    super(1, continuation);
                    this.this$0 = aRPlusLensViewModel;
                }

                public final Continuation<Unit> create(Continuation<?> continuation) {
                    return new C00111(this.this$0, continuation);
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x0055, code lost:
                
                    if (r1.executeValidations((com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusUserRestriction) r7, r3, r4, r6) == r0) goto L15;
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    UserValidator userValidator;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i != 0) {
                        if (i == 1) {
                            userValidator = (UserValidator) this.L$0;
                            ResultKt.throwOnFailure(obj);
                        } else {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    userValidator = this.this$0.userValidator;
                    UserInteractor userInteractor = this.this$0.userInteractor;
                    this.L$0 = userValidator;
                    this.label = 1;
                    obj = userInteractor.getUserRestrictions(this);
                    if (obj != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                    C00121 c00121 = new C00121(this.this$0);
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0);
                    this.L$0 = null;
                    this.label = 2;
                }

                public final Object invoke(Continuation<? super Unit> continuation) {
                    return create(continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00101(ARPlusLensViewModel aRPlusLensViewModel, Continuation<? super C00101> continuation) {
                super(2, continuation);
                this.this$0 = aRPlusLensViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00101(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ARPlusLensViewModel aRPlusLensViewModel = this.this$0;
                    C00111 c00111 = new C00111(aRPlusLensViewModel, null);
                    this.label = 1;
                    if (aRPlusLensViewModel.executeValidationAndHandleErrors(c00111, this) == coroutine_suspended) {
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

        C00601(Continuation<? super C00601> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00601 c00601 = ARPlusLensViewModel.this.new C00601(continuation);
            c00601.L$0 = obj;
            return c00601;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContext = p0Var.getCoroutineContext();
                C00101 c00101 = new C00101(ARPlusLensViewModel.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                if (i.g(coroutineContext, c00101, this) == coroutine_suspended) {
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
    public ARPlusLensViewModel(@NotNull FileManager fileManager, @NotNull CoroutineContext coroutineContext, @NotNull ARPlusLensInfoManager aRPlusLensInfoManager, @NotNull ARPlusLocationServicesManager aRPlusLocationServicesManager, @NotNull PhotoPassSecretConfig photoPassSecretConfig, @NotNull CBPhotoPassDocumentRepository<CBCameraScreenDocument> cBPhotoPassDocumentRepository, @NotNull SharedPreferences sharedPreferences, @NotNull PhotoPassServicesConfig photoPassServicesConfig, @NotNull LensValidator lensValidator, @NotNull UserInteractor userInteractor, @NotNull UserValidator userValidator, @NotNull ARPlusUnlockLensManager aRPlusUnlockLensManager, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar) {
        CBGatings gating;
        CBGatingErrorMessage errorMessage;
        CBText missingLens;
        String text;
        CBGatings gating2;
        CBMedia genericLensIcon;
        String src;
        Intrinsics.checkNotNullParameter(fileManager, "fileManager");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(aRPlusLensInfoManager, "infoLensManager");
        Intrinsics.checkNotNullParameter(aRPlusLocationServicesManager, "arPlusLocationServicesManager");
        Intrinsics.checkNotNullParameter(photoPassSecretConfig, "photoPassSecretConfig");
        Intrinsics.checkNotNullParameter(cBPhotoPassDocumentRepository, "cbCameraScreen");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(photoPassServicesConfig, "photoPassServicesConfig");
        Intrinsics.checkNotNullParameter(lensValidator, "lensValidator");
        Intrinsics.checkNotNullParameter(userInteractor, "userInteractor");
        Intrinsics.checkNotNullParameter(userValidator, "userValidator");
        Intrinsics.checkNotNullParameter(aRPlusUnlockLensManager, "unlockLensManager");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.fileManager = fileManager;
        this.coroutineContext = coroutineContext;
        this.infoLensManager = aRPlusLensInfoManager;
        this.arPlusLocationServicesManager = aRPlusLocationServicesManager;
        this.photoPassSecretConfig = photoPassSecretConfig;
        this.cbCameraScreen = cBPhotoPassDocumentRepository;
        this.sharedPreferences = sharedPreferences;
        this.photoPassServicesConfig = photoPassServicesConfig;
        this.lensValidator = lensValidator;
        this.userInteractor = userInteractor;
        this.userValidator = userValidator;
        this.unlockLensManager = aRPlusUnlockLensManager;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        String str = "";
        this.lensId = "";
        this.unfilteredDisneyLenses = CollectionsKt.emptyList();
        this.filteredDisneyLenses = CollectionsKt.emptyList();
        this.lensConfiguration = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.c
            public final Object invoke() {
                return ARPlusLensViewModel.lensConfiguration_delegate$lambda$0(this.a);
            }
        });
        CBCameraScreenDocument document = cBPhotoPassDocumentRepository.getDocument();
        this.genericLensIconUri = (document == null || (gating2 = document.getGating()) == null || (genericLensIcon = gating2.getGenericLensIcon()) == null || (src = genericLensIcon.getSrc()) == null) ? "" : src;
        CBCameraScreenDocument document2 = cBPhotoPassDocumentRepository.getDocument();
        if (document2 != null && (gating = document2.getGating()) != null && (errorMessage = gating.getErrorMessage()) != null && (missingLens = errorMessage.getMissingLens()) != null && (text = missingLens.getText()) != null) {
            str = text;
        }
        this.lensNotFoundErrorMessage = str;
        this._lensNavigation = new r0<>();
        this._showProgressState = new r0<>();
        this._updateLensInfoDrawerView = new r0<>();
        this._screenState = new r0<>();
        this.lensAnalytics = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.d
            public final Object invoke() {
                return ARPlusLensViewModel.lensAnalytics_delegate$lambda$0(this.a);
            }
        });
        this.exploreContent = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.e
            public final Object invoke() {
                return ARPlusLensViewModel.exploreContent_delegate$lambda$0(this.a);
            }
        });
    }

    private final void applyLensNavigation() {
        r0<ARPlusLensNavigation> r0Var = this._lensNavigation;
        yk.a aVarFindDisneyCarouselLensInLists = findDisneyCarouselLensInLists();
        r0Var.setValue(aVarFindDisneyCarouselLensInLists != null ? new ARPlusLensNavigation.ApplyLens(aVarFindDisneyCarouselLensInLists) : null);
    }

    private final void buildCarouselData(ARPlusUserRestriction userRestriction, Function0<Unit> onCompletionListener) {
        List listEmptyList;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CBCameraScreenDocument document = this.cbCameraScreen.getDocument();
        if (document == null || (listEmptyList = document.getLenses()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        objectRef.element = listEmptyList;
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(objectRef, userRestriction, onCompletionListener, null), 3, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void buildCarouselData$default(ARPlusLensViewModel aRPlusLensViewModel, ARPlusUserRestriction aRPlusUserRestriction, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        aRPlusLensViewModel.buildCarouselData(aRPlusUserRestriction, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7 */
    public final Object executeValidationAndHandleErrors(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Unit> continuation) {
        C00561 c00561;
        if (continuation instanceof C00561) {
            c00561 = (C00561) continuation;
            int i = c00561.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00561.label = i - Integer.MIN_VALUE;
            } else {
                c00561 = new C00561(continuation);
            }
        } else {
            c00561 = new C00561(continuation);
        }
        Object obj = c00561.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00561.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                c00561.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                c00561.label = 1;
                Object objInvoke = function1.invoke(c00561);
                this = objInvoke;
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this = this;
            }
        } catch (Exception e) {
            if (!(e instanceof CancellationException)) {
                this._lensNavigation.setValue(ARPlusLensNavigation.ShowErrorBanner.INSTANCE);
                this.hideLoaderView();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CBExploreContent exploreContent_delegate$lambda$0(ARPlusLensViewModel aRPlusLensViewModel) {
        CBExploreContent exploreContent;
        CBCameraScreenDocument document = aRPlusLensViewModel.cbCameraScreen.getDocument();
        return (document == null || (exploreContent = document.getExploreContent()) == null) ? new CBExploreContent((CBExploreCta) null, (CBExploreCta) null, (CBExploreCta) null, (CBExploreScreenDocument) null, (CBRestrictionsDocument) null, 31, (DefaultConstructorMarker) null) : exploreContent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<CBLens> filterOutHiddenLenses(List<CBLens> lenses) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : lenses) {
            if (Intrinsics.areEqual(((CBLens) obj).getShouldBeHidden(), Boolean.FALSE)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<CBLens> filterUnlockedLenses(List<CBLens> lenses, List<ARPlusUnlockedLens> unlockedLenses) {
        Object next;
        ArrayList arrayList = new ArrayList();
        for (Object obj : lenses) {
            CBLens cBLens = (CBLens) obj;
            if (Intrinsics.areEqual(cBLens.getShouldBeHidden(), Boolean.TRUE)) {
                Iterator<T> it = unlockedLenses.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((ARPlusUnlockedLens) next).getLensId(), cBLens.getLensId()));
                if (((ARPlusUnlockedLens) next) != null) {
                }
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    private final void findAndSelectLensNavigation() {
        this._lensNavigation.postValue(ARPlusLensNavigation.FindAndSelectLens.INSTANCE);
    }

    private final void gateModalValidation(yk.a disneyLens, String errorMessage, String genericLensIconUri) {
        this._lensNavigation.setValue(new ARPlusLensNavigation.GateModalValidation(disneyLens, errorMessage, genericLensIconUri));
    }

    static /* synthetic */ void gateModalValidation$default(ARPlusLensViewModel aRPlusLensViewModel, yk.a aVar, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        aRPlusLensViewModel.gateModalValidation(aVar, str, str2);
    }

    private final void handleTooltipBubble() {
        if (this.sharedPreferences.getBoolean(PhotoPassExtensionsUtils.SHOWN_TOOLTIP_BUBBLE, false) || getScreenState().getValue() != ARPlusCameraScreenViewType.CAROUSEL) {
            return;
        }
        this._lensNavigation.setValue(ARPlusLensNavigation.ShowTooltipBubble.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLoaderView() {
        this._showProgressState.setValue(ARPlusLoaderState.HideLoader.INSTANCE);
    }

    private final boolean isUnlockedLens() {
        List<ARPlusUnlockedLens> unlockedLenses = this.unlockLensManager.getUnlockedLenses();
        if ((unlockedLenses instanceof Collection) && unlockedLenses.isEmpty()) {
            return false;
        }
        Iterator<T> it = unlockedLenses.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((ARPlusUnlockedLens) it.next()).getLensId(), this.lensId)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List lensAnalytics_delegate$lambda$0(ARPlusLensViewModel aRPlusLensViewModel) {
        List lenses;
        CBCameraScreenDocument document = aRPlusLensViewModel.cbCameraScreen.getDocument();
        return (document == null || (lenses = document.getLenses()) == null) ? CollectionsKt.emptyList() : lenses;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisneyLensConfiguration lensConfiguration_delegate$lambda$0(ARPlusLensViewModel aRPlusLensViewModel) {
        List<DisneyLens> listEmptyList;
        List lenses;
        Integer maxNumberOfLens;
        CBCameraScreenDocument document = aRPlusLensViewModel.cbCameraScreen.getDocument();
        int iIntValue = (document == null || (maxNumberOfLens = document.getMaxNumberOfLens()) == null) ? -1 : maxNumberOfLens.intValue();
        CBCameraScreenDocument document2 = aRPlusLensViewModel.cbCameraScreen.getDocument();
        if (document2 == null || (lenses = document2.getLenses()) == null || (listEmptyList = CBLensExtKt.mapToDisneyLens(lenses)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new DisneyLensConfiguration(false, true, listEmptyList, iIntValue, true, 0, false, aRPlusLensViewModel.photoPassSecretConfig.getLensesGroupId(), PhotoPassExtensionsUtils.toPhotoPassARPark(aRPlusLensViewModel.photoPassServicesConfig.getParkAffiliation()), 97, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void lensValidationFailureWithGateModal(ARPlusLensInfoDrawerUI lens, RestrictionType restrictionType) throws NoWhenBranchMatchedException {
        CBGatingErrorMessage errorMessage;
        CBText ageRestricted;
        String text;
        CBGating consent;
        CBText title;
        CBGatingErrorMessage errorMessage2;
        CBText location;
        String text2;
        CBGatingErrorMessage errorMessage3;
        CBText location2;
        String text3;
        CBGatingErrorMessage errorMessage4;
        CBText affiliation;
        String text4;
        String strReplace$default;
        yk.a aVarFindDisneyCarouselLensInLists = findDisneyCarouselLensInLists();
        switch (WhenMappings.$EnumSwitchMapping$0[restrictionType.ordinal()]) {
            case 1:
                String str = "";
                CBGatings gatingLens = lens.getGatingLens();
                if (gatingLens != null && (errorMessage = gatingLens.getErrorMessage()) != null && (ageRestricted = errorMessage.getAgeRestricted()) != null && (text = ageRestricted.getText()) != null) {
                    str = text;
                }
                if (aVarFindDisneyCarouselLensInLists != null) {
                    gateModalValidation(aVarFindDisneyCarouselLensInLists, str, this.genericLensIconUri);
                    return;
                }
                return;
            case 2:
                r0<ARPlusLensInfoDrawerState> r0Var = this._updateLensInfoDrawerView;
                CBGatings gatingLens2 = lens.getGatingLens();
                r0Var.postValue(new ShowConsentRequiredView((gatingLens2 == null || (consent = gatingLens2.getConsent()) == null || (title = consent.getTitle()) == null) ? null : title.getText(), lens.getImage()));
                return;
            case 3:
                CBGatings gatingLens3 = lens.getGatingLens();
                String str2 = (gatingLens3 == null || (errorMessage2 = gatingLens3.getErrorMessage()) == null || (location = errorMessage2.getLocation()) == null || (text2 = location.getText()) == null) ? "" : text2;
                if (aVarFindDisneyCarouselLensInLists != null) {
                    gateModalValidation$default(this, aVarFindDisneyCarouselLensInLists, str2, null, 4, null);
                    return;
                }
                return;
            case 4:
                findAndSelectLensNavigation();
                this._updateLensInfoDrawerView.postValue(new ShowGateRestrictionView(lens));
                return;
            case 5:
                CBGatings gatingLens4 = lens.getGatingLens();
                String str3 = (gatingLens4 == null || (errorMessage3 = gatingLens4.getErrorMessage()) == null || (location2 = errorMessage3.getLocation()) == null || (text3 = location2.getText()) == null) ? "" : text3;
                if (aVarFindDisneyCarouselLensInLists != null) {
                    gateModalValidation$default(this, aVarFindDisneyCarouselLensInLists, str3, null, 4, null);
                    return;
                }
                return;
            case 6:
                String name = ((CBAffiliation) CollectionsKt.first(lens.getAffiliations())).getName();
                String str4 = name == null ? "" : name;
                CBGatings gatingLens5 = lens.getGatingLens();
                String str5 = (gatingLens5 == null || (errorMessage4 = gatingLens5.getErrorMessage()) == null || (affiliation = errorMessage4.getAffiliation()) == null || (text4 = affiliation.getText()) == null || (strReplace$default = StringsKt.replace$default(text4, "%s", str4, false, 4, (Object) null)) == null) ? "" : strReplace$default;
                if (aVarFindDisneyCarouselLensInLists != null) {
                    gateModalValidation$default(this, aVarFindDisneyCarouselLensInLists, str5, null, 4, null);
                    return;
                }
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x009f  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    private final void lensValidationFailureWithInfoDrawer(ARPlusLensInfoDrawerUI lens, RestrictionType restrictionType) throws NoWhenBranchMatchedException {
        Object showUnderAgeView;
        CBGating underage;
        CBText title;
        CBGating consent;
        CBText title2;
        CBGating location;
        CBText description;
        CBGating location2;
        CBText title3;
        Object showGateRestrictionView = null;
        text = null;
        text = null;
        String text = null;
        text = null;
        text = null;
        String text2 = null;
        text = null;
        text = null;
        String text3 = null;
        switch (WhenMappings.$EnumSwitchMapping$0[restrictionType.ordinal()]) {
            case 1:
                CBGatings gatingLens = lens.getGatingLens();
                if (gatingLens != null && (underage = gatingLens.getUnderage()) != null && (title = underage.getTitle()) != null) {
                    text3 = title.getText();
                }
                showUnderAgeView = new ShowUnderAgeView(text3, lens.getImage(), lens.getAffiliationTag());
                showGateRestrictionView = showUnderAgeView;
                if (showGateRestrictionView != null) {
                    this._updateLensInfoDrawerView.postValue(showGateRestrictionView);
                    return;
                }
                return;
            case 2:
                CBGatings gatingLens2 = lens.getGatingLens();
                if (gatingLens2 != null && (consent = gatingLens2.getConsent()) != null && (title2 = consent.getTitle()) != null) {
                    text2 = title2.getText();
                }
                showUnderAgeView = new ShowConsentRequiredView(text2, lens.getImage());
                showGateRestrictionView = showUnderAgeView;
                if (showGateRestrictionView != null) {
                    this._updateLensInfoDrawerView.postValue(showGateRestrictionView);
                    return;
                }
                return;
            case 3:
                CBGatings gatingLens3 = lens.getGatingLens();
                String text4 = (gatingLens3 == null || (location2 = gatingLens3.getLocation()) == null || (title3 = location2.getTitle()) == null) ? null : title3.getText();
                CBGatings gatingLens4 = lens.getGatingLens();
                if (gatingLens4 != null && (location = gatingLens4.getLocation()) != null && (description = location.getDescription()) != null) {
                    text = description.getText();
                }
                showUnderAgeView = new ShowBipaJurisdictionRestrictionView(text4, text, lens.getImage());
                showGateRestrictionView = showUnderAgeView;
                if (showGateRestrictionView != null) {
                    this._updateLensInfoDrawerView.postValue(showGateRestrictionView);
                    return;
                }
                return;
            case 4:
                showGateRestrictionView = new ShowGateRestrictionView(lens);
                if (showGateRestrictionView != null) {
                    this._updateLensInfoDrawerView.postValue(showGateRestrictionView);
                    return;
                }
                return;
            case 5:
                showGateRestrictionView = new ShowGeoLocatedLensRestrictionView(lens);
                if (showGateRestrictionView != null) {
                    this._updateLensInfoDrawerView.postValue(showGateRestrictionView);
                    return;
                }
                return;
            case 6:
                if (showGateRestrictionView != null) {
                    this._updateLensInfoDrawerView.postValue(showGateRestrictionView);
                    return;
                }
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<CBLens> limitLenses(List<CBLens> lenses) {
        return getLensConfiguration().i() == -1 ? lenses : CollectionsKt.take(lenses, getLensConfiguration().i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    public final Object manageLensFlowResponse(m<ARPlusLensInfoDrawerUI> mVar, boolean z, boolean z2, boolean z3, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException, NotImplementedError {
        if (mVar instanceof m.c) {
            this.selectedLens = (ARPlusLensInfoDrawerUI) ((m.c) mVar).a();
            Object objExecuteValidationAndHandleErrors = executeValidationAndHandleErrors(new AnonymousClass2(mVar, z, z2, z3, null), continuation);
            return objExecuteValidationAndHandleErrors == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteValidationAndHandleErrors : Unit.INSTANCE;
        }
        if (mVar instanceof m.a) {
            this._lensNavigation.setValue(ARPlusLensNavigation.ShowErrorBanner.INSTANCE);
            return Unit.INSTANCE;
        }
        if (mVar instanceof m.b) {
            throw new NotImplementedError((String) null, 1, (DefaultConstructorMarker) null);
        }
        throw new NoWhenBranchMatchedException();
    }

    static /* synthetic */ Object manageLensFlowResponse$default(ARPlusLensViewModel aRPlusLensViewModel, m mVar, boolean z, boolean z2, boolean z3, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        return aRPlusLensViewModel.manageLensFlowResponse(mVar, z, z2, z3, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    public final void manageResponse(m<? extends File> result, String fileName) throws NoWhenBranchMatchedException, NotImplementedError {
        Object navigateToPreview;
        r0<ARPlusLensNavigation> r0Var = this._lensNavigation;
        if (result instanceof m.c) {
            navigateToPreview = new ARPlusLensNavigation.NavigateToPreview((File) ((m.c) result).a(), PhotoPassExtensionsUtils.MIME_TYPE_IMAGE_JPEG, fileName, this.lensId);
        } else {
            if (!(result instanceof m.a)) {
                if (!(result instanceof m.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                throw new NotImplementedError((String) null, 1, (DefaultConstructorMarker) null);
            }
            navigateToPreview = ARPlusLensNavigation.ShowErrorBanner.INSTANCE;
        }
        r0Var.postValue(navigateToPreview);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyUpdateItemsCarousel(List<CBLens> finalLensesUI) {
        this._lensNavigation.setValue(new ARPlusLensNavigation.UpdateLensItemsCarousel(CBLensExtKt.mapToDisneyLens(finalLensesUI)));
    }

    public static /* synthetic */ void onLensValidationsPassed$default(ARPlusLensViewModel aRPlusLensViewModel, ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 8) != 0) {
            z3 = false;
        }
        aRPlusLensViewModel.onLensValidationsPassed(aRPlusLensInfoDrawerUI, z, z2, z3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onUserValidationFailed$lambda$0(ARPlusLensViewModel aRPlusLensViewModel) {
        aRPlusLensViewModel.shouldShowTutorial();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onUserValidationPassed$lambda$1(ARPlusLensViewModel aRPlusLensViewModel) {
        if (!aRPlusLensViewModel.fromDeeplink) {
            aRPlusLensViewModel.handleFirstTimeUiElements();
        }
        return Unit.INSTANCE;
    }

    private final void restartLensNavigation() {
        r0<ARPlusLensNavigation> r0Var = this._lensNavigation;
        yk.a aVarFindDisneyCarouselLensInLists = findDisneyCarouselLensInLists();
        r0Var.setValue(aVarFindDisneyCarouselLensInLists != null ? new ARPlusLensNavigation.RestartLens(aVarFindDisneyCarouselLensInLists) : null);
    }

    private final void unlockModalValidation(yk.a disneyLens) {
        this._lensNavigation.setValue(new ARPlusLensNavigation.UnlockModalValidation(disneyLens));
    }

    public static /* synthetic */ void validateLens$default(ARPlusLensViewModel aRPlusLensViewModel, yk.a aVar, String str, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        if ((i & 16) != 0) {
            z3 = false;
        }
        aRPlusLensViewModel.validateLens(aVar, str, z, z2, z3);
    }

    public final void clickTip() {
        yk.a aVarFindDisneyCarouselLensInLists;
        ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI = this.selectedLens;
        if (aRPlusLensInfoDrawerUI == null || (aVarFindDisneyCarouselLensInLists = findDisneyCarouselLensInLists()) == null) {
            return;
        }
        validateLens$default(this, aVarFindDisneyCarouselLensInLists, aRPlusLensInfoDrawerUI.getIconUri(), false, false, true, 12, null);
    }

    public final void closeInfoDrawer() {
        this._updateLensInfoDrawerView.postValue(HideInfoDrawerView.INSTANCE);
    }

    @Nullable
    public final yk.a findDisneyCarouselLensInLists() {
        Object obj = null;
        if (ARPlusLensesUtils.INSTANCE.isLensInCarousel(this.filteredDisneyLenses, this.lensId)) {
            for (Object obj2 : this.filteredDisneyLenses) {
                LensesComponent.Lens lensC = ((yk.a) obj2).c();
                if (Intrinsics.areEqual(lensC != null ? lensC.getId() : null, this.lensId)) {
                    obj = obj2;
                    break;
                }
            }
            return (yk.a) obj;
        }
        for (Object obj3 : this.unfilteredDisneyLenses) {
            LensesComponent.Lens lensC2 = ((yk.a) obj3).c();
            if (Intrinsics.areEqual(lensC2 != null ? lensC2.getId() : null, this.lensId)) {
                obj = obj3;
                break;
            }
        }
        return (yk.a) obj;
    }

    public final boolean getCarouselAlreadyUpdated() {
        return this.carouselAlreadyUpdated;
    }

    @NotNull
    public final CBExploreContent getExploreContent() {
        return (CBExploreContent) this.exploreContent.getValue();
    }

    public final void getFileFromImage(@NotNull Bitmap image, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00571(image, fileName, null), 3, (Object) null);
    }

    @NotNull
    public final List<yk.a> getFilteredDisneyLenses() {
        return this.filteredDisneyLenses;
    }

    public final boolean getFromDeeplink() {
        return this.fromDeeplink;
    }

    @NotNull
    public final String getGenericLensIconUri() {
        return this.genericLensIconUri;
    }

    @NotNull
    public final List<CBLens> getLensAnalytics() {
        return (List) this.lensAnalytics.getValue();
    }

    @NotNull
    public final DisneyLensConfiguration getLensConfiguration() {
        return (DisneyLensConfiguration) this.lensConfiguration.getValue();
    }

    @NotNull
    public final String getLensId() {
        return this.lensId;
    }

    @NotNull
    public final m0<ARPlusLensNavigation> getLensNavigation() {
        return this._lensNavigation;
    }

    @NotNull
    public final String getLensNotFoundErrorMessage() {
        return this.lensNotFoundErrorMessage;
    }

    @NotNull
    public final m0<ARPlusCameraScreenViewType> getScreenState() {
        return this._screenState;
    }

    @Nullable
    public final ARPlusLensInfoDrawerUI getSelectedLens() {
        return this.selectedLens;
    }

    @NotNull
    public final m0<ARPlusLoaderState> getShowProgressState() {
        return this._showProgressState;
    }

    @NotNull
    public final List<yk.a> getUnfilteredDisneyLenses() {
        return this.unfilteredDisneyLenses;
    }

    @NotNull
    public final m0<ARPlusLensInfoDrawerState> getUpdateLensInfoDrawerView() {
        return this._updateLensInfoDrawerView;
    }

    public final void handleFirstTimeUiElements() {
        if (shouldShowTutorial()) {
            return;
        }
        handleTooltipBubble();
    }

    public final void initializeValidator() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00581(null), 3, (Object) null);
    }

    public final boolean isLensUnlockable(@NotNull yk.a disneyLens) {
        DisneyLens disneyLensB;
        Intrinsics.checkNotNullParameter(disneyLens, "disneyLens");
        return PhotoPassExtensionsUtils.isARPlusUnlockEnabled(this.photoPassSecretConfig, this.remoteConfiguration, this.appVersionUtils) && (disneyLensB = disneyLens.b()) != null && disneyLensB.f() && !isUnlockedLens();
    }

    @NotNull
    public final List<CBLens> matchDisneyWithSnapLenses(@NotNull List<CBLens> disneyLenses) {
        Intrinsics.checkNotNullParameter(disneyLenses, "disneyLenses");
        ArrayList arrayList = new ArrayList();
        for (CBLens cBLens : disneyLenses) {
            for (yk.a aVar : this.unfilteredDisneyLenses) {
                String lensId = cBLens.getLensId();
                LensesComponent.Lens lensC = aVar.c();
                if (Intrinsics.areEqual(lensId, lensC != null ? lensC.getId() : null)) {
                    arrayList.add(cBLens);
                }
            }
        }
        return arrayList;
    }

    public final void navigateToBack() {
        this._lensNavigation.postValue(ARPlusLensNavigation.NavigateToBack.INSTANCE);
    }

    public final void navigateToConsent() {
        closeInfoDrawer();
        this._lensNavigation.postValue(ARPlusLensNavigation.NavigateToConsent.INSTANCE);
    }

    public final void navigateToDeepLink(@Nullable String deepLink) {
        if (deepLink == null || StringsKt.isBlank(deepLink)) {
            return;
        }
        this._lensNavigation.postValue(new ARPlusLensNavigation.NavigateToDeepLink(deepLink));
    }

    public final void navigateToExploreLensesCarousel() {
        String deeplink;
        CBExploreCta exploreCTACarousel = getExploreContent().getExploreCTACarousel();
        if (exploreCTACarousel == null || (deeplink = exploreCTACarousel.getDeeplink()) == null) {
            return;
        }
        this._lensNavigation.postValue(new ARPlusLensNavigation.NavigateToDeepLink(deeplink));
    }

    public final void navigateToExploreLensesFooter() {
        String deeplink;
        CBExploreCta exploreCTAFooter = getExploreContent().getExploreCTAFooter();
        if (exploreCTAFooter == null || (deeplink = exploreCTAFooter.getDeeplink()) == null) {
            return;
        }
        this._lensNavigation.postValue(new ARPlusLensNavigation.NavigateToDeepLink(deeplink));
    }

    public final void navigateToPreview(@NotNull File file, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this._lensNavigation.postValue(new ARPlusLensNavigation.NavigateToPreview(file, PhotoPassExtensionsUtils.MIME_TYPE_VIDEO_MP4, fileName, this.lensId));
    }

    public final void navigateToTutorial() {
        this._lensNavigation.postValue(ARPlusLensNavigation.NavigateToTutorial.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onLensValidationFailed(@NotNull ARPlusLensInfoDrawerUI lens, @NotNull RestrictionType restrictionType, boolean fromDeeplink) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(lens, "lens");
        Intrinsics.checkNotNullParameter(restrictionType, "restrictionType");
        closeInfoDrawer();
        if (fromDeeplink) {
            lensValidationFailureWithGateModal(lens, restrictionType);
        } else {
            lensValidationFailureWithInfoDrawer(lens, restrictionType);
        }
    }

    public final void onLensValidationsPassed(@NotNull ARPlusLensInfoDrawerUI lens, boolean fromInfo, boolean fromDeeplink, boolean fromTip) {
        Intrinsics.checkNotNullParameter(lens, "lens");
        if (fromInfo) {
            this._updateLensInfoDrawerView.setValue(new ShowLensDescriptionView(lens));
            return;
        }
        yk.a aVarFindDisneyCarouselLensInLists = findDisneyCarouselLensInLists();
        if (aVarFindDisneyCarouselLensInLists != null && isLensUnlockable(aVarFindDisneyCarouselLensInLists)) {
            closeInfoDrawer();
            yk.a aVarFindDisneyCarouselLensInLists2 = findDisneyCarouselLensInLists();
            if (aVarFindDisneyCarouselLensInLists2 != null) {
                unlockModalValidation(aVarFindDisneyCarouselLensInLists2);
                return;
            }
            return;
        }
        if (fromDeeplink) {
            findAndSelectLensNavigation();
        } else if (fromTip) {
            closeInfoDrawer();
            restartLensNavigation();
        } else {
            closeInfoDrawer();
            applyLensNavigation();
        }
    }

    public final void onUserValidationFailed(@NotNull RestrictionType restrictionType, @NotNull ARPlusUserRestriction userRestriction) {
        Intrinsics.checkNotNullParameter(restrictionType, "restrictionType");
        Intrinsics.checkNotNullParameter(userRestriction, "userRestriction");
        int i = WhenMappings.$EnumSwitchMapping$0[restrictionType.ordinal()];
        if (i == 1) {
            buildCarouselData(userRestriction, new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.a
                public final Object invoke() {
                    return ARPlusLensViewModel.onUserValidationFailed$lambda$0(this.a);
                }
            });
        } else {
            if (i != 2) {
                return;
            }
            buildCarouselData$default(this, userRestriction, null, 2, null);
            this._lensNavigation.postValue(ARPlusLensNavigation.NavigateToConsent.INSTANCE);
        }
    }

    public final void onUserValidationPassed(@NotNull ARPlusUserRestriction userRestriction) {
        Intrinsics.checkNotNullParameter(userRestriction, "userRestriction");
        userRestriction.getHasEntitlement();
        userRestriction.isUserUnderAge();
        userRestriction.isConsentApproved();
        buildCarouselData(userRestriction, new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.b
            public final Object invoke() {
                return ARPlusLensViewModel.onUserValidationPassed$lambda$1(this.a);
            }
        });
        closeInfoDrawer();
    }

    @NotNull
    public final List<CBLens> orderByUnlockedLenses(@NotNull List<CBLens> lenses, @NotNull List<ARPlusUnlockedLens> unlockedLenses) {
        Intrinsics.checkNotNullParameter(lenses, "lenses");
        Intrinsics.checkNotNullParameter(unlockedLenses, "unlockedLenses");
        List<CBLens> mutableList = CollectionsKt.toMutableList(lenses);
        for (ARPlusUnlockedLens aRPlusUnlockedLens : CollectionsKt.sortedWith(unlockedLenses, new Comparator() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$orderByUnlockedLenses$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((ARPlusUnlockedLens) t).getStartDate(), ((ARPlusUnlockedLens) t2).getStartDate());
            }
        })) {
            Iterator<CBLens> it = mutableList.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (StringsKt.equals$default(it.next().getLensId(), aRPlusUnlockedLens.getLensId(), false, 2, (Object) null)) {
                    break;
                }
                i++;
            }
            Integer numValueOf = Integer.valueOf(i);
            Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
            if (num != null) {
                int iIntValue = num.intValue();
                CBLens cBLens = mutableList.get(iIntValue);
                mutableList.remove(iIntValue);
                mutableList.add(0, cBLens);
            }
        }
        return mutableList;
    }

    public final void resetUnlockedLens() {
        this.unlockLensManager.lockLens(this.lensId);
    }

    public final void setCarouselAlreadyUpdated(boolean z) {
        this.carouselAlreadyUpdated = z;
    }

    public final void setFilteredDisneyLenses(@NotNull List<yk.a> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.filteredDisneyLenses = list;
    }

    public final void setFromDeeplink(boolean z) {
        this.fromDeeplink = z;
    }

    public final void setGenericLensIconUri(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.genericLensIconUri = str;
    }

    public final void setLensId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lensId = str;
    }

    public final void setLensNotFoundErrorMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lensNotFoundErrorMessage = str;
    }

    public final void setScreenState(@NotNull ARPlusCameraScreenViewType state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this._screenState.setValue(state);
    }

    public final void setSelectedLens(@Nullable ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI) {
        this.selectedLens = aRPlusLensInfoDrawerUI;
    }

    public final void setUnfilteredDisneyLenses(@NotNull List<yk.a> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.unfilteredDisneyLenses = list;
    }

    public final boolean shouldShowTutorial() {
        if (this.sharedPreferences.getBoolean(PhotoPassExtensionsUtils.ARPLUS_TUTORIAL_SEEN, false) || !StringsKt.isBlank(this.lensId)) {
            return false;
        }
        this._lensNavigation.setValue(ARPlusLensNavigation.NavigateToTutorial.INSTANCE);
        return true;
    }

    public final void showLensInfoView() {
        yk.a aVarFindDisneyCarouselLensInLists;
        ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI = this.selectedLens;
        if (aRPlusLensInfoDrawerUI == null || (aVarFindDisneyCarouselLensInLists = findDisneyCarouselLensInLists()) == null) {
            return;
        }
        validateLens$default(this, aVarFindDisneyCarouselLensInLists, aRPlusLensInfoDrawerUI.getIconUri(), true, false, false, 24, null);
    }

    public final void showLoaderView(boolean showWithBackground) {
        this._showProgressState.setValue(new ARPlusLoaderState.ShowLoader(showWithBackground));
    }

    public final void startLocationTracking() {
        this.arPlusLocationServicesManager.startTracking();
    }

    public final void unlockLens(@NotNull yk.a lens) {
        Intrinsics.checkNotNullParameter(lens, "lens");
        DisneyLens disneyLensB = lens.b();
        this.unlockLensManager.unlockLens(this.lensId, disneyLensB != null ? disneyLensB.d() : 0L);
    }

    public final void updateBipaConsentAndInitializeCamera(boolean value) {
        this.sharedPreferences.edit().putBoolean(PhotoPassExtensionsUtils.ARPLUS_CONSENT_APPROVED, value).apply();
        this.userInteractor.getUserRestriction().setConsentApproved(Boolean.valueOf(value));
        ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI = this.selectedLens;
        if (aRPlusLensInfoDrawerUI != null) {
            showLoaderView(false);
            if (i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new ARPlusLensViewModel$updateBipaConsentAndInitializeCamera$1$1(this, aRPlusLensInfoDrawerUI, null), 3, (Object) null) != null) {
                return;
            }
        }
        hideLoaderView();
        findAndSelectLensNavigation();
        if (!this.fromDeeplink) {
            handleFirstTimeUiElements();
        }
        Unit unit = Unit.INSTANCE;
    }

    public final void updateFilteredDisneyLenses(@NotNull List<yk.a> filteredDisneyLenses) {
        Intrinsics.checkNotNullParameter(filteredDisneyLenses, "filteredDisneyLenses");
        this.filteredDisneyLenses = filteredDisneyLenses;
    }

    public final void updateUnfilteredDisneyLenses(@NotNull List<yk.a> unfilteredDisneyLenses) {
        Intrinsics.checkNotNullParameter(unfilteredDisneyLenses, "unfilteredDisneyLenses");
        this.unfilteredDisneyLenses = unfilteredDisneyLenses;
    }

    public final void validateLens(@NotNull yk.a disneyCarouselLens, @NotNull String iconUri, boolean fromInfo, boolean fromDeeplink, boolean fromTip) {
        Intrinsics.checkNotNullParameter(disneyCarouselLens, "disneyCarouselLens");
        Intrinsics.checkNotNullParameter(iconUri, "iconUri");
        DisneyLens disneyLensB = disneyCarouselLens.b();
        if (disneyLensB != null) {
            this.lensId = disneyLensB.c();
        }
        i2.h(s1.a(this).getCoroutineContext(), new CancellationException());
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00592(iconUri, fromInfo, fromDeeplink, fromTip, null), 3, (Object) null);
    }

    public final void validateUnlockedLens() {
        for (ARPlusUnlockedLens aRPlusUnlockedLens : this.unlockLensManager.getUnlockedLenses()) {
            if (this.unlockLensManager.shouldLockLens(aRPlusUnlockedLens.getLensId())) {
                this.unlockLensManager.lockLens(aRPlusUnlockedLens.getLensId());
            }
        }
    }

    public final void validateUserRestrictions() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00601(null), 3, (Object) null);
    }
}
