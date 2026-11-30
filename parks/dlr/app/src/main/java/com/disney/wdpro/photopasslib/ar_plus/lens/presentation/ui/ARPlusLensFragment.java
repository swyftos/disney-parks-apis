package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.media.ar.plus.model.DisneyLens;
import com.disney.media.ar.plus.model.DisneyLensConfiguration;
import com.disney.media.ar.plus.model.common.ARPlusText;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopass.services.dto.CBCta;
import com.disney.wdpro.photopass.services.dto.CBExploreContent;
import com.disney.wdpro.photopass.services.dto.CBExploreCta;
import com.disney.wdpro.photopass.services.dto.CBGate;
import com.disney.wdpro.photopass.services.dto.CBInfoDrawer;
import com.disney.wdpro.photopass.services.dto.CBLens;
import com.disney.wdpro.photopass.services.dto.CBMedia;
import com.disney.wdpro.photopass.services.dto.CBText;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.ar_plus.common.ARPlusLensesUtils;
import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.viewmodel.ARPlusConsentViewModel;
import com.disney.wdpro.photopasslib.ar_plus.gate.presentation.ui.ARPlusGateModalView;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.GateRestrictionType;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.DisneyCarouselItem;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.DisneyCarouselView;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.infodrawer.InfoDrawerCtaListener;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.infodrawer.LensInfoDrawer;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensInfoDrawerState;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensInfoDrawerUI;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensNavigation;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLoaderState;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.HideInfoDrawerView;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ShowBipaJurisdictionRestrictionView;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ShowConsentRequiredView;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ShowGateRestrictionView;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ShowGeoLocatedLensRestrictionView;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ShowLensDescriptionView;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ShowUnderAgeView;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel;
import com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.models.TutorialStatus;
import com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.ARPlusTutorialView;
import com.disney.wdpro.photopasslib.ar_plus.unlock.presentation.ui.ARPlusUnlockView;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.extentions.ViewKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBanner;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerView;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.photopasslib.util.PhotoPassEdgeToEdgeExt;
import com.disney.wdpro.support.ftue.FtueActivity;
import com.snap.camerakit.lenses.LensesComponent;
import com.snap.camerakit.support.widget.SnapButtonView;
import java.io.File;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0086\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ²\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002²\u0002B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0007J)\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u0014J\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u0007J\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\u0007J\u000f\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010\u0007J\u0017\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\f2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\b+\u0010\u0007J\u0017\u0010-\u001a\u00020\f2\u0006\u0010,\u001a\u00020'H\u0002¢\u0006\u0004\b-\u0010*J\u000f\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010\u0007J\u000f\u0010/\u001a\u00020\fH\u0002¢\u0006\u0004\b/\u0010\u0007J\u000f\u00100\u001a\u00020\fH\u0002¢\u0006\u0004\b0\u0010\u0007J\u000f\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u0010\u0007J\u0017\u00104\u001a\u00020\f2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\f2\u0006\u00106\u001a\u00020'H\u0002¢\u0006\u0004\b7\u0010*J\u0017\u0010:\u001a\u00020\f2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\f2\u0006\u0010$\u001a\u00020<H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020'2\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\f2\u0006\u0010C\u001a\u00020'H\u0002¢\u0006\u0004\bD\u0010*J\u000f\u0010E\u001a\u00020\fH\u0002¢\u0006\u0004\bE\u0010\u0007J\u000f\u0010F\u001a\u00020\fH\u0002¢\u0006\u0004\bF\u0010\u0007J\u000f\u0010G\u001a\u00020\fH\u0002¢\u0006\u0004\bG\u0010\u0007J\u0017\u0010J\u001a\u00020\f2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\f2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bL\u0010KJ\u000f\u0010M\u001a\u00020\fH\u0002¢\u0006\u0004\bM\u0010\u0007J\u000f\u0010N\u001a\u00020\fH\u0002¢\u0006\u0004\bN\u0010\u0007J\u000f\u0010O\u001a\u00020\fH\u0002¢\u0006\u0004\bO\u0010\u0007J?\u0010Y\u001a\n X*\u0004\u0018\u00010W0W2\u0006\u0010Q\u001a\u00020P2\u0006\u0010S\u001a\u00020R2\u0006\u0010T\u001a\u00020R2\u000e\b\u0002\u0010V\u001a\b\u0012\u0004\u0012\u00020\f0UH\u0002¢\u0006\u0004\bY\u0010ZJ\u0017\u0010]\u001a\u00020\f2\u0006\u0010\\\u001a\u00020[H\u0002¢\u0006\u0004\b]\u0010^J\u0017\u0010a\u001a\u00020\f2\u0006\u0010`\u001a\u00020_H\u0002¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020\nH\u0002¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\nH\u0002¢\u0006\u0004\be\u0010dJ\u000f\u0010f\u001a\u00020\fH\u0002¢\u0006\u0004\bf\u0010\u0007J\u000f\u0010g\u001a\u00020\fH\u0002¢\u0006\u0004\bg\u0010\u0007J\u000f\u0010h\u001a\u00020\fH\u0002¢\u0006\u0004\bh\u0010\u0007J\u000f\u0010i\u001a\u00020\fH\u0002¢\u0006\u0004\bi\u0010\u0007J1\u0010n\u001a\u00020\n2\u0006\u0010j\u001a\u00020\n2\u0006\u0010k\u001a\u00020\n2\u0006\u0010l\u001a\u00020\n2\b\u0010m\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bn\u0010oJ\u0017\u0010p\u001a\u00020\f2\u0006\u0010m\u001a\u00020\nH\u0002¢\u0006\u0004\bp\u0010qJ\u000f\u0010r\u001a\u00020\fH\u0002¢\u0006\u0004\br\u0010\u0007J\u000f\u0010s\u001a\u00020\fH\u0002¢\u0006\u0004\bs\u0010\u0007J\u0019\u0010t\u001a\u00020\f2\b\u0010m\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bt\u0010qJ!\u0010v\u001a\u00020\f2\u0006\u0010u\u001a\u00020\n2\b\b\u0002\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\bv\u0010wJ!\u0010z\u001a\u00020\f2\u0006\u0010y\u001a\u00020x2\b\b\u0002\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\bz\u0010{J#\u0010|\u001a\u00020\f2\u0006\u0010$\u001a\u00020\n2\n\b\u0002\u0010u\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b|\u0010wJ\u0017\u0010}\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b}\u0010\u0014J\u001a\u0010\u0080\u0001\u001a\u00020\f2\u0006\u0010\u007f\u001a\u00020~H\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001a\u0010\u0082\u0001\u001a\u00020\f2\u0006\u0010\u007f\u001a\u00020~H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0081\u0001J\u0019\u0010\u0083\u0001\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0005\b\u0083\u0001\u0010 J\u0011\u0010\u0084\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b\u0084\u0001\u0010\u0007J\u0011\u0010\u0085\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b\u0085\u0001\u0010\u0007J\u0011\u0010\u0086\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b\u0086\u0001\u0010\u0007J\u0019\u0010\u0087\u0001\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0005\b\u0087\u0001\u0010\u0014J\u0011\u0010\u0088\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b\u0088\u0001\u0010\u0007J\u0019\u0010\u0089\u0001\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0005\b\u0089\u0001\u0010\u0014J\u0011\u0010\u008a\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b\u008a\u0001\u0010\u0007J\u001e\u0010\u008d\u0001\u001a\u00020\f2\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u0001H\u0016¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J4\u0010\u0093\u0001\u001a\u00020\u001d2\b\u0010\u0090\u0001\u001a\u00030\u008f\u00012\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u00012\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u0001H\u0016¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J&\u0010\u0095\u0001\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u0001H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0011\u0010\u0097\u0001\u001a\u00020\fH\u0016¢\u0006\u0005\b\u0097\u0001\u0010\u0007J\u0011\u0010\u0098\u0001\u001a\u00020\fH\u0016¢\u0006\u0005\b\u0098\u0001\u0010\u0007J\u0011\u0010\u0099\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b\u0099\u0001\u0010dJ \u0010\u009b\u0001\u001a\u00020\f2\r\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0016¢\u0006\u0005\b\u009b\u0001\u0010\u0012J\u0013\u0010\u009d\u0001\u001a\u00030\u009c\u0001H\u0016¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u0011\u0010\u009f\u0001\u001a\u00020\fH\u0016¢\u0006\u0005\b\u009f\u0001\u0010\u0007J\"\u0010¡\u0001\u001a\u00020\f2\u0007\u0010 \u0001\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0005\b¡\u0001\u0010wJ \u0010£\u0001\u001a\u00020\f2\r\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0016¢\u0006\u0005\b£\u0001\u0010\u0012J\u0019\u0010¤\u0001\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0005\b¤\u0001\u0010\u0014J\u0011\u0010¥\u0001\u001a\u00020\fH\u0016¢\u0006\u0005\b¥\u0001\u0010\u0007J\u0011\u0010¦\u0001\u001a\u00020\fH\u0016¢\u0006\u0005\b¦\u0001\u0010\u0007J\u001c\u0010©\u0001\u001a\u00020\f2\b\u0010¨\u0001\u001a\u00030§\u0001H\u0016¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u0014\u0010«\u0001\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0013\u0010®\u0001\u001a\u00030\u00ad\u0001H\u0016¢\u0006\u0006\b®\u0001\u0010¯\u0001J\u0011\u0010°\u0001\u001a\u00020\fH\u0016¢\u0006\u0005\b°\u0001\u0010\u0007J\u0011\u0010±\u0001\u001a\u00020\fH\u0016¢\u0006\u0005\b±\u0001\u0010\u0007J\u0011\u0010²\u0001\u001a\u00020\fH\u0016¢\u0006\u0005\b²\u0001\u0010\u0007R*\u0010´\u0001\u001a\u00030³\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R*\u0010»\u0001\u001a\u00030º\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001R*\u0010Â\u0001\u001a\u00030Á\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R*\u0010É\u0001\u001a\u00030È\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0006\bÍ\u0001\u0010Î\u0001R*\u0010Ð\u0001\u001a\u00030Ï\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R*\u0010×\u0001\u001a\u00030Ö\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b×\u0001\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001\"\u0006\bÛ\u0001\u0010Ü\u0001R*\u0010Þ\u0001\u001a\u00030Ý\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÞ\u0001\u0010ß\u0001\u001a\u0006\bà\u0001\u0010á\u0001\"\u0006\bâ\u0001\u0010ã\u0001R!\u0010é\u0001\u001a\u00030ä\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bå\u0001\u0010æ\u0001\u001a\u0006\bç\u0001\u0010è\u0001R!\u0010î\u0001\u001a\u00030ê\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bë\u0001\u0010æ\u0001\u001a\u0006\bì\u0001\u0010í\u0001R\u0019\u0010ï\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R\u001b\u0010ñ\u0001\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001R\u001b\u0010ó\u0001\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0001\u0010ô\u0001R!\u0010õ\u0001\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bõ\u0001\u0010ö\u0001R\u001a\u0010ø\u0001\u001a\u00030÷\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bø\u0001\u0010ù\u0001R\u001a\u0010û\u0001\u001a\u00030ú\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bû\u0001\u0010ü\u0001R\u001a\u0010ý\u0001\u001a\u00030ú\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bý\u0001\u0010ü\u0001R\u001a\u0010þ\u0001\u001a\u00030ú\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bþ\u0001\u0010ü\u0001R\u001a\u0010ÿ\u0001\u001a\u00030ú\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÿ\u0001\u0010ü\u0001R\u001a\u0010\u0080\u0002\u001a\u00030ú\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0080\u0002\u0010ü\u0001R\u001a\u0010\u0082\u0002\u001a\u00030\u0081\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002R\u001a\u0010\u0084\u0002\u001a\u00030ú\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0084\u0002\u0010ü\u0001R\u0019\u0010\u0085\u0002\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0085\u0002\u0010\u0086\u0002R\u0019\u0010\u0087\u0002\u001a\u00020~8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0088\u0002R\u001a\u0010\u008a\u0002\u001a\u00030\u0089\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u008b\u0002R\u001a\u0010\u008d\u0002\u001a\u00030\u008c\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u008e\u0002R\u001a\u0010\u008f\u0002\u001a\u00030÷\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008f\u0002\u0010ù\u0001R\u001a\u0010\u0091\u0002\u001a\u00030\u0090\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0091\u0002\u0010\u0092\u0002R\u001a\u0010\u0094\u0002\u001a\u00030\u0093\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u0095\u0002R\u001a\u0010\u0096\u0002\u001a\u00030\u0090\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0092\u0002R\u001a\u0010\u0098\u0002\u001a\u00030\u0097\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0099\u0002R\u0019\u0010\u009a\u0002\u001a\u00020~8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009a\u0002\u0010\u0088\u0002R\u001a\u0010\u009b\u0002\u001a\u00030ú\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009b\u0002\u0010ü\u0001R\u0019\u0010\u009c\u0002\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009c\u0002\u0010\u0086\u0002R\u001a\u0010\u009e\u0002\u001a\u00030\u009d\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009e\u0002\u0010\u009f\u0002R\u001a\u0010 \u0002\u001a\u00030\u0090\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b \u0002\u0010\u0092\u0002R\u001a\u0010¡\u0002\u001a\u00030\u0091\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¡\u0002\u0010¢\u0002R\u0019\u0010£\u0002\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b£\u0002\u0010\u0086\u0002R\u001a\u0010¥\u0002\u001a\u00030¤\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¥\u0002\u0010¦\u0002R\u0019\u0010§\u0002\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0002\u0010¨\u0002R\u0019\u0010©\u0002\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0002\u0010¨\u0002R1\u0010¬\u0002\u001a\n\u0012\u0005\u0012\u00030«\u00020ª\u00028\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b¬\u0002\u0010\u00ad\u0002\u001a\u0006\b®\u0002\u0010¯\u0002\"\u0006\b°\u0002\u0010±\u0002¨\u0006³\u0002"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensFragment;", "Lcom/disney/wdpro/commons/f;", "Lwk/a;", "Lcom/disney/wdpro/support/permissions/s;", "Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/ui/ARPlusTutorialView$ARPlusTutorialListener;", "Lcom/disney/wdpro/photopasslib/ar_plus/unlock/presentation/ui/ARPlusUnlockView$ARPlusUnlockListener;", "<init>", "()V", "Lyk/a;", "disneyCarouselLens", "", "iconUri", "", "processLensValidation", "(Lyk/a;Ljava/lang/String;)V", "", "buildCarouselLenses", "updateDisneyCarousel", "(Ljava/util/List;)V", "applyLensEffect", "(Lyk/a;)V", "findAndSelectLens", "disneyLens", "errorMessage", "genericLensIconUri", "gateModalValidation", "(Lyk/a;Ljava/lang/String;Ljava/lang/String;)V", "unlockModalValidation", "validatePermissions", "Landroid/view/View;", "view", "setUpView", "(Landroid/view/View;)V", "setUpExploreCTAIcons", "enableExploreCTAViews", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusCameraScreenViewType;", "state", "setUpViewByState", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusCameraScreenViewType;)V", "", "enabled", "updateEnabledIcons", "(Z)V", "setUpAccessibility", "cameraFacingFront", "setCameraIconContentDescription", "startAccessibilityCameraEnable", "validateUnlockedLens", "removeUnlockedLenses", "setUpObservers", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLoaderState;", "loaderState", "onProgressState", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLoaderState;)V", "showWithBackground", "showLoader", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "navigation", "onNavigationEvent", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;)V", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerState;", "onLensInfoDrawerState", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerState;)V", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;", "uiData", "shouldShowGateRestriction", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;)Z", "isConsentApproved", "onConsentApproval", "showErrorBanner", "initCamera", "setUpCaptureListener", "Lcom/snap/camerakit/support/widget/SnapButtonView$a;", "captureType", "checkAnimationFlashVideo", "(Lcom/snap/camerakit/support/widget/SnapButtonView$a;)V", "checkAnimationFlash", "startAnimationVideo", "endAnimationVideo", "startAnimationFlash", "Landroid/content/Context;", "context", "", "startColor", "endColor", "Lkotlin/Function0;", "callback", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "getAnimationFlash", "(Landroid/content/Context;IILkotlin/jvm/functions/Function0;)Landroid/animation/ValueAnimator;", "Ljava/io/File;", "video", "captureVideo", "(Ljava/io/File;)V", "Landroid/graphics/Bitmap;", "image", "captureImage", "(Landroid/graphics/Bitmap;)V", "getFileName", "()Ljava/lang/String;", "getLensName", "setUpListeners", "flipFlashIcon", "showSnapIcon", "hideSnapIcon", "overallLensStatus", "userLensStatus", "userStatusReason", ARPlusLensActivity.LENS_ID, "buildLensUsageAnalytics", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "sendAnalyticsTipsLens", "(Ljava/lang/String;)V", "sendAnalyticsExploreLensesFooter", "sendAnalyticsExploreLensesCarousel", "sendAnalyticsLensSelected", "action", "sendAnalyticsArPlus", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "analytics", "sendAnalytics", "(Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Ljava/lang/String;)V", "sendAnalyticsInfoDrawer", "executeLens", "Landroidx/constraintlayout/widget/ConstraintLayout;", "bubble", "setToolTipBubbleAtCentrePosition", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "setTooltipBubbleVisibility", "fadeAwayView", "showTutorial", "setTutorialSeen", "showUnlockModal", "startUnlockFlow", "showGateModal", "startGateFlow", "setViewToCarousel", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "getAnalyticsPageName", "snapCMSMatchedLenses", "getLenses", "Landroid/graphics/Rect;", "getRectCarousel", "()Landroid/graphics/Rect;", "initializeListeners", "idLens", "onClickInfoIcon", "lenses", "updateLenses", "selectLens", "clearLens", "finishLensSetUp", "Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/models/TutorialStatus;", "status", "changeStatus", "(Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/models/TutorialStatus;)V", "getLensesBubbleTargetView", "()Landroid/view/View;", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "closingTutorial", "unlockLens", "dismissUnlockModal", "Landroid/content/SharedPreferences;", "sharedPref", "Landroid/content/SharedPreferences;", "getSharedPref", "()Landroid/content/SharedPreferences;", "setSharedPref", "(Landroid/content/SharedPreferences;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "bannerHelper", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "getBannerHelper", "()Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "setBannerHelper", "(Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;)V", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;", "userInteractor", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;", "getUserInteractor", "()Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;", "setUserInteractor", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;)V", "Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "photoPassSecretConfig", "Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "getPhotoPassSecretConfig", "()Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "setPhotoPassSecretConfig", "(Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;)V", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/viewmodel/ARPlusLensViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/viewmodel/ARPlusLensViewModel;", "viewModel", "Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/viewmodel/ARPlusConsentViewModel;", "arPlusConsentViewModel$delegate", "getArPlusConsentViewModel", "()Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/viewmodel/ARPlusConsentViewModel;", "arPlusConsentViewModel", "permissionsID", "Ljava/lang/String;", "viewCameraScreenType", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusCameraScreenViewType;", "selectedLens", "Lyk/a;", "onInfoDrawerAnimationFinished", "Lkotlin/jvm/functions/Function0;", "Landroid/widget/FrameLayout;", "arPlusLensFrame", "Landroid/widget/FrameLayout;", "Landroid/widget/ImageView;", "closeIcon", "Landroid/widget/ImageView;", "switchCameraIcon", "flashIcon", "gridIcon", "helpIcon", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/GridLinesView;", "gridView", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/GridLinesView;", "snapIcon", "flashView", "Landroid/view/View;", "tooltipBubble", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/carousel/DisneyCarouselView;", "disneyCarouselView", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/carousel/DisneyCarouselView;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/custom/infodrawer/LensInfoDrawer;", "lensInfoDrawer", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/custom/infodrawer/LensInfoDrawer;", "progressView", "Landroid/view/ViewStub;", "tutorialViewStub", "Landroid/view/ViewStub;", "Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/ui/ARPlusTutorialView;", "tutorialView", "Lcom/disney/wdpro/photopasslib/ar_plus/tutorial/presentation/ui/ARPlusTutorialView;", "unlockViewStub", "Lcom/disney/wdpro/photopasslib/ar_plus/unlock/presentation/ui/ARPlusUnlockView;", "unlockView", "Lcom/disney/wdpro/photopasslib/ar_plus/unlock/presentation/ui/ARPlusUnlockView;", "toolsContainer", "exploreLensCTAIcon", "tutorialViewBg", "Lcom/disney/wdpro/photopasslib/ar_plus/gate/presentation/ui/ARPlusGateModalView;", "gateModalView", "Lcom/disney/wdpro/photopasslib/ar_plus/gate/presentation/ui/ARPlusGateModalView;", "gateModalViewStub", "exploreLenses", "Landroid/view/ViewGroup;", "infoDrawerBackground", "Lal/t;", "disneyLensCameraFragment", "Lal/t;", "userNavigateToDefaultLens", "Z", "fromExplore", "Lg/c;", "Landroid/content/Intent;", "permissionActivityResult", "Lg/c;", "getPermissionActivityResult", "()Lg/c;", "setPermissionActivityResult", "(Lg/c;)V", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nARPlusLensFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusLensFragment.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensFragment\n+ 2 PhotoPassExtensions.kt\ncom/disney/wdpro/photopasslib/ui/util/PhotoPassExtensionsUtils\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n+ 6 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 7 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$1\n*L\n1#1,1519:1\n618#2,4:1520\n1#3:1524\n360#4,7:1525\n255#5:1532\n255#5:1533\n255#5:1534\n255#5:1535\n23#6,3:1536\n26#6:1540\n23#6,3:1541\n26#6:1545\n23#7:1539\n23#7:1544\n*S KotlinDebug\n*F\n+ 1 ARPlusLensFragment.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensFragment\n*L\n227#1:1520,4\n418#1:1525,7\n659#1:1532\n711#1:1533\n1103#1:1534\n1271#1:1535\n160#1:1536,3\n160#1:1540\n162#1:1541,3\n162#1:1545\n160#1:1539\n162#1:1544\n*E\n"})
public final class ARPlusLensFragment extends com.disney.wdpro.commons.f implements wk.a, com.disney.wdpro.support.permissions.s, ARPlusTutorialView.ARPlusTutorialListener, ARPlusUnlockView.ARPlusUnlockListener {
    public static final long DELAY_MILLISECONDS = 10000;

    @NotNull
    public static final String LENS = "Lens";
    public static final long MILLISECONDS = 500;

    @NotNull
    private static final String PERMISSION_DEFAULT_ID = "ARPlus";
    private static final long TUTORIAL_ANIM_DURATION = 800;

    @Inject
    public com.disney.wdpro.commons.utils.a appVersionUtils;
    private FrameLayout arPlusLensFrame;

    @Inject
    public PhotoPassBannerHelper bannerHelper;
    private ImageView closeIcon;
    private DisneyCarouselView disneyCarouselView;
    private al.t disneyLensCameraFragment;
    private ImageView exploreLensCTAIcon;
    private ViewGroup exploreLenses;
    private ImageView flashIcon;
    private View flashView;
    private boolean fromExplore;
    private ARPlusGateModalView gateModalView;
    private ViewStub gateModalViewStub;
    private ImageView gridIcon;
    private GridLinesView gridView;
    private ImageView helpIcon;
    private View infoDrawerBackground;
    private LensInfoDrawer lensInfoDrawer;

    @Nullable
    private Function0<Unit> onInfoDrawerAnimationFinished;
    public g.c<Intent> permissionActivityResult;

    @Inject
    public PhotoPassSecretConfig photoPassSecretConfig;
    private FrameLayout progressView;

    @Inject
    public RemoteConfiguration remoteConfiguration;

    @Nullable
    private yk.a selectedLens;

    @Inject
    public SharedPreferences sharedPref;
    private ImageView snapIcon;
    private ImageView switchCameraIcon;
    private ConstraintLayout toolsContainer;
    private ConstraintLayout tooltipBubble;
    private ARPlusTutorialView tutorialView;
    private View tutorialViewBg;
    private ViewStub tutorialViewStub;
    private ARPlusUnlockView unlockView;
    private ViewStub unlockViewStub;

    @Inject
    public UserInteractor userInteractor;

    @Nullable
    private ARPlusCameraScreenViewType viewCameraScreenType;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.s
        public final Object invoke() {
            return ARPlusLensFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: arPlusConsentViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy arPlusConsentViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.t
        public final Object invoke() {
            return ARPlusLensFragment.arPlusConsentViewModel_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private String permissionsID = PERMISSION_DEFAULT_ID;
    private boolean userNavigateToDefaultLens = true;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensFragment$Companion;", "", "<init>", "()V", "LENS", "", "MILLISECONDS", "", "DELAY_MILLISECONDS", "PERMISSION_DEFAULT_ID", "TUTORIAL_ANIM_DURATION", "newInstance", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensFragment;", "params", "Landroid/os/Bundle;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nARPlusLensFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusLensFragment.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1519:1\n1#2:1520\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ARPlusLensFragment newInstance(@NotNull Bundle params) {
            Intrinsics.checkNotNullParameter(params, "params");
            ARPlusLensFragment aRPlusLensFragment = new ARPlusLensFragment();
            aRPlusLensFragment.setArguments(params);
            return aRPlusLensFragment;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[ARPlusCameraScreenViewType.values().length];
            try {
                iArr[ARPlusCameraScreenViewType.CAROUSEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ARPlusCameraScreenViewType.SINGLE_LENS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ARPlusCameraScreenViewType.UNDEFINED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SnapButtonView.a.values().length];
            try {
                iArr2[SnapButtonView.a.SNAPSHOT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SnapButtonView.a.CONTINUOUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[LensSelectionAction.values().length];
            try {
                iArr3[LensSelectionAction.APPLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[LensSelectionAction.CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[LensSelectionAction.DISMISS.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[TutorialStatus.values().length];
            try {
                iArr4[TutorialStatus.TOGGLE_FLASH.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr4[TutorialStatus.HELP.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr4[TutorialStatus.CAMERA.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[TutorialStatus.LENSES.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[TutorialStatus.EXPLORE.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensFragment$setUpObservers$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C00511 extends FunctionReferenceImpl implements Function1<ARPlusLensNavigation, Unit> {
        C00511(Object obj) {
            super(1, obj, ARPlusLensFragment.class, "onNavigationEvent", "onNavigationEvent(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            invoke((ARPlusLensNavigation) obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(ARPlusLensNavigation aRPlusLensNavigation) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(aRPlusLensNavigation, "p0");
            ((ARPlusLensFragment) ((CallableReference) this).receiver).onNavigationEvent(aRPlusLensNavigation);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensFragment$setUpObservers$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<ARPlusLensInfoDrawerState, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, ARPlusLensFragment.class, "onLensInfoDrawerState", "onLensInfoDrawerState(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerState;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ARPlusLensInfoDrawerState) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(ARPlusLensInfoDrawerState aRPlusLensInfoDrawerState) {
            Intrinsics.checkNotNullParameter(aRPlusLensInfoDrawerState, "p0");
            ((ARPlusLensFragment) ((CallableReference) this).receiver).onLensInfoDrawerState(aRPlusLensInfoDrawerState);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensFragment$setUpObservers$3, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        AnonymousClass3(Object obj) {
            super(1, obj, ARPlusLensFragment.class, "onConsentApproval", "onConsentApproval(Z)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            ((ARPlusLensFragment) ((CallableReference) this).receiver).onConsentApproval(z);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensFragment$setUpObservers$4, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<ARPlusLoaderState, Unit> {
        AnonymousClass4(Object obj) {
            super(1, obj, ARPlusLensFragment.class, "onProgressState", "onProgressState(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLoaderState;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            invoke((ARPlusLoaderState) obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(ARPlusLoaderState aRPlusLoaderState) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(aRPlusLoaderState, "p0");
            ((ARPlusLensFragment) ((CallableReference) this).receiver).onProgressState(aRPlusLoaderState);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensFragment$setUpObservers$5, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1<ARPlusCameraScreenViewType, Unit> {
        AnonymousClass5(Object obj) {
            super(1, obj, ARPlusLensFragment.class, "setUpViewByState", "setUpViewByState(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusCameraScreenViewType;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            invoke((ARPlusCameraScreenViewType) obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(ARPlusCameraScreenViewType aRPlusCameraScreenViewType) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(aRPlusCameraScreenViewType, "p0");
            ((ARPlusLensFragment) ((CallableReference) this).receiver).setUpViewByState(aRPlusCameraScreenViewType);
        }
    }

    private final void applyLensEffect(yk.a disneyCarouselLens) {
        LensesComponent.Lens lensC = disneyCarouselLens.c();
        if (lensC != null) {
            lensC.getId();
        }
        LensesComponent.Lens lensC2 = disneyCarouselLens.c();
        DisneyCarouselView disneyCarouselView = null;
        if (lensC2 != null) {
            al.t tVar = this.disneyLensCameraFragment;
            if (tVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyLensCameraFragment");
                tVar = null;
            }
            tVar.r0(lensC2);
        }
        getViewModel().closeInfoDrawer();
        DisneyCarouselView disneyCarouselView2 = this.disneyCarouselView;
        if (disneyCarouselView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
        } else {
            disneyCarouselView = disneyCarouselView2;
        }
        disneyCarouselView.setInfoIconVisibility(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ARPlusConsentViewModel arPlusConsentViewModel_delegate$lambda$0(ARPlusLensFragment aRPlusLensFragment) {
        androidx.fragment.app.r rVarRequireActivity = aRPlusLensFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (ARPlusConsentViewModel) v1.f(rVarRequireActivity, aRPlusLensFragment.getViewModelFactory()).a(ARPlusConsentViewModel.class);
    }

    private final String buildLensUsageAnalytics(String overallLensStatus, String userLensStatus, String userStatusReason, String lensId) {
        return overallLensStatus + " ; " + userLensStatus + " ; " + userStatusReason + " ; " + lensId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void captureImage(Bitmap image) {
        getViewModel().getFileFromImage(image, getFileName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void captureVideo(File video) {
        getViewModel().navigateToPreview(video, getFileName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void checkAnimationFlash(SnapButtonView.a captureType) throws NoWhenBranchMatchedException {
        if (getViewModel().getLensConfiguration().g() == 1 && getViewModel().getLensConfiguration().c()) {
            int i = WhenMappings.$EnumSwitchMapping$1[captureType.ordinal()];
            if (i == 1) {
                startAnimationFlash();
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                endAnimationVideo();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkAnimationFlashVideo(SnapButtonView.a captureType) {
        if (captureType == SnapButtonView.a.CONTINUOUS && getViewModel().getLensConfiguration().g() == 1 && getViewModel().getLensConfiguration().c()) {
            startAnimationVideo();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit clearLens$lambda$0(ARPlusLensFragment aRPlusLensFragment) {
        aRPlusLensFragment.selectedLens = null;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit closingTutorial$lambda$0(View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        view.setEnabled(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit closingTutorial$lambda$1$0(View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        view.setEnabled(true);
        return Unit.INSTANCE;
    }

    private final void enableExploreCTAViews() {
        ViewGroup viewGroup = this.exploreLenses;
        DisneyCarouselView disneyCarouselView = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exploreLenses");
            viewGroup = null;
        }
        viewGroup.setEnabled(true);
        DisneyCarouselView disneyCarouselView2 = this.disneyCarouselView;
        if (disneyCarouselView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
        } else {
            disneyCarouselView = disneyCarouselView2;
        }
        disneyCarouselView.getExploreLensesIcon().setEnabled(true);
    }

    private final void endAnimationVideo() {
        Context context = getContext();
        if (context != null) {
            getAnimationFlash(context, R.color.pp_white_b3, android.R.color.transparent, new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.y
                public final Object invoke() {
                    return ARPlusLensFragment.endAnimationVideo$lambda$0$0(this.a);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit endAnimationVideo$lambda$0$0(ARPlusLensFragment aRPlusLensFragment) {
        View view = aRPlusLensFragment.flashView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flashView");
            view = null;
        }
        com.disney.wdpro.photopasscommons.ext.r.d(view, false, 0L, 3, (Object) null);
        return Unit.INSTANCE;
    }

    private final void executeLens(yk.a disneyCarouselLens) {
        String iconUri;
        yk.a aVar;
        if (disneyCarouselLens.a() && getViewModel().isLensUnlockable(disneyCarouselLens)) {
            getViewModel().closeInfoDrawer();
        }
        al.t tVar = null;
        if (disneyCarouselLens.a() && (aVar = this.selectedLens) != null && !aVar.a()) {
            LensInfoDrawer lensInfoDrawer = this.lensInfoDrawer;
            if (lensInfoDrawer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lensInfoDrawer");
                lensInfoDrawer = null;
            }
            if (lensInfoDrawer.isExpanded()) {
                getViewModel().closeInfoDrawer();
            }
        }
        DisneyCarouselView disneyCarouselView = this.disneyCarouselView;
        if (disneyCarouselView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView = null;
        }
        disneyCarouselView.setInfoIconVisibility(!disneyCarouselLens.a());
        clearLens();
        DisneyLens disneyLensB = disneyCarouselLens.b();
        if (disneyLensB != null) {
            DisneyCarouselView disneyCarouselView2 = this.disneyCarouselView;
            if (disneyCarouselView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                disneyCarouselView2 = null;
            }
            disneyCarouselView2.showMessage(disneyLensB.g().b());
            al.t tVar2 = this.disneyLensCameraFragment;
            if (tVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyLensCameraFragment");
            } else {
                tVar = tVar2;
            }
            tVar.L0(disneyLensB.a());
            setCameraIconContentDescription(disneyLensB.a());
        }
        LensesComponent.Lens lensC = disneyCarouselLens.c();
        if (lensC == null || (iconUri = lensC.getIconUri()) == null) {
            iconUri = "";
        }
        processLensValidation(disneyCarouselLens, iconUri);
        this.selectedLens = disneyCarouselLens;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fadeAwayView(final View view) {
        if (view.getVisibility() == 0) {
            view.animate().alpha(0.0f).withEndAction(new Runnable() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.b
                @Override // java.lang.Runnable
                public final void run() {
                    view.setVisibility(8);
                }
            }).setDuration(1000L);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void findAndSelectLens() throws NoWhenBranchMatchedException {
        yk.a aVarFindDisneyCarouselLensInLists;
        if (StringsKt.isBlank(getViewModel().getLensId())) {
            return;
        }
        DisneyCarouselView disneyCarouselView = null;
        if (getViewModel().getScreenState().getValue() != ARPlusCameraScreenViewType.CAROUSEL) {
            if (getViewModel().getScreenState().getValue() != ARPlusCameraScreenViewType.SINGLE_LENS || (aVarFindDisneyCarouselLensInLists = getViewModel().findDisneyCarouselLensInLists()) == null) {
                return;
            }
            DisneyCarouselView disneyCarouselView2 = this.disneyCarouselView;
            if (disneyCarouselView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            } else {
                disneyCarouselView = disneyCarouselView2;
            }
            disneyCarouselView.updateLenses(CollectionsKt.mutableListOf(new yk.a[]{aVarFindDisneyCarouselLensInLists}));
            selectLens(aVarFindDisneyCarouselLensInLists);
            return;
        }
        Iterator<yk.a> it = getViewModel().getFilteredDisneyLenses().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            LensesComponent.Lens lensC = it.next().c();
            if (Intrinsics.areEqual(lensC != null ? lensC.getId() : null, getViewModel().getLensId())) {
                break;
            } else {
                i++;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() <= -1) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            DisneyCarouselView disneyCarouselView3 = this.disneyCarouselView;
            if (disneyCarouselView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                disneyCarouselView3 = null;
            }
            if (disneyCarouselView3.currentIndexItem() == iIntValue) {
                getViewModel().clickTip();
            } else {
                DisneyCarouselView disneyCarouselView4 = this.disneyCarouselView;
                if (disneyCarouselView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                    disneyCarouselView4 = null;
                }
                disneyCarouselView4.currentIndexItem(iIntValue);
            }
        }
        DisneyCarouselView disneyCarouselView5 = this.disneyCarouselView;
        if (disneyCarouselView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
        } else {
            disneyCarouselView = disneyCarouselView5;
        }
        disneyCarouselView.updateAnimateCarousel(false);
    }

    private final void flipFlashIcon() {
        int i = getViewModel().getLensConfiguration().g() == 1 ? R.drawable.ic_flash_component_enable : R.drawable.ic_flash_component_disable;
        ImageView imageView = this.flashIcon;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flashIcon");
            imageView = null;
        }
        imageView.setImageResource(i);
    }

    private final void gateModalValidation(yk.a disneyLens, String errorMessage, String genericLensIconUri) {
        String strB;
        showGateModal();
        ARPlusGateModalView aRPlusGateModalView = null;
        if (!StringsKt.isBlank(genericLensIconUri)) {
            ARPlusGateModalView aRPlusGateModalView2 = this.gateModalView;
            if (aRPlusGateModalView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gateModalView");
            } else {
                aRPlusGateModalView = aRPlusGateModalView2;
            }
            aRPlusGateModalView.updateGateModalUI(genericLensIconUri, errorMessage);
            return;
        }
        DisneyLens disneyLensB = disneyLens.b();
        if (disneyLensB == null || (strB = disneyLensB.b()) == null) {
            strB = "";
        }
        ARPlusGateModalView aRPlusGateModalView3 = this.gateModalView;
        if (aRPlusGateModalView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gateModalView");
        } else {
            aRPlusGateModalView = aRPlusGateModalView3;
        }
        aRPlusGateModalView.updateGateModalUI(strB, errorMessage);
    }

    static /* synthetic */ void gateModalValidation$default(ARPlusLensFragment aRPlusLensFragment, yk.a aVar, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        aRPlusLensFragment.gateModalValidation(aVar, str, str2);
    }

    private final ValueAnimator getAnimationFlash(Context context, int startColor, int endColor, final Function0<Unit> callback) {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(androidx.core.content.a.getColor(context, startColor)), Integer.valueOf(androidx.core.content.a.getColor(context, endColor)));
        valueAnimatorOfObject.setDuration(500L);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.r
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ARPlusLensFragment.getAnimationFlash$lambda$1$0(this.a, valueAnimator);
            }
        });
        valueAnimatorOfObject.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensFragment$getAnimationFlash$2$2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation, boolean isReverse) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation, isReverse);
                callback.invoke();
            }
        });
        return valueAnimatorOfObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ ValueAnimator getAnimationFlash$default(ARPlusLensFragment aRPlusLensFragment, Context context, int i, int i2, Function0 function0, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            function0 = new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.m
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        return aRPlusLensFragment.getAnimationFlash(context, i, i2, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAnimationFlash$lambda$1$0(ARPlusLensFragment aRPlusLensFragment, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "animator");
        View view = aRPlusLensFragment.flashView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flashView");
            view = null;
        }
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        view.setBackgroundColor(((Integer) animatedValue).intValue());
    }

    private final ARPlusConsentViewModel getArPlusConsentViewModel() {
        return (ARPlusConsentViewModel) this.arPlusConsentViewModel.getValue();
    }

    private final String getFileName() {
        DisneyCarouselView disneyCarouselView = this.disneyCarouselView;
        if (disneyCarouselView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView = null;
        }
        if (disneyCarouselView.currentIndexItem() != 0) {
            return getLensName();
        }
        getViewModel().setLensId("");
        return PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.ar_plus_disney_lenses_default));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0022 A[PHI: r0
  0x0022: PHI (r0v10 java.lang.String) = (r0v4 java.lang.String), (r0v14 java.lang.String) binds: [B:24:0x003e, B:14:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0024  */
    private final String getLensName() {
        ARPlusLensInfoDrawerUI selectedLens;
        CBText titleCBText;
        String text;
        DisneyLens disneyLensB;
        ARPlusText aRPlusTextG;
        yk.a aVar = this.selectedLens;
        String str = null;
        if (aVar == null || (disneyLensB = aVar.b()) == null || (aRPlusTextG = disneyLensB.g()) == null || (text = aRPlusTextG.b()) == null) {
            selectedLens = getViewModel().getSelectedLens();
            if (selectedLens != null && (titleCBText = selectedLens.getTitleCBText()) != null && (text = titleCBText.getText()) != null && !StringsKt.isBlank(text)) {
                str = text;
            }
        } else {
            if (StringsKt.isBlank(text)) {
                text = null;
            }
            if (text == null) {
                selectedLens = getViewModel().getSelectedLens();
                if (selectedLens != null) {
                    str = text;
                }
            } else {
                str = text;
            }
        }
        if (str != null) {
            LocalDateTime localDateTimeNow = LocalDateTime.now();
            Intrinsics.checkNotNullExpressionValue(localDateTimeNow, "now(...)");
            String strAsPhotoPassGlueTextFormatted = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(getString(R.string.ar_plus_disney_lenses_filename), str, com.disney.wdpro.photopasscommons.ext.p.a(localDateTimeNow));
            if (strAsPhotoPassGlueTextFormatted != null) {
                return strAsPhotoPassGlueTextFormatted;
            }
        }
        return PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.ar_plus_disney_lenses_default));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ARPlusLensViewModel getViewModel() {
        return (ARPlusLensViewModel) this.viewModel.getValue();
    }

    private final void hideSnapIcon() {
        ImageView imageView = this.snapIcon;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snapIcon");
            imageView = null;
        }
        if (imageView.getVisibility() == 0) {
            ImageView imageView3 = this.snapIcon;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("snapIcon");
            } else {
                imageView2 = imageView3;
            }
            imageView2.clearAnimation();
            imageView2.setVisibility(8);
        }
    }

    private final void initCamera() {
        this.disneyLensCameraFragment = al.t.q.a(getViewModel().getLensConfiguration(), this);
        androidx.fragment.app.n0 n0VarR = getChildFragmentManager().r();
        FrameLayout frameLayout = this.arPlusLensFrame;
        Fragment fragment = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arPlusLensFrame");
            frameLayout = null;
        }
        int id = frameLayout.getId();
        Fragment fragment2 = this.disneyLensCameraFragment;
        if (fragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyLensCameraFragment");
        } else {
            fragment = fragment2;
        }
        n0VarR.v(id, fragment);
        n0VarR.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onConsentApproval(boolean isConsentApproved) {
        getViewModel().updateBipaConsentAndInitializeCamera(isConsentApproved);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLensInfoDrawerState(ARPlusLensInfoDrawerState state) {
        DisneyLens disneyLensB;
        DisneyLens disneyLensB2;
        DisneyLens disneyLensB3;
        LensInfoDrawer lensInfoDrawer = null;
        DisneyCarouselView disneyCarouselView = null;
        if (state instanceof ShowUnderAgeView) {
            LensInfoDrawer lensInfoDrawer2 = this.lensInfoDrawer;
            if (lensInfoDrawer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lensInfoDrawer");
                lensInfoDrawer2 = null;
            }
            ShowUnderAgeView showUnderAgeView = (ShowUnderAgeView) state;
            String title = showUnderAgeView.getTitle();
            lensInfoDrawer2.showUnderAgeView(title != null ? title : "", showUnderAgeView.getAffiliationTag());
        } else if (state instanceof ShowConsentRequiredView) {
            if (!isAdded() || getParentFragmentManager().o0(ARPlusLensActivity.CONSENT_TAG) != null) {
                return;
            }
            yk.a aVar = this.selectedLens;
            sendAnalyticsArPlus$default(this, buildLensUsageAnalytics(AnalyticsTrackActions.AR_PLUS_LENS_ANALYTICS_GATED, AnalyticsTrackActions.AR_PLUS_LENS_ANALYTICS_GATED, AnalyticsTrackActions.AR_PLUS_LENS_ANALYTICS_CONSENT, (aVar == null || (disneyLensB3 = aVar.b()) == null) ? null : disneyLensB3.c()), null, 2, null);
            LensInfoDrawer lensInfoDrawer3 = this.lensInfoDrawer;
            if (lensInfoDrawer3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lensInfoDrawer");
                lensInfoDrawer3 = null;
            }
            String title2 = ((ShowConsentRequiredView) state).getTitle();
            lensInfoDrawer3.showGiveConsentView(title2 != null ? title2 : "");
        } else if (state instanceof ShowLensDescriptionView) {
            LensInfoDrawer lensInfoDrawer4 = this.lensInfoDrawer;
            if (lensInfoDrawer4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lensInfoDrawer");
                lensInfoDrawer4 = null;
            }
            ShowLensDescriptionView showLensDescriptionView = (ShowLensDescriptionView) state;
            lensInfoDrawer4.showLensInfoView(showLensDescriptionView.getData(), false, true, shouldShowGateRestriction(showLensDescriptionView.getData()));
        } else if (state instanceof ShowGeoLocatedLensRestrictionView) {
            ShowGeoLocatedLensRestrictionView showGeoLocatedLensRestrictionView = (ShowGeoLocatedLensRestrictionView) state;
            sendAnalyticsArPlus$default(this, buildLensUsageAnalytics(AnalyticsTrackActions.AR_PLUS_LENS_ANALYTICS_GATED, AnalyticsTrackActions.AR_PLUS_LENS_ANALYTICS_GATED, AnalyticsTrackActions.AR_PLUS_LENS_ANALYTICS_LOCATION, showGeoLocatedLensRestrictionView.getData().getLensId()), null, 2, null);
            LensInfoDrawer lensInfoDrawer5 = this.lensInfoDrawer;
            if (lensInfoDrawer5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lensInfoDrawer");
                lensInfoDrawer5 = null;
            }
            lensInfoDrawer5.showLensInfoView(showGeoLocatedLensRestrictionView.getData(), true, false, shouldShowGateRestriction(showGeoLocatedLensRestrictionView.getData()));
        } else if (state instanceof ShowBipaJurisdictionRestrictionView) {
            yk.a aVar2 = this.selectedLens;
            sendAnalyticsArPlus$default(this, buildLensUsageAnalytics(AnalyticsTrackActions.AR_PLUS_LENS_ANALYTICS_GATED, AnalyticsTrackActions.AR_PLUS_LENS_ANALYTICS_GATED, AnalyticsTrackActions.AR_PLUS_LENS_ANALYTICS_BIPA, (aVar2 == null || (disneyLensB2 = aVar2.b()) == null) ? null : disneyLensB2.c()), null, 2, null);
            LensInfoDrawer lensInfoDrawer6 = this.lensInfoDrawer;
            if (lensInfoDrawer6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lensInfoDrawer");
                lensInfoDrawer6 = null;
            }
            ShowBipaJurisdictionRestrictionView showBipaJurisdictionRestrictionView = (ShowBipaJurisdictionRestrictionView) state;
            String title3 = showBipaJurisdictionRestrictionView.getTitle();
            if (title3 == null) {
                title3 = "";
            }
            String description = showBipaJurisdictionRestrictionView.getDescription();
            lensInfoDrawer6.showBipaJurisdictionRestrictionView(title3, description != null ? description : "", showBipaJurisdictionRestrictionView.getImage());
        } else if (state instanceof ShowGateRestrictionView) {
            ShowGateRestrictionView showGateRestrictionView = (ShowGateRestrictionView) state;
            sendAnalyticsArPlus$default(this, buildLensUsageAnalytics(AnalyticsTrackActions.AR_PLUS_LENS_ANALYTICS_GATED, AnalyticsTrackActions.AR_PLUS_LENS_ANALYTICS_GATED, AnalyticsTrackActions.AR_PLUS_LENS_ANALYTICS_GENIE, showGateRestrictionView.getData().getLensId()), null, 2, null);
            LensInfoDrawer lensInfoDrawer7 = this.lensInfoDrawer;
            if (lensInfoDrawer7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lensInfoDrawer");
                lensInfoDrawer7 = null;
            }
            lensInfoDrawer7.showLensInfoView(showGateRestrictionView.getData(), true, false, shouldShowGateRestriction(showGateRestrictionView.getData()));
        } else if (state instanceof HideInfoDrawerView) {
            yk.a aVar3 = this.selectedLens;
            sendAnalyticsArPlus$default(this, buildLensUsageAnalytics(AnalyticsTrackActions.AR_PLUS_LENS_ANALYTICS_GATED, AnalyticsTrackActions.AR_PLUS_LENS_ANALYTICS_UNGATED, AnalyticsTrackActions.AR_PLUS_LENS_ANALYTICS_GENIE, (aVar3 == null || (disneyLensB = aVar3.b()) == null) ? null : disneyLensB.c()), null, 2, null);
            LensInfoDrawer lensInfoDrawer8 = this.lensInfoDrawer;
            if (lensInfoDrawer8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lensInfoDrawer");
            } else {
                lensInfoDrawer = lensInfoDrawer8;
            }
            lensInfoDrawer.dismiss();
            return;
        }
        DisneyCarouselView disneyCarouselView2 = this.disneyCarouselView;
        if (disneyCarouselView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
        } else {
            disneyCarouselView = disneyCarouselView2;
        }
        disneyCarouselView.post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.o
            @Override // java.lang.Runnable
            public final void run() {
                ARPlusLensFragment.onLensInfoDrawerState$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onLensInfoDrawerState$lambda$0(ARPlusLensFragment aRPlusLensFragment) {
        View view;
        DisneyCarouselView disneyCarouselView = aRPlusLensFragment.disneyCarouselView;
        if (disneyCarouselView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView = null;
        }
        disneyCarouselView.setInfoIconVisibility(false);
        LensInfoDrawer lensInfoDrawer = aRPlusLensFragment.lensInfoDrawer;
        if (lensInfoDrawer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lensInfoDrawer");
            lensInfoDrawer = null;
        }
        lensInfoDrawer.show(aRPlusLensFragment.onInfoDrawerAnimationFinished);
        View view2 = aRPlusLensFragment.infoDrawerBackground;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoDrawerBackground");
            view = null;
        } else {
            view = view2;
        }
        com.disney.wdpro.photopasscommons.ext.r.g(view, false, 0L, 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onNavigationEvent(final ARPlusLensNavigation navigation) throws NoWhenBranchMatchedException {
        View view;
        if (navigation instanceof ARPlusLensNavigation.ShowErrorBanner) {
            showErrorBanner();
            return;
        }
        ConstraintLayout constraintLayout = null;
        if (navigation instanceof ARPlusLensNavigation.ShowTooltipBubble) {
            ConstraintLayout constraintLayout2 = this.tooltipBubble;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tooltipBubble");
            } else {
                constraintLayout = constraintLayout2;
            }
            setTooltipBubbleVisibility(constraintLayout);
            return;
        }
        if (navigation instanceof ARPlusLensNavigation.NavigateToDefaultLens) {
            this.userNavigateToDefaultLens = true;
            ConstraintLayout constraintLayout3 = this.disneyCarouselView;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            } else {
                constraintLayout = constraintLayout3;
            }
            constraintLayout.selectDefaultLens();
            return;
        }
        if (navigation instanceof ARPlusLensNavigation.ApplyLens) {
            ARPlusLensNavigation.ApplyLens applyLens = (ARPlusLensNavigation.ApplyLens) navigation;
            LensesComponent.Lens lensC = applyLens.getDisneyCarouselLens().c();
            sendAnalyticsLensSelected(lensC != null ? lensC.getId() : null);
            applyLensEffect(applyLens.getDisneyCarouselLens());
            return;
        }
        if (navigation instanceof ARPlusLensNavigation.NavigateToLensInfoDrawer) {
            onLensInfoDrawerState(((ARPlusLensNavigation.NavigateToLensInfoDrawer) navigation).getUiInfoDrawerState());
            return;
        }
        if (navigation instanceof ARPlusLensNavigation.RestartLens) {
            DisneyLens disneyLensB = ((ARPlusLensNavigation.RestartLens) navigation).getDisneyCarouselLens().b();
            if (disneyLensB != null) {
                sendAnalyticsTipsLens(disneyLensB.c());
            }
            ConstraintLayout constraintLayout4 = this.disneyLensCameraFragment;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyLensCameraFragment");
            } else {
                constraintLayout = constraintLayout4;
            }
            constraintLayout.t0(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.v
                public final Object invoke() {
                    return ARPlusLensFragment.onNavigationEvent$lambda$1(this.a, navigation);
                }
            });
            return;
        }
        if (navigation instanceof ARPlusLensNavigation.UpdateLensItemsCarousel) {
            ConstraintLayout constraintLayout5 = this.disneyLensCameraFragment;
            if (constraintLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyLensCameraFragment");
            } else {
                constraintLayout = constraintLayout5;
            }
            constraintLayout.d1(((ARPlusLensNavigation.UpdateLensItemsCarousel) navigation).getItems());
            return;
        }
        if (navigation instanceof ARPlusLensNavigation.FindAndSelectLens) {
            findAndSelectLens();
            return;
        }
        if (navigation instanceof ARPlusLensNavigation.UnlockModalValidation) {
            unlockModalValidation(((ARPlusLensNavigation.UnlockModalValidation) navigation).getDisneyCarouselLens());
            return;
        }
        if (navigation instanceof ARPlusLensNavigation.GateModalValidation) {
            ARPlusLensNavigation.GateModalValidation gateModalValidation = (ARPlusLensNavigation.GateModalValidation) navigation;
            gateModalValidation(gateModalValidation.getDisneyCarouselLens(), gateModalValidation.getErrorMessage(), gateModalValidation.getGenericLensIconUri());
            return;
        }
        if (navigation instanceof ARPlusLensNavigation.NavigateToTutorial) {
            showTutorial();
            return;
        }
        if (navigation instanceof ARPlusLensNavigation.NavigateToBack) {
            ConstraintLayout constraintLayout6 = this.tutorialView;
            if (constraintLayout6 != null) {
                if (constraintLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tutorialView");
                    constraintLayout6 = null;
                }
                if (constraintLayout6.getVisibility() == 0) {
                    ARPlusTutorialView aRPlusTutorialView = this.tutorialView;
                    if (aRPlusTutorialView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tutorialView");
                        aRPlusTutorialView = null;
                    }
                    aRPlusTutorialView.closeTutorial();
                    View view2 = this.tutorialViewBg;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tutorialViewBg");
                        view = null;
                    } else {
                        view = view2;
                    }
                    com.disney.wdpro.photopasscommons.ext.r.d(view, false, 0L, 3, (Object) null);
                    return;
                }
            }
            androidx.fragment.app.r activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onNavigationEvent$lambda$1(final ARPlusLensFragment aRPlusLensFragment, final ARPlusLensNavigation aRPlusLensNavigation) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.a0
            @Override // java.lang.Runnable
            public final void run() {
                ARPlusLensFragment.onNavigationEvent$lambda$1$0(this.a, aRPlusLensNavigation);
            }
        }, 500L);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onNavigationEvent$lambda$1$0(ARPlusLensFragment aRPlusLensFragment, ARPlusLensNavigation aRPlusLensNavigation) {
        aRPlusLensFragment.applyLensEffect(((ARPlusLensNavigation.RestartLens) aRPlusLensNavigation).getDisneyCarouselLens());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onProgressState(ARPlusLoaderState loaderState) throws NoWhenBranchMatchedException {
        FrameLayout frameLayout;
        if (!Intrinsics.areEqual(loaderState, ARPlusLoaderState.HideLoader.INSTANCE)) {
            if (!(loaderState instanceof ARPlusLoaderState.ShowLoader)) {
                throw new NoWhenBranchMatchedException();
            }
            showLoader(((ARPlusLoaderState.ShowLoader) loaderState).getShowWithBackground());
            return;
        }
        FrameLayout frameLayout2 = this.progressView;
        DisneyCarouselView disneyCarouselView = null;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            frameLayout = null;
        } else {
            frameLayout = frameLayout2;
        }
        com.disney.wdpro.photopasscommons.ext.r.d(frameLayout, false, 0L, 3, (Object) null);
        ConstraintLayout constraintLayout = this.tutorialView;
        if (constraintLayout != null) {
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tutorialView");
                constraintLayout = null;
            }
            if (constraintLayout.getVisibility() == 0) {
                return;
            }
        }
        DisneyCarouselView disneyCarouselView2 = this.disneyCarouselView;
        if (disneyCarouselView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
        } else {
            disneyCarouselView = disneyCarouselView2;
        }
        disneyCarouselView.setCarouselEnabled(true);
    }

    private final void processLensValidation(yk.a disneyCarouselLens, String iconUri) {
        String strC;
        DisneyLens disneyLensB = disneyCarouselLens.b();
        if (disneyLensB == null || (strC = disneyLensB.c()) == null || !(!StringsKt.isBlank(strC)) || StringsKt.isBlank(iconUri)) {
            return;
        }
        LensInfoDrawer lensInfoDrawer = this.lensInfoDrawer;
        View view = null;
        if (lensInfoDrawer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lensInfoDrawer");
            lensInfoDrawer = null;
        }
        lensInfoDrawer.dismiss();
        hideSnapIcon();
        this.userNavigateToDefaultLens = false;
        ARPlusLensViewModel.validateLens$default(getViewModel(), disneyCarouselLens, iconUri, false, false, false, 28, null);
        View view2 = this.tooltipBubble;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tooltipBubble");
        } else {
            view = view2;
        }
        fadeAwayView(view);
    }

    private final void removeUnlockedLenses() {
        if (PhotoPassExtensionsUtils.isARPlusUnlockEnabled(getPhotoPassSecretConfig(), getRemoteConfiguration(), getAppVersionUtils())) {
            getViewModel().resetUnlockedLens();
        }
    }

    private final void sendAnalytics(CBAnalytics analytics, String state) {
        com.disney.wdpro.analytics.m mVarD = new com.disney.wdpro.analytics.m.a(analytics.getAction()).a(analytics.getData()).d();
        ((com.disney.wdpro.commons.f) this).analyticsHelper.l(mVarD);
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d(state, ARPlusLensFragment.class.getSimpleName(), mVarD.b());
    }

    static /* synthetic */ void sendAnalytics$default(ARPlusLensFragment aRPlusLensFragment, CBAnalytics cBAnalytics, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = AnalyticsTrackActions.STATE_AR_PLUS_LAL_CAMERA_LENS;
        }
        aRPlusLensFragment.sendAnalytics(cBAnalytics, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendAnalyticsArPlus(String action, String state) {
        sendAnalytics(new CBAnalytics(action, MapsKt.mapOf(TuplesKt.to("link.category", "PhotoPassARplusCamera"))), state);
    }

    static /* synthetic */ void sendAnalyticsArPlus$default(ARPlusLensFragment aRPlusLensFragment, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = AnalyticsTrackActions.STATE_AR_PLUS_LAL_CAMERA;
        }
        aRPlusLensFragment.sendAnalyticsArPlus(str, str2);
    }

    private final void sendAnalyticsExploreLensesCarousel() {
        CBAnalytics analytics;
        CBExploreCta exploreCTACarousel = getViewModel().getExploreContent().getExploreCTACarousel();
        if (exploreCTACarousel == null || (analytics = exploreCTACarousel.getAnalytics()) == null) {
            return;
        }
        sendAnalytics$default(this, analytics, null, 2, null);
    }

    private final void sendAnalyticsExploreLensesFooter() {
        CBAnalytics analytics;
        CBExploreCta exploreCTAFooter = getViewModel().getExploreContent().getExploreCTAFooter();
        if (exploreCTAFooter == null || (analytics = exploreCTAFooter.getAnalytics()) == null) {
            return;
        }
        sendAnalytics$default(this, analytics, null, 2, null);
    }

    private final void sendAnalyticsInfoDrawer(String state, String action) {
        if (action != null) {
            com.disney.wdpro.analytics.m mVarD = new com.disney.wdpro.analytics.m.a(action).c("link.category", "PhotoPassARplusCamera").d();
            ((com.disney.wdpro.commons.f) this).analyticsHelper.l(mVarD);
            ((com.disney.wdpro.commons.f) this).analyticsHelper.d(state, ARPlusLensFragment.class.getSimpleName(), mVarD.b());
        }
    }

    static /* synthetic */ void sendAnalyticsInfoDrawer$default(ARPlusLensFragment aRPlusLensFragment, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        aRPlusLensFragment.sendAnalyticsInfoDrawer(str, str2);
    }

    private final void sendAnalyticsLensSelected(String lensId) {
        if (getViewModel().getScreenState().getValue() == ARPlusCameraScreenViewType.SINGLE_LENS) {
            sendAnalyticsArPlus("AR+_SingleSelectLensID_" + lensId, AnalyticsTrackActions.STATE_AR_PLUS_CAMERA_SINGLE_LENS);
            return;
        }
        sendAnalyticsArPlus("AR+_SelectLensID_" + lensId, AnalyticsTrackActions.STATE_AR_PLUS_LAL_CAMERA_LENS);
    }

    private final void sendAnalyticsTipsLens(String lensId) {
        Object next;
        CBInfoDrawer infoDrawer;
        CBCta tipsCTA;
        CBAnalytics analytics;
        Iterator<T> it = getViewModel().getLensAnalytics().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((CBLens) next).getLensId(), lensId));
        CBLens cBLens = (CBLens) next;
        if (cBLens == null || (infoDrawer = cBLens.getInfoDrawer()) == null || (tipsCTA = infoDrawer.getTipsCTA()) == null || (analytics = tipsCTA.getAnalytics()) == null) {
            return;
        }
        sendAnalytics$default(this, analytics, null, 2, null);
    }

    private final void setCameraIconContentDescription(boolean cameraFacingFront) {
        String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(cameraFacingFront ? R.string.ar_plus_lens_back_camera : R.string.ar_plus_lens_front_camera));
        ImageView imageView = this.switchCameraIcon;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchCameraIcon");
            imageView = null;
        }
        String str = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.ar_plus_lens_switch_camera)), Arrays.copyOf(new Object[]{strAsPhotoPassGlueText}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        imageView.setContentDescription(str);
    }

    private final void setToolTipBubbleAtCentrePosition(final ConstraintLayout bubble) {
        DisneyCarouselView disneyCarouselView = this.disneyCarouselView;
        if (disneyCarouselView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView = null;
        }
        final DisneyCarouselItem lensView = disneyCarouselView.getLensView(1);
        if (lensView != null) {
            bubble.post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.x
                @Override // java.lang.Runnable
                public final void run() {
                    ARPlusLensFragment.setToolTipBubbleAtCentrePosition$lambda$0$0(lensView, bubble);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void setToolTipBubbleAtCentrePosition$lambda$0$0(DisneyCarouselItem disneyCarouselItem, ConstraintLayout constraintLayout) {
        constraintLayout.setX((((disneyCarouselItem.getRight() - disneyCarouselItem.getX()) / 2) + disneyCarouselItem.getX()) - (constraintLayout.getWidth() / 2));
    }

    private final void setTooltipBubbleVisibility(final ConstraintLayout bubble) {
        if (getActivity() != null) {
            SharedPreferences.Editor editorEdit = getSharedPref().edit();
            if (getSharedPref().getBoolean(PhotoPassExtensionsUtils.SHOWN_TOOLTIP_BUBBLE, false)) {
                return;
            }
            com.disney.wdpro.photopasscommons.ext.r.g(bubble, false, 0L, 3, (Object) null);
            setToolTipBubbleAtCentrePosition(bubble);
            bubble.postDelayed(new Runnable() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.w
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.fadeAwayView(bubble);
                }
            }, 10000L);
            editorEdit.putBoolean(PhotoPassExtensionsUtils.SHOWN_TOOLTIP_BUBBLE, true).apply();
        }
    }

    private final void setTutorialSeen() {
        SharedPreferences.Editor editorEdit = getSharedPref().edit();
        editorEdit.putBoolean(PhotoPassExtensionsUtils.ARPLUS_TUTORIAL_SEEN, true);
        editorEdit.apply();
    }

    private final void setUpAccessibility() {
        CBText title;
        DisneyLensConfiguration lensConfiguration = getViewModel().getLensConfiguration();
        ImageView imageView = this.closeIcon;
        ViewGroup viewGroup = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeIcon");
            imageView = null;
        }
        imageView.setContentDescription(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.ar_plus_lens_close_camera)));
        ImageView imageView2 = this.helpIcon;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helpIcon");
            imageView2 = null;
        }
        imageView2.setContentDescription(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.ar_plus_lens_tutorial)));
        ImageView imageView3 = this.flashIcon;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flashIcon");
            imageView3 = null;
        }
        imageView3.setContentDescription(lensConfiguration.g() == 2 ? PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.ar_plus_lens_enable_flash)) : PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.ar_plus_lens_disable_flash)));
        setCameraIconContentDescription(lensConfiguration.c());
        ImageView imageView4 = this.gridIcon;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridIcon");
            imageView4 = null;
        }
        GridLinesView gridLinesView = this.gridView;
        if (gridLinesView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridView");
            gridLinesView = null;
        }
        imageView4.setContentDescription(gridLinesView.getVisibility() == 0 ? PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.ar_plus_lens_disable_grid)) : PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.ar_plus_lens_enable_grid)));
        final CBExploreContent exploreContent = getViewModel().getExploreContent();
        ViewGroup viewGroup2 = this.exploreLenses;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exploreLenses");
            viewGroup2 = null;
        }
        CBExploreCta exploreCTAFooter = exploreContent.getExploreCTAFooter();
        viewGroup2.setContentDescription((exploreCTAFooter == null || (title = exploreCTAFooter.getTitle()) == null) ? null : title.getAccessibility());
        ViewGroup viewGroup3 = this.exploreLenses;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exploreLenses");
        } else {
            viewGroup = viewGroup3;
        }
        ViewKt.setAccessibilityRoleDescription(viewGroup, Button.class);
        getViewModel().getScreenState().observe(getViewLifecycleOwner(), new ARPlusLensFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.n
            public final Object invoke(Object obj) {
                return ARPlusLensFragment.setUpAccessibility$lambda$1$0(exploreContent, this, (ARPlusCameraScreenViewType) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:23:0x0055  */
    public static final Unit setUpAccessibility$lambda$1$0(CBExploreContent cBExploreContent, ARPlusLensFragment aRPlusLensFragment, ARPlusCameraScreenViewType aRPlusCameraScreenViewType) throws NoWhenBranchMatchedException {
        CBExploreCta exploreCTACarousel;
        String accessibility;
        CBMedia icon;
        int i = aRPlusCameraScreenViewType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[aRPlusCameraScreenViewType.ordinal()];
        DisneyCarouselView disneyCarouselView = null;
        if (i == -1 || i == 1) {
            exploreCTACarousel = cBExploreContent.getExploreCTACarousel();
            if (exploreCTACarousel != null || (icon = exploreCTACarousel.getIcon()) == null) {
                accessibility = null;
            } else {
                accessibility = icon.getAccessibility();
            }
        } else if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            exploreCTACarousel = cBExploreContent.getExploreCTACarousel();
            if (exploreCTACarousel != null) {
                accessibility = null;
            } else {
                accessibility = null;
            }
        } else {
            accessibility = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(aRPlusLensFragment.getString(R.string.ar_plus_lens_single_explore_button_accessibility)) + PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(aRPlusLensFragment.getString(R.string.accessibility_button_suffix));
        }
        DisneyCarouselView disneyCarouselView2 = aRPlusLensFragment.disneyCarouselView;
        if (disneyCarouselView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
        } else {
            disneyCarouselView = disneyCarouselView2;
        }
        disneyCarouselView.setUpAccessibilityForExploreCTA(accessibility);
        return Unit.INSTANCE;
    }

    private final void setUpCaptureListener() {
        DisneyCarouselView disneyCarouselView = this.disneyCarouselView;
        if (disneyCarouselView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView = null;
        }
        disneyCarouselView.setCaptureListener(new SnapButtonView.b() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensFragment.setUpCaptureListener.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public void onEnd(SnapButtonView.a captureType) throws NoWhenBranchMatchedException {
                Intrinsics.checkNotNullParameter(captureType, "captureType");
                ARPlusLensFragment.this.checkAnimationFlash(captureType);
                al.t tVar = ARPlusLensFragment.this.disneyLensCameraFragment;
                if (tVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("disneyLensCameraFragment");
                    tVar = null;
                }
                tVar.a1(captureType, new ARPlusLensFragment$setUpCaptureListener$1$onEnd$1(ARPlusLensFragment.this));
            }

            public void onStart(SnapButtonView.a captureType) {
                Intrinsics.checkNotNullParameter(captureType, "captureType");
                ARPlusLensFragment.this.sendAnalyticsArPlus(AnalyticsTrackActions.TRACK_TUTORIAL_SHUTTER, AnalyticsTrackActions.STATE_AR_PLUS_LAL_CAMERA_LENS);
                ARPlusLensFragment.this.checkAnimationFlashVideo(captureType);
                al.t tVar = ARPlusLensFragment.this.disneyLensCameraFragment;
                if (tVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("disneyLensCameraFragment");
                    tVar = null;
                }
                tVar.X0(captureType, zk.a.ON, new ARPlusLensFragment$setUpCaptureListener$1$onStart$1(ARPlusLensFragment.this));
            }
        });
    }

    private final void setUpExploreCTAIcons() {
        CBMedia icon;
        String src;
        ImageView imageView;
        DisneyCarouselView disneyCarouselView = null;
        if (!PhotoPassExtensionsUtils.isARPlusExploreEnabled(getPhotoPassSecretConfig(), getRemoteConfiguration(), getAppVersionUtils())) {
            ViewGroup viewGroup = this.exploreLenses;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreLenses");
                viewGroup = null;
            }
            viewGroup.setVisibility(8);
            DisneyCarouselView disneyCarouselView2 = this.disneyCarouselView;
            if (disneyCarouselView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            } else {
                disneyCarouselView = disneyCarouselView2;
            }
            disneyCarouselView.showExploreLensesCTA(false);
            return;
        }
        CBExploreCta exploreCTAFooter = getViewModel().getExploreContent().getExploreCTAFooter();
        if (exploreCTAFooter != null && (icon = exploreCTAFooter.getIcon()) != null && (src = icon.getSrc()) != null) {
            ViewGroup viewGroup2 = this.exploreLenses;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreLenses");
                viewGroup2 = null;
            }
            View viewFindViewById = viewGroup2.findViewById(R.id.ar_plus_explore_lenses_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ImageView imageView2 = (ImageView) viewFindViewById;
            this.exploreLensCTAIcon = imageView2;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreLensCTAIcon");
                imageView = null;
            } else {
                imageView = imageView2;
            }
            com.disney.wdpro.photopasscommons.ext.j.b(imageView, src, 0, 0, 6, (Object) null);
        }
        enableExploreCTAViews();
    }

    private final void setUpListeners() {
        ImageView imageView = this.closeIcon;
        DisneyCarouselView disneyCarouselView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeIcon");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ARPlusLensFragment.setUpListeners$lambda$0(this.a, view);
            }
        });
        ImageView imageView2 = this.switchCameraIcon;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchCameraIcon");
            imageView2 = null;
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ARPlusLensFragment.setUpListeners$lambda$1(this.a, view);
            }
        });
        ImageView imageView3 = this.flashIcon;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flashIcon");
            imageView3 = null;
        }
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ARPlusLensFragment.setUpListeners$lambda$2(this.a, view);
            }
        });
        ImageView imageView4 = this.gridIcon;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridIcon");
            imageView4 = null;
        }
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ARPlusLensFragment.setUpListeners$lambda$3(this.a, view);
            }
        });
        ImageView imageView5 = this.helpIcon;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helpIcon");
            imageView5 = null;
        }
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ARPlusLensFragment.setUpListeners$lambda$4(this.a, view);
            }
        });
        View view = this.tooltipBubble;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tooltipBubble");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ARPlusLensFragment.setUpListeners$lambda$5(this.a, view2);
            }
        });
        ViewGroup viewGroup = this.exploreLenses;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exploreLenses");
            viewGroup = null;
        }
        viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ARPlusLensFragment.setUpListeners$lambda$6(this.a, view2);
            }
        });
        DisneyCarouselView disneyCarouselView2 = this.disneyCarouselView;
        if (disneyCarouselView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView2 = null;
        }
        disneyCarouselView2.getExploreLensesIcon().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ARPlusLensFragment.setUpListeners$lambda$7(this.a, view2);
            }
        });
        DisneyCarouselView disneyCarouselView3 = this.disneyCarouselView;
        if (disneyCarouselView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView3 = null;
        }
        disneyCarouselView3.setInfoIconListener(new Function1() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.k
            public final Object invoke(Object obj) {
                return ARPlusLensFragment.setUpListeners$lambda$8(this.a, (View) obj);
            }
        });
        LensInfoDrawer lensInfoDrawer = this.lensInfoDrawer;
        if (lensInfoDrawer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lensInfoDrawer");
            lensInfoDrawer = null;
        }
        lensInfoDrawer.setAnalyticsListener(new Function2() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.l
            public final Object invoke(Object obj, Object obj2) {
                return ARPlusLensFragment.setUpListeners$lambda$9(this.a, (String) obj, (String) obj2);
            }
        });
        LensInfoDrawer lensInfoDrawer2 = this.lensInfoDrawer;
        if (lensInfoDrawer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lensInfoDrawer");
            lensInfoDrawer2 = null;
        }
        lensInfoDrawer2.setDeepLinkListener(new Function1() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.g0
            public final Object invoke(Object obj) {
                return ARPlusLensFragment.setUpListeners$lambda$10(this.a, (String) obj);
            }
        });
        LensInfoDrawer lensInfoDrawer3 = this.lensInfoDrawer;
        if (lensInfoDrawer3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lensInfoDrawer");
            lensInfoDrawer3 = null;
        }
        lensInfoDrawer3.setCtaListener(new InfoDrawerCtaListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensFragment.setUpListeners.12
            @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.infodrawer.InfoDrawerCtaListener
            public void lensInfoCTAPressed() {
                ARPlusLensFragment.this.getViewModel().navigateToConsent();
            }

            @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.infodrawer.InfoDrawerCtaListener
            public void shareLensCTAPressed(String shareText) {
                Intent intentShareText;
                androidx.fragment.app.r activity;
                Intrinsics.checkNotNullParameter(shareText, "shareText");
                String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(ARPlusLensFragment.this.getString(R.string.ar_plus_share_lens_deeplink_single_lens));
                ARPlusCameraScreenViewType aRPlusCameraScreenViewType = (ARPlusCameraScreenViewType) ARPlusLensFragment.this.getViewModel().getScreenState().getValue();
                String str = String.format(strAsPhotoPassGlueText, Arrays.copyOf(new Object[]{aRPlusCameraScreenViewType != null ? aRPlusCameraScreenViewType.getDeeplinkParamId() : null}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                String str2 = shareText + str;
                Context context = ARPlusLensFragment.this.getContext();
                if (context == null || (intentShareText = PhotoPassExtensionsUtils.getIntentShareText(context, str2, PhotoPassExtensionsUtils.SNAPCHAT_PACKAGE)) == null || (activity = ARPlusLensFragment.this.getActivity()) == null) {
                    return;
                }
                activity.startActivity(intentShareText);
            }

            @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.infodrawer.InfoDrawerCtaListener
            public void tipCTAPressed() {
                ARPlusLensFragment.this.getViewModel().clickTip();
            }
        });
        LensInfoDrawer lensInfoDrawer4 = this.lensInfoDrawer;
        if (lensInfoDrawer4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lensInfoDrawer");
            lensInfoDrawer4 = null;
        }
        lensInfoDrawer4.setHideDrawerListener(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.h0
            public final Object invoke() {
                return ARPlusLensFragment.setUpListeners$lambda$11(this.a);
            }
        });
        Context context = getContext();
        if (context != null && com.disney.wdpro.photopasscommons.ext.b.b(context)) {
            LensInfoDrawer lensInfoDrawer5 = this.lensInfoDrawer;
            if (lensInfoDrawer5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lensInfoDrawer");
                lensInfoDrawer5 = null;
            }
            lensInfoDrawer5.setLastViewFocusedAccessibility(new Function1() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.i0
                public final Object invoke(Object obj) {
                    return ARPlusLensFragment.setUpListeners$lambda$12(this.a, (View) obj);
                }
            });
            this.onInfoDrawerAnimationFinished = new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.j0
                public final Object invoke() {
                    return ARPlusLensFragment.setUpListeners$lambda$13(this.a);
                }
            };
        }
        DisneyCarouselView disneyCarouselView4 = this.disneyCarouselView;
        if (disneyCarouselView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
        } else {
            disneyCarouselView = disneyCarouselView4;
        }
        disneyCarouselView.setDisneyCarouselListener(this);
        g.c<Intent> cVarRegisterForActivityResult = registerForActivityResult(new h.i(), new g.a() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.c
            public final void a(Object obj) {
                ARPlusLensFragment.setUpListeners$lambda$14(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        setPermissionActivityResult(cVarRegisterForActivityResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpListeners$lambda$0(ARPlusLensFragment aRPlusLensFragment, View view) {
        androidx.activity.t0 onBackPressedDispatcher;
        sendAnalyticsArPlus$default(aRPlusLensFragment, AnalyticsTrackActions.AR_PLUS_CLOSE, null, 2, null);
        androidx.fragment.app.r activity = aRPlusLensFragment.getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpListeners$lambda$1(ARPlusLensFragment aRPlusLensFragment, View view) {
        al.t tVar = null;
        sendAnalyticsArPlus$default(aRPlusLensFragment, AnalyticsTrackActions.AR_PLUS_CHANGE_CAMERA, null, 2, null);
        al.t tVar2 = aRPlusLensFragment.disneyLensCameraFragment;
        if (tVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyLensCameraFragment");
        } else {
            tVar = tVar2;
        }
        tVar.v0();
        aRPlusLensFragment.setUpAccessibility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpListeners$lambda$10(ARPlusLensFragment aRPlusLensFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "deeplink");
        aRPlusLensFragment.getViewModel().navigateToDeepLink(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.DisneyCarouselItem] */
    public static final Unit setUpListeners$lambda$11(final ARPlusLensFragment aRPlusLensFragment) {
        View view;
        View view2 = aRPlusLensFragment.infoDrawerBackground;
        DisneyCarouselView disneyCarouselView = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoDrawerBackground");
            view = null;
        } else {
            view = view2;
        }
        com.disney.wdpro.photopasscommons.ext.r.d(view, false, 0L, 3, (Object) null);
        yk.a aVar = aRPlusLensFragment.selectedLens;
        if (aVar != null && (!aVar.a())) {
            DisneyCarouselView disneyCarouselView2 = aRPlusLensFragment.disneyCarouselView;
            if (disneyCarouselView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                disneyCarouselView2 = null;
            }
            disneyCarouselView2.setInfoIconVisibility(true);
        }
        Context context = aRPlusLensFragment.getContext();
        if (context != null && com.disney.wdpro.photopasscommons.ext.b.b(context)) {
            DisneyCarouselView disneyCarouselView3 = aRPlusLensFragment.disneyCarouselView;
            if (disneyCarouselView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                disneyCarouselView3 = null;
            }
            final int iCurrentIndexItem = disneyCarouselView3.currentIndexItem();
            DisneyCarouselView disneyCarouselView4 = aRPlusLensFragment.disneyCarouselView;
            if (disneyCarouselView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            } else {
                disneyCarouselView = disneyCarouselView4;
            }
            final ?? lensView = disneyCarouselView.getLensView(iCurrentIndexItem);
            if (lensView != 0) {
                lensView.post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        ARPlusLensFragment.setUpListeners$lambda$11$0(lensView, aRPlusLensFragment, iCurrentIndexItem);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void setUpListeners$lambda$11$0(DisneyCarouselItem disneyCarouselItem, ARPlusLensFragment aRPlusLensFragment, int i) {
        disneyCarouselItem.setAccessibilityTraversalAfter(-1);
        DisneyCarouselView disneyCarouselView = aRPlusLensFragment.disneyCarouselView;
        if (disneyCarouselView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView = null;
        }
        ConstraintLayout lensView = disneyCarouselView.getLensView(i + 1);
        boolean zIsAccessibilityFocused = lensView != null ? lensView.isAccessibilityFocused() : false;
        if (disneyCarouselItem.isAccessibilityFocused() || zIsAccessibilityFocused) {
            return;
        }
        com.disney.wdpro.photopasscommons.ext.b.c(disneyCarouselItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpListeners$lambda$12(ARPlusLensFragment aRPlusLensFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "endView");
        DisneyCarouselView disneyCarouselView = aRPlusLensFragment.disneyCarouselView;
        DisneyCarouselView disneyCarouselView2 = null;
        if (disneyCarouselView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView = null;
        }
        DisneyCarouselView disneyCarouselView3 = aRPlusLensFragment.disneyCarouselView;
        if (disneyCarouselView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView3 = null;
        }
        ConstraintLayout lensView = disneyCarouselView.getLensView(disneyCarouselView3.currentIndexItem() + 1);
        if (lensView != null) {
            lensView.setAccessibilityTraversalAfter(view.getId());
        } else {
            DisneyCarouselView disneyCarouselView4 = aRPlusLensFragment.disneyCarouselView;
            if (disneyCarouselView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                disneyCarouselView4 = null;
            }
            DisneyCarouselView disneyCarouselView5 = aRPlusLensFragment.disneyCarouselView;
            if (disneyCarouselView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            } else {
                disneyCarouselView2 = disneyCarouselView5;
            }
            ConstraintLayout lensView2 = disneyCarouselView4.getLensView(disneyCarouselView2.currentIndexItem());
            if (lensView2 != null) {
                lensView2.setAccessibilityTraversalAfter(view.getId());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpListeners$lambda$13(ARPlusLensFragment aRPlusLensFragment) {
        LensInfoDrawer lensInfoDrawer = aRPlusLensFragment.lensInfoDrawer;
        if (lensInfoDrawer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lensInfoDrawer");
            lensInfoDrawer = null;
        }
        lensInfoDrawer.requestFocusFirstViewAccessibility();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpListeners$lambda$14(ARPlusLensFragment aRPlusLensFragment, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        if (activityResult.b() == -1) {
            al.t tVar = aRPlusLensFragment.disneyLensCameraFragment;
            if (tVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyLensCameraFragment");
                tVar = null;
            }
            tVar.q0();
            return;
        }
        androidx.fragment.app.r activity = aRPlusLensFragment.getActivity();
        if (activity != null) {
            Toast.makeText((Context) activity, R.string.required_permissions_not_granted, 0).show();
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpListeners$lambda$2(ARPlusLensFragment aRPlusLensFragment, View view) {
        al.t tVar = null;
        sendAnalyticsArPlus$default(aRPlusLensFragment, AnalyticsTrackActions.AR_PLUS_FLASH, null, 2, null);
        al.t tVar2 = aRPlusLensFragment.disneyLensCameraFragment;
        if (tVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyLensCameraFragment");
        } else {
            tVar = tVar2;
        }
        tVar.w0();
        aRPlusLensFragment.flipFlashIcon();
        aRPlusLensFragment.setUpAccessibility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpListeners$lambda$3(ARPlusLensFragment aRPlusLensFragment, View view) {
        GridLinesView gridLinesView = null;
        sendAnalyticsArPlus$default(aRPlusLensFragment, AnalyticsTrackActions.AR_PLUS_GRID, null, 2, null);
        GridLinesView gridLinesView2 = aRPlusLensFragment.gridView;
        if (gridLinesView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridView");
        } else {
            gridLinesView = gridLinesView2;
        }
        com.disney.wdpro.photopasscommons.ext.r.a(gridLinesView);
        aRPlusLensFragment.setUpAccessibility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpListeners$lambda$4(ARPlusLensFragment aRPlusLensFragment, View view) {
        sendAnalyticsArPlus$default(aRPlusLensFragment, AnalyticsTrackActions.TRACK_TUTORIAL_MORE_INFO, null, 2, null);
        aRPlusLensFragment.getViewModel().navigateToTutorial();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpListeners$lambda$5(ARPlusLensFragment aRPlusLensFragment, View view) {
        Intrinsics.checkNotNull(view);
        aRPlusLensFragment.fadeAwayView(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpListeners$lambda$6(ARPlusLensFragment aRPlusLensFragment, View view) {
        if (view.isEnabled()) {
            aRPlusLensFragment.sendAnalyticsExploreLensesFooter();
            aRPlusLensFragment.getViewModel().navigateToExploreLensesFooter();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpListeners$lambda$7(ARPlusLensFragment aRPlusLensFragment, View view) {
        if (aRPlusLensFragment.getViewModel().getScreenState().getValue() != ARPlusCameraScreenViewType.CAROUSEL || !view.isEnabled()) {
            aRPlusLensFragment.setViewToCarousel();
        } else {
            aRPlusLensFragment.sendAnalyticsExploreLensesCarousel();
            aRPlusLensFragment.getViewModel().navigateToExploreLensesCarousel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpListeners$lambda$8(ARPlusLensFragment aRPlusLensFragment, View view) {
        LensesComponent.Lens lensC;
        Intrinsics.checkNotNullParameter(view, "it");
        yk.a aVar = aRPlusLensFragment.selectedLens;
        if (aVar != null && (lensC = aVar.c()) != null) {
            String id = lensC.getId();
            String iconUri = lensC.getIconUri();
            if (iconUri == null) {
                iconUri = "";
            }
            aRPlusLensFragment.onClickInfoIcon(id, iconUri);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpListeners$lambda$9(ARPlusLensFragment aRPlusLensFragment, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "state");
        aRPlusLensFragment.sendAnalyticsInfoDrawer(str, str2);
        return Unit.INSTANCE;
    }

    private final void setUpObservers() {
        com.disney.wdpro.photopasscommons.ext.d.b(this, getViewModel().getLensNavigation(), new C00511(this));
        com.disney.wdpro.photopasscommons.ext.d.b(this, getViewModel().getUpdateLensInfoDrawerView(), new AnonymousClass2(this));
        com.disney.wdpro.photopasscommons.ext.d.b(this, getArPlusConsentViewModel().getBipaConsentApprove(), new AnonymousClass3(this));
        com.disney.wdpro.photopasscommons.ext.d.b(this, getViewModel().getShowProgressState(), new AnonymousClass4(this));
        com.disney.wdpro.photopasscommons.ext.d.b(this, getViewModel().getScreenState(), new AnonymousClass5(this));
    }

    private final void setUpView(View view) {
        View viewFindViewById = view.findViewById(R.id.ar_plus_lens_frame);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.arPlusLensFrame = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.flash_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.flashView = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.ar_plus_close_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.closeIcon = (ImageView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.ar_plus_camera_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.switchCameraIcon = (ImageView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.ar_plus_grid_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.gridIcon = (ImageView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.ar_plus_flash_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.flashIcon = (ImageView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.ar_plus_lens_grid_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.gridView = (GridLinesView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R.id.ar_plus_help_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.helpIcon = (ImageView) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(R.id.ar_plus_snap_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.snapIcon = (ImageView) viewFindViewById9;
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.tooltip_bubble);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.tooltipBubble = constraintLayoutFindViewById;
        View viewFindViewById10 = view.findViewById(R.id.disney_carousel_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.disneyCarouselView = (DisneyCarouselView) viewFindViewById10;
        Object objFindViewById = view.findViewById(R.id.lens_info_drawer);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.lensInfoDrawer = (LensInfoDrawer) objFindViewById;
        View viewFindViewById11 = view.findViewById(R.id.lens_info_loader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.progressView = (FrameLayout) viewFindViewById11;
        View viewFindViewById12 = view.findViewById(R.id.background_info_drawer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.infoDrawerBackground = viewFindViewById12;
        View viewFindViewById13 = view.findViewById(R.id.tutorial_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.tutorialViewStub = (ViewStub) viewFindViewById13;
        View viewFindViewById14 = view.findViewById(R.id.tutorial_view_bg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.tutorialViewBg = viewFindViewById14;
        View viewFindViewById15 = view.findViewById(R.id.unlock_modal_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.unlockViewStub = (ViewStub) viewFindViewById15;
        ConstraintLayout constraintLayoutFindViewById2 = view.findViewById(R.id.ar_plus_tools_container);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.toolsContainer = constraintLayoutFindViewById2;
        View viewFindViewById16 = view.findViewById(R.id.explore_lenses_cta);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.exploreLenses = (ViewGroup) viewFindViewById16;
        View viewFindViewById17 = view.findViewById(R.id.gate_modal_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.gateModalViewStub = (ViewStub) viewFindViewById17;
        PhotoPassEdgeToEdgeExt photoPassEdgeToEdgeExt = PhotoPassEdgeToEdgeExt.INSTANCE;
        ViewStub viewStub = this.tutorialViewStub;
        DisneyCarouselView disneyCarouselView = null;
        if (viewStub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tutorialViewStub");
            viewStub = null;
        }
        photoPassEdgeToEdgeExt.applyEdgeToEdgeMarginInsets(viewStub);
        ImageView imageView = this.closeIcon;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeIcon");
            imageView = null;
        }
        photoPassEdgeToEdgeExt.applyARPlusEdgeToEdgeInsetsTopView(imageView);
        ImageView imageView2 = this.helpIcon;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helpIcon");
            imageView2 = null;
        }
        photoPassEdgeToEdgeExt.applyARPlusEdgeToEdgeInsetsTopView(imageView2);
        View view2 = this.toolsContainer;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsContainer");
            view2 = null;
        }
        photoPassEdgeToEdgeExt.applyARPlusEdgeToEdgeInsetsMarginTopView(view2);
        DisneyCarouselView disneyCarouselView2 = this.disneyCarouselView;
        if (disneyCarouselView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView2 = null;
        }
        photoPassEdgeToEdgeExt.applyARPlusEdgeToEdgeInsetsBottomView(disneyCarouselView2);
        FrameLayout frameLayout = this.progressView;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            frameLayout = null;
        }
        photoPassEdgeToEdgeExt.applyARPlusEdgeToEdgeInsetsBottomView(frameLayout);
        ViewGroup viewGroup = this.exploreLenses;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exploreLenses");
            viewGroup = null;
        }
        photoPassEdgeToEdgeExt.applyARPlusEdgeToEdgeInsetsBottomView(viewGroup);
        View view3 = this.tooltipBubble;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tooltipBubble");
            view3 = null;
        }
        photoPassEdgeToEdgeExt.applyARPlusEdgeToEdgeInsetsBottomView(view3);
        updateEnabledIcons(false);
        setUpExploreCTAIcons();
        DisneyCarouselView disneyCarouselView3 = this.disneyCarouselView;
        if (disneyCarouselView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
        } else {
            disneyCarouselView = disneyCarouselView3;
        }
        disneyCarouselView.setUpCarousel(PhotoPassExtensionsUtils.isARPlusExploreEnabled(getPhotoPassSecretConfig(), getRemoteConfiguration(), getAppVersionUtils()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setUpViewByState(ARPlusCameraScreenViewType state) throws NoWhenBranchMatchedException {
        ImageView imageView;
        CBExploreCta exploreCTACarousel;
        CBMedia icon;
        String src;
        ImageView imageView2;
        CBMedia icon2;
        String src2;
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        DisneyCarouselView disneyCarouselView = null;
        if (i == 1) {
            ImageView imageView3 = this.helpIcon;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("helpIcon");
                imageView = null;
            } else {
                imageView = imageView3;
            }
            com.disney.wdpro.photopasscommons.ext.r.g(imageView, false, 0L, 3, (Object) null);
            if (!PhotoPassExtensionsUtils.isARPlusExploreEnabled(getPhotoPassSecretConfig(), getRemoteConfiguration(), getAppVersionUtils()) || (exploreCTACarousel = getViewModel().getExploreContent().getExploreCTACarousel()) == null || (icon = exploreCTACarousel.getIcon()) == null || (src = icon.getSrc()) == null) {
                return;
            }
            DisneyCarouselView disneyCarouselView2 = this.disneyCarouselView;
            if (disneyCarouselView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            } else {
                disneyCarouselView = disneyCarouselView2;
            }
            com.disney.wdpro.photopasscommons.ext.j.b(disneyCarouselView.getExploreLensesIcon(), src, 0, 0, 6, (Object) null);
            return;
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        ImageView imageView4 = this.helpIcon;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helpIcon");
            imageView2 = null;
        } else {
            imageView2 = imageView4;
        }
        com.disney.wdpro.photopasscommons.ext.r.d(imageView2, false, 0L, 3, (Object) null);
        if (PhotoPassExtensionsUtils.isARPlusExploreEnabled(getPhotoPassSecretConfig(), getRemoteConfiguration(), getAppVersionUtils())) {
            CBExploreCta openCarouselCTA = getViewModel().getExploreContent().getOpenCarouselCTA();
            if (openCarouselCTA != null && (icon2 = openCarouselCTA.getIcon()) != null && (src2 = icon2.getSrc()) != null) {
                DisneyCarouselView disneyCarouselView3 = this.disneyCarouselView;
                if (disneyCarouselView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                    disneyCarouselView3 = null;
                }
                com.disney.wdpro.photopasscommons.ext.j.b(disneyCarouselView3.getExploreLensesIcon(), src2, 0, 0, 6, (Object) null);
                DisneyCarouselView disneyCarouselView4 = this.disneyCarouselView;
                if (disneyCarouselView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                    disneyCarouselView4 = null;
                }
                disneyCarouselView4.setupExploreCtaForSingleLens();
            }
            DisneyCarouselView disneyCarouselView5 = this.disneyCarouselView;
            if (disneyCarouselView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            } else {
                disneyCarouselView = disneyCarouselView5;
            }
            disneyCarouselView.showExploreLensesCTA(true);
        }
    }

    private final void setViewToCarousel() {
        DisneyCarouselView disneyCarouselView = this.disneyCarouselView;
        DisneyCarouselView disneyCarouselView2 = null;
        if (disneyCarouselView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView = null;
        }
        disneyCarouselView.showExploreLensesCTA(false);
        DisneyCarouselView disneyCarouselView3 = this.disneyCarouselView;
        if (disneyCarouselView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
        } else {
            disneyCarouselView2 = disneyCarouselView3;
        }
        disneyCarouselView2.updateAnimateCarousel(true);
        getViewModel().showLoaderView(false);
        getViewModel().setLensId("");
        getViewModel().setScreenState(ARPlusCameraScreenViewType.CAROUSEL);
        getViewModel().validateUserRestrictions();
    }

    private final boolean shouldShowGateRestriction(ARPlusLensInfoDrawerUI uiData) {
        CBGate cBGate = (CBGate) CollectionsKt.firstOrNull(uiData.getGates());
        if (cBGate != null) {
            return (Intrinsics.areEqual(cBGate.getId(), GateRestrictionType.GENIE_PLUS.getTypeName()) && Intrinsics.areEqual(getUserInteractor().getUserRestriction().getHasEntitlement(), Boolean.TRUE)) ? false : true;
        }
        return false;
    }

    private final void showErrorBanner() {
        View view = getView();
        if (view != null) {
            PhotoPassBanner.INSTANCE.make(view).setMessage(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.lal_generic_processing_error))).setBannerType(PhotoPassBannerView.PhotoPassBannerType.LEGACY).show();
        }
    }

    private final void showGateModal() {
        if (getViewModel().getScreenState().getValue() == ARPlusCameraScreenViewType.SINGLE_LENS) {
            setViewToCarousel();
        }
        ARPlusGateModalView aRPlusGateModalView = null;
        if (this.gateModalView == null) {
            ViewStub viewStub = this.gateModalViewStub;
            if (viewStub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gateModalViewStub");
                viewStub = null;
            }
            Object objInflate = viewStub.inflate();
            Intrinsics.checkNotNull(objInflate, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.ar_plus.gate.presentation.ui.ARPlusGateModalView");
            this.gateModalView = (ARPlusGateModalView) objInflate;
        }
        ARPlusGateModalView aRPlusGateModalView2 = this.gateModalView;
        if (aRPlusGateModalView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gateModalView");
        } else {
            aRPlusGateModalView = aRPlusGateModalView2;
        }
        aRPlusGateModalView.showGateModal();
    }

    private final void showLoader(boolean showWithBackground) {
        FrameLayout frameLayout;
        Context context = getContext();
        if (context != null) {
            FrameLayout frameLayout2 = null;
            if (showWithBackground) {
                FrameLayout frameLayout3 = this.progressView;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressView");
                    frameLayout3 = null;
                }
                frameLayout3.setClickable(true);
                FrameLayout frameLayout4 = this.progressView;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressView");
                    frameLayout4 = null;
                }
                frameLayout4.setBackgroundColor(androidx.core.content.a.getColor(context, R.color.background_loading_ar_plus));
            } else {
                FrameLayout frameLayout5 = this.progressView;
                if (frameLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressView");
                    frameLayout5 = null;
                }
                frameLayout5.setClickable(false);
                FrameLayout frameLayout6 = this.progressView;
                if (frameLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressView");
                    frameLayout6 = null;
                }
                frameLayout6.setBackgroundColor(androidx.core.content.a.getColor(context, R.color.pp_transparent));
            }
            FrameLayout frameLayout7 = this.progressView;
            if (frameLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressView");
                frameLayout = null;
            } else {
                frameLayout = frameLayout7;
            }
            com.disney.wdpro.photopasscommons.ext.r.g(frameLayout, false, 0L, 3, (Object) null);
            FrameLayout frameLayout8 = this.progressView;
            if (frameLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressView");
            } else {
                frameLayout2 = frameLayout8;
            }
            com.disney.wdpro.photopasscommons.ext.b.c(frameLayout2);
        }
    }

    private final void showSnapIcon() {
        ImageView imageView = this.snapIcon;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snapIcon");
            imageView = null;
        }
        imageView.setVisibility(0);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(imageView.getContext(), R.anim.ar_plus_snap_icon);
        animationLoadAnimation.setFillAfter(true);
        imageView.startAnimation(animationLoadAnimation);
    }

    private final void showTutorial() {
        View view;
        LensInfoDrawer lensInfoDrawer = this.lensInfoDrawer;
        ARPlusTutorialView aRPlusTutorialView = null;
        if (lensInfoDrawer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lensInfoDrawer");
            lensInfoDrawer = null;
        }
        lensInfoDrawer.dismiss();
        if (this.tutorialView == null) {
            ViewStub viewStub = this.tutorialViewStub;
            if (viewStub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tutorialViewStub");
                viewStub = null;
            }
            Object objInflate = viewStub.inflate();
            Intrinsics.checkNotNull(objInflate, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.ARPlusTutorialView");
            ARPlusTutorialView aRPlusTutorialView2 = (ARPlusTutorialView) objInflate;
            this.tutorialView = aRPlusTutorialView2;
            if (aRPlusTutorialView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tutorialView");
                aRPlusTutorialView2 = null;
            }
            aRPlusTutorialView2.setTutorialListener(this);
        }
        ImageView imageView = this.closeIcon;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeIcon");
            imageView = null;
        }
        imageView.setAlpha(0.1f);
        ImageView imageView2 = this.closeIcon;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeIcon");
            imageView2 = null;
        }
        imageView2.setEnabled(false);
        ImageView imageView3 = this.helpIcon;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helpIcon");
            imageView3 = null;
        }
        imageView3.setAlpha(0.1f);
        View view2 = this.toolsContainer;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsContainer");
            view2 = null;
        }
        view2.setAlpha(0.1f);
        DisneyCarouselView disneyCarouselView = this.disneyCarouselView;
        if (disneyCarouselView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView = null;
        }
        disneyCarouselView.setAlpha(0.1f);
        DisneyCarouselView disneyCarouselView2 = this.disneyCarouselView;
        if (disneyCarouselView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView2 = null;
        }
        disneyCarouselView2.setImportantForAccessibility(4);
        FrameLayout frameLayout = this.arPlusLensFrame;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arPlusLensFrame");
            frameLayout = null;
        }
        frameLayout.setImportantForAccessibility(4);
        ImageView imageView4 = this.closeIcon;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeIcon");
            imageView4 = null;
        }
        imageView4.setImportantForAccessibility(4);
        ImageView imageView5 = this.helpIcon;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helpIcon");
            imageView5 = null;
        }
        imageView5.setImportantForAccessibility(4);
        ViewGroup viewGroup = this.exploreLenses;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exploreLenses");
            viewGroup = null;
        }
        viewGroup.setImportantForAccessibility(4);
        DisneyCarouselView disneyCarouselView3 = this.disneyCarouselView;
        if (disneyCarouselView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView3 = null;
        }
        disneyCarouselView3.toggleUserInteraction(false);
        DisneyCarouselView disneyCarouselView4 = this.disneyCarouselView;
        if (disneyCarouselView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView4 = null;
        }
        disneyCarouselView4.setInfoIconVisibility(false);
        ImageView imageView6 = this.helpIcon;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helpIcon");
            imageView6 = null;
        }
        imageView6.setEnabled(false);
        ViewGroup viewGroup2 = this.toolsContainer;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsContainer");
            viewGroup2 = null;
        }
        com.disney.wdpro.photopasscommons.ext.r.b(viewGroup2, new Function1() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.p
            public final Object invoke(Object obj) {
                return ARPlusLensFragment.showTutorial$lambda$0((View) obj);
            }
        });
        ViewGroup viewGroup3 = this.exploreLenses;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exploreLenses");
            viewGroup3 = null;
        }
        com.disney.wdpro.photopasscommons.ext.r.b(viewGroup3, new Function1() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.q
            public final Object invoke(Object obj) {
                return ARPlusLensFragment.showTutorial$lambda$1$0((View) obj);
            }
        });
        viewGroup3.setEnabled(false);
        viewGroup3.setAlpha(0.1f);
        View view3 = this.tutorialViewBg;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tutorialViewBg");
            view = null;
        } else {
            view = view3;
        }
        com.disney.wdpro.photopasscommons.ext.r.g(view, false, 0L, 3, (Object) null);
        ARPlusTutorialView aRPlusTutorialView3 = this.tutorialView;
        if (aRPlusTutorialView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tutorialView");
            aRPlusTutorialView3 = null;
        }
        aRPlusTutorialView3.setLifecycleOwner(getViewLifecycleOwner());
        ARPlusTutorialView aRPlusTutorialView4 = this.tutorialView;
        if (aRPlusTutorialView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tutorialView");
        } else {
            aRPlusTutorialView = aRPlusTutorialView4;
        }
        aRPlusTutorialView.showTutorial();
        setTutorialSeen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showTutorial$lambda$0(View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        view.setEnabled(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showTutorial$lambda$1$0(View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        view.setEnabled(false);
        return Unit.INSTANCE;
    }

    private final void showUnlockModal() {
        ARPlusUnlockView aRPlusUnlockView = null;
        if (this.unlockView == null) {
            ViewStub viewStub = this.unlockViewStub;
            if (viewStub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unlockViewStub");
                viewStub = null;
            }
            Object objInflate = viewStub.inflate();
            Intrinsics.checkNotNull(objInflate, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.ar_plus.unlock.presentation.ui.ARPlusUnlockView");
            ARPlusUnlockView aRPlusUnlockView2 = (ARPlusUnlockView) objInflate;
            this.unlockView = aRPlusUnlockView2;
            if (aRPlusUnlockView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unlockView");
                aRPlusUnlockView2 = null;
            }
            aRPlusUnlockView2.setUnlockListener(this);
        }
        ARPlusUnlockView aRPlusUnlockView3 = this.unlockView;
        if (aRPlusUnlockView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unlockView");
        } else {
            aRPlusUnlockView = aRPlusUnlockView3;
        }
        aRPlusUnlockView.showUnlockModal();
    }

    private final void startAccessibilityCameraEnable() {
        com.disney.wdpro.support.util.b bVarR = com.disney.wdpro.support.util.b.r(getContext());
        if (bVarR.t()) {
            String str = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.ar_plus_lens_camera_enable)), Arrays.copyOf(new Object[]{PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(getViewModel().getLensConfiguration().c() ? R.string.ar_plus_lens_front_camera : R.string.ar_plus_lens_back_camera))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            Context context = getContext();
            Object systemService = context != null ? context.getSystemService("accessibility") : null;
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            ((AccessibilityManager) systemService).sendAccessibilityEvent(bVarR.l(getView(), str));
        }
    }

    private final void startAnimationFlash() {
        Context context = getContext();
        if (context != null) {
            final ValueAnimator animationFlash = getAnimationFlash(context, R.color.white, android.R.color.transparent, new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.b0
                public final Object invoke() {
                    return ARPlusLensFragment.startAnimationFlash$lambda$0$0(this.a);
                }
            });
            ValueAnimator animationFlash2 = getAnimationFlash(context, android.R.color.transparent, R.color.white, new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.c0
                public final Object invoke() {
                    return ARPlusLensFragment.startAnimationFlash$lambda$0$1(animationFlash);
                }
            });
            View view = this.flashView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flashView");
                view = null;
            }
            com.disney.wdpro.photopasscommons.ext.r.g(view, false, 0L, 3, (Object) null);
            animationFlash2.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startAnimationFlash$lambda$0$0(ARPlusLensFragment aRPlusLensFragment) {
        View view = aRPlusLensFragment.flashView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flashView");
            view = null;
        }
        com.disney.wdpro.photopasscommons.ext.r.d(view, false, 0L, 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startAnimationFlash$lambda$0$1(ValueAnimator valueAnimator) {
        valueAnimator.start();
        return Unit.INSTANCE;
    }

    private final void startAnimationVideo() {
        Context context = getContext();
        if (context != null) {
            ValueAnimator animationFlash$default = getAnimationFlash$default(this, context, android.R.color.transparent, R.color.pp_white_b3, null, 8, null);
            View view = this.flashView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flashView");
                view = null;
            }
            com.disney.wdpro.photopasscommons.ext.r.g(view, false, 0L, 3, (Object) null);
            animationFlash$default.start();
        }
    }

    private final void startGateFlow(yk.a disneyLens) {
        DisneyLens disneyLensB = disneyLens.b();
        String strB = disneyLensB != null ? disneyLensB.b() : null;
        if (strB != null) {
            ARPlusLensViewModel.validateLens$default(getViewModel(), disneyLens, strB, false, true, false, 20, null);
        }
    }

    private final void startUnlockFlow(yk.a disneyLens) {
        DisneyLens disneyLensB = disneyLens.b();
        String strB = disneyLensB != null ? disneyLensB.b() : null;
        if (strB != null) {
            ARPlusLensViewModel.validateLens$default(getViewModel(), disneyLens, strB, false, true, false, 20, null);
        }
    }

    private final void unlockModalValidation(yk.a disneyLens) {
        String strB;
        showUnlockModal();
        DisneyLens disneyLensB = disneyLens.b();
        ARPlusUnlockView aRPlusUnlockView = null;
        if (disneyLensB != null) {
            long jD = disneyLensB.d();
            ARPlusUnlockView aRPlusUnlockView2 = this.unlockView;
            if (aRPlusUnlockView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unlockView");
                aRPlusUnlockView2 = null;
            }
            aRPlusUnlockView2.updateUnlockButtonCopy(jD);
        }
        DisneyLens disneyLensB2 = disneyLens.b();
        if (disneyLensB2 == null || (strB = disneyLensB2.b()) == null) {
            return;
        }
        if (strB.length() <= 0) {
            strB = null;
        }
        if (strB != null) {
            ARPlusUnlockView aRPlusUnlockView3 = this.unlockView;
            if (aRPlusUnlockView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unlockView");
            } else {
                aRPlusUnlockView = aRPlusUnlockView3;
            }
            aRPlusUnlockView.updateUnlockLensIcon(strB);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void updateDisneyCarousel(List<yk.a> buildCarouselLenses) throws NoWhenBranchMatchedException {
        getViewModel().setCarouselAlreadyUpdated(true);
        ARPlusCameraScreenViewType aRPlusCameraScreenViewType = (ARPlusCameraScreenViewType) getViewModel().getScreenState().getValue();
        int i = aRPlusCameraScreenViewType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[aRPlusCameraScreenViewType.ordinal()];
        ARPlusGateModalView aRPlusGateModalView = null;
        DisneyCarouselView disneyCarouselView = null;
        ARPlusGateModalView aRPlusGateModalView2 = null;
        DisneyCarouselView disneyCarouselView2 = null;
        if (i == 1) {
            yk.a aVarFindDisneyCarouselLensInLists = getViewModel().findDisneyCarouselLensInLists();
            DisneyCarouselView disneyCarouselView3 = this.disneyCarouselView;
            if (disneyCarouselView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                disneyCarouselView3 = null;
            }
            disneyCarouselView3.updateLenses(buildCarouselLenses);
            if (aVarFindDisneyCarouselLensInLists != null && getViewModel().isLensUnlockable(aVarFindDisneyCarouselLensInLists)) {
                startUnlockFlow(aVarFindDisneyCarouselLensInLists);
                return;
            }
            if (aVarFindDisneyCarouselLensInLists != null && !this.fromExplore) {
                startGateFlow(aVarFindDisneyCarouselLensInLists);
                return;
            }
            if (aVarFindDisneyCarouselLensInLists != null || StringsKt.isBlank(getViewModel().getLensId())) {
                findAndSelectLens();
                return;
            }
            showGateModal();
            ARPlusGateModalView aRPlusGateModalView3 = this.gateModalView;
            if (aRPlusGateModalView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gateModalView");
            } else {
                aRPlusGateModalView = aRPlusGateModalView3;
            }
            aRPlusGateModalView.updateGateModalUI(getViewModel().getGenericLensIconUri(), getViewModel().getLensNotFoundErrorMessage());
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            this.fromExplore = true;
            if (ARPlusLensesUtils.INSTANCE.isLensInCarousel(buildCarouselLenses, getViewModel().getLensId())) {
                getViewModel().setScreenState(ARPlusCameraScreenViewType.CAROUSEL);
            } else {
                getViewModel().setScreenState(ARPlusCameraScreenViewType.SINGLE_LENS);
            }
            updateDisneyCarousel(buildCarouselLenses);
            return;
        }
        yk.a aVarFindDisneyCarouselLensInLists2 = getViewModel().findDisneyCarouselLensInLists();
        if (aVarFindDisneyCarouselLensInLists2 != null && getViewModel().isLensUnlockable(aVarFindDisneyCarouselLensInLists2)) {
            DisneyCarouselView disneyCarouselView4 = this.disneyCarouselView;
            if (disneyCarouselView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            } else {
                disneyCarouselView = disneyCarouselView4;
            }
            disneyCarouselView.updateLenses(CollectionsKt.emptyList());
            startUnlockFlow(aVarFindDisneyCarouselLensInLists2);
            return;
        }
        if (aVarFindDisneyCarouselLensInLists2 != null && !this.fromExplore) {
            startGateFlow(aVarFindDisneyCarouselLensInLists2);
            return;
        }
        if (aVarFindDisneyCarouselLensInLists2 == null && !StringsKt.isBlank(getViewModel().getLensId())) {
            showGateModal();
            ARPlusGateModalView aRPlusGateModalView4 = this.gateModalView;
            if (aRPlusGateModalView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gateModalView");
            } else {
                aRPlusGateModalView2 = aRPlusGateModalView4;
            }
            aRPlusGateModalView2.updateGateModalUI(getViewModel().getGenericLensIconUri(), getViewModel().getLensNotFoundErrorMessage());
            return;
        }
        yk.a aVarFindDisneyCarouselLensInLists3 = getViewModel().findDisneyCarouselLensInLists();
        if (aVarFindDisneyCarouselLensInLists3 != null) {
            DisneyCarouselView disneyCarouselView5 = this.disneyCarouselView;
            if (disneyCarouselView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            } else {
                disneyCarouselView2 = disneyCarouselView5;
            }
            disneyCarouselView2.updateLenses(CollectionsKt.listOf(aVarFindDisneyCarouselLensInLists3));
        }
    }

    private final void updateEnabledIcons(boolean enabled) {
        ImageView imageView = this.flashIcon;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flashIcon");
            imageView = null;
        }
        imageView.setEnabled(enabled);
        ImageView imageView3 = this.switchCameraIcon;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchCameraIcon");
            imageView3 = null;
        }
        imageView3.setEnabled(enabled);
        ImageView imageView4 = this.gridIcon;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridIcon");
        } else {
            imageView2 = imageView4;
        }
        imageView2.setEnabled(enabled);
    }

    private final void validatePermissions() {
        Context context = getContext();
        if (context != null) {
            boolean zA = com.disney.wdpro.photopasscommons.ext.k.INSTANCE.a(context);
            boolean zA2 = com.disney.wdpro.photopasscommons.ext.l.INSTANCE.a(context, new String[]{"android.permission.CAMERA", "android.permission.ACCESS_FINE_LOCATION"});
            if (!zA || !zA2) {
                getPermissionActivityResult().a(FtueActivity.a.b(FtueActivity.Companion, context, this.permissionsID, (String) null, false, 12, (Object) null));
                return;
            }
            al.t tVar = this.disneyLensCameraFragment;
            if (tVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyLensCameraFragment");
                tVar = null;
            }
            tVar.q0();
        }
    }

    private final void validateUnlockedLens() {
        if (PhotoPassExtensionsUtils.isARPlusUnlockEnabled(getPhotoPassSecretConfig(), getRemoteConfiguration(), getAppVersionUtils())) {
            getViewModel().validateUnlockedLens();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ARPlusLensViewModel viewModel_delegate$lambda$0(ARPlusLensFragment aRPlusLensFragment) {
        androidx.fragment.app.r rVarRequireActivity = aRPlusLensFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (ARPlusLensViewModel) v1.f(rVarRequireActivity, aRPlusLensFragment.getViewModelFactory()).a(ARPlusLensViewModel.class);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.ARPlusTutorialView.ARPlusTutorialListener
    public void changeStatus(@NotNull TutorialStatus status) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(status, "status");
        int i = WhenMappings.$EnumSwitchMapping$3[status.ordinal()];
        ViewGroup viewGroup = null;
        if (i == 1) {
            DisneyCarouselView disneyCarouselView = this.disneyCarouselView;
            if (disneyCarouselView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                disneyCarouselView = null;
            }
            disneyCarouselView.setAlpha(0.1f);
            ImageView imageView = this.helpIcon;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("helpIcon");
                imageView = null;
            }
            imageView.setAlpha(0.1f);
            View view = this.toolsContainer;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsContainer");
                view = null;
            }
            com.disney.wdpro.photopasscommons.ext.r.f(view, true, TUTORIAL_ANIM_DURATION);
            ViewGroup viewGroup2 = this.exploreLenses;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreLenses");
            } else {
                viewGroup = viewGroup2;
            }
            viewGroup.setAlpha(0.1f);
            return;
        }
        if (i == 2) {
            DisneyCarouselView disneyCarouselView2 = this.disneyCarouselView;
            if (disneyCarouselView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                disneyCarouselView2 = null;
            }
            disneyCarouselView2.setAlpha(0.1f);
            ImageView imageView2 = this.helpIcon;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("helpIcon");
                imageView2 = null;
            }
            com.disney.wdpro.photopasscommons.ext.r.f(imageView2, true, TUTORIAL_ANIM_DURATION);
            View view2 = this.toolsContainer;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsContainer");
                view2 = null;
            }
            view2.setAlpha(0.1f);
            ViewGroup viewGroup3 = this.exploreLenses;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreLenses");
            } else {
                viewGroup = viewGroup3;
            }
            viewGroup.setAlpha(0.1f);
            return;
        }
        if (i == 3) {
            DisneyCarouselView disneyCarouselView3 = this.disneyCarouselView;
            if (disneyCarouselView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                disneyCarouselView3 = null;
            }
            com.disney.wdpro.photopasscommons.ext.r.f(disneyCarouselView3, true, TUTORIAL_ANIM_DURATION);
            ImageView imageView3 = this.helpIcon;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("helpIcon");
                imageView3 = null;
            }
            imageView3.setAlpha(0.1f);
            View view3 = this.toolsContainer;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsContainer");
                view3 = null;
            }
            view3.setAlpha(0.1f);
            ViewGroup viewGroup4 = this.exploreLenses;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreLenses");
            } else {
                viewGroup = viewGroup4;
            }
            viewGroup.setAlpha(0.1f);
            return;
        }
        if (i == 4) {
            DisneyCarouselView disneyCarouselView4 = this.disneyCarouselView;
            if (disneyCarouselView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                disneyCarouselView4 = null;
            }
            com.disney.wdpro.photopasscommons.ext.r.f(disneyCarouselView4, true, TUTORIAL_ANIM_DURATION);
            ImageView imageView4 = this.helpIcon;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("helpIcon");
                imageView4 = null;
            }
            imageView4.setAlpha(0.1f);
            View view4 = this.toolsContainer;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsContainer");
                view4 = null;
            }
            view4.setAlpha(0.1f);
            ViewGroup viewGroup5 = this.exploreLenses;
            if (viewGroup5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreLenses");
            } else {
                viewGroup = viewGroup5;
            }
            viewGroup.setAlpha(0.1f);
            return;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        DisneyCarouselView disneyCarouselView5 = this.disneyCarouselView;
        if (disneyCarouselView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView5 = null;
        }
        disneyCarouselView5.setAlpha(0.1f);
        ImageView imageView5 = this.helpIcon;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helpIcon");
            imageView5 = null;
        }
        imageView5.setAlpha(0.1f);
        View view5 = this.toolsContainer;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsContainer");
            view5 = null;
        }
        view5.setAlpha(0.1f);
        ViewGroup viewGroup6 = this.exploreLenses;
        if (viewGroup6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exploreLenses");
        } else {
            viewGroup = viewGroup6;
        }
        com.disney.wdpro.photopasscommons.ext.r.f(viewGroup, true, TUTORIAL_ANIM_DURATION);
    }

    public void clearLens() {
        al.t tVar = this.disneyLensCameraFragment;
        if (tVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyLensCameraFragment");
            tVar = null;
        }
        tVar.t0(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.z
            public final Object invoke() {
                return ARPlusLensFragment.clearLens$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.ARPlusTutorialView.ARPlusTutorialListener
    public void closingTutorial() {
        View view;
        DisneyCarouselView disneyCarouselView = this.disneyCarouselView;
        if (disneyCarouselView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView = null;
        }
        if (disneyCarouselView.currentIndexItem() > 0) {
            DisneyCarouselView disneyCarouselView2 = this.disneyCarouselView;
            if (disneyCarouselView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                disneyCarouselView2 = null;
            }
            disneyCarouselView2.setInfoIconVisibility(true);
        }
        DisneyCarouselView disneyCarouselView3 = this.disneyCarouselView;
        if (disneyCarouselView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView3 = null;
        }
        disneyCarouselView3.toggleUserInteraction(true);
        ImageView imageView = this.helpIcon;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helpIcon");
            imageView = null;
        }
        imageView.setEnabled(true);
        ImageView imageView2 = this.closeIcon;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeIcon");
            imageView2 = null;
        }
        imageView2.setEnabled(true);
        ViewGroup viewGroup = this.toolsContainer;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsContainer");
            viewGroup = null;
        }
        com.disney.wdpro.photopasscommons.ext.r.b(viewGroup, new Function1() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.d0
            public final Object invoke(Object obj) {
                return ARPlusLensFragment.closingTutorial$lambda$0((View) obj);
            }
        });
        DisneyCarouselView disneyCarouselView4 = this.disneyCarouselView;
        if (disneyCarouselView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView4 = null;
        }
        disneyCarouselView4.setAlpha(1.0f);
        ImageView imageView3 = this.helpIcon;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helpIcon");
            imageView3 = null;
        }
        imageView3.setAlpha(1.0f);
        View view2 = this.toolsContainer;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsContainer");
            view2 = null;
        }
        view2.setAlpha(1.0f);
        ImageView imageView4 = this.closeIcon;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeIcon");
            imageView4 = null;
        }
        imageView4.setAlpha(1.0f);
        ViewGroup viewGroup2 = this.exploreLenses;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exploreLenses");
            viewGroup2 = null;
        }
        viewGroup2.setAlpha(1.0f);
        DisneyCarouselView disneyCarouselView5 = this.disneyCarouselView;
        if (disneyCarouselView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView5 = null;
        }
        disneyCarouselView5.setImportantForAccessibility(1);
        FrameLayout frameLayout = this.arPlusLensFrame;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arPlusLensFrame");
            frameLayout = null;
        }
        frameLayout.setImportantForAccessibility(1);
        ImageView imageView5 = this.helpIcon;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helpIcon");
            imageView5 = null;
        }
        imageView5.setImportantForAccessibility(1);
        ImageView imageView6 = this.closeIcon;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeIcon");
            imageView6 = null;
        }
        imageView6.setImportantForAccessibility(1);
        ViewGroup viewGroup3 = this.exploreLenses;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exploreLenses");
            viewGroup3 = null;
        }
        viewGroup3.setImportantForAccessibility(1);
        ViewGroup viewGroup4 = this.exploreLenses;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exploreLenses");
            viewGroup4 = null;
        }
        com.disney.wdpro.photopasscommons.ext.r.b(viewGroup4, new Function1() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.e0
            public final Object invoke(Object obj) {
                return ARPlusLensFragment.closingTutorial$lambda$1$0((View) obj);
            }
        });
        viewGroup4.setEnabled(true);
        viewGroup4.setAlpha(1.0f);
        View view3 = this.tutorialViewBg;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tutorialViewBg");
            view = null;
        } else {
            view = view3;
        }
        com.disney.wdpro.photopasscommons.ext.r.d(view, false, 0L, 3, (Object) null);
        getViewModel().handleFirstTimeUiElements();
    }

    public /* bridge */ void denied(@NotNull jm.f fVar) {
        super.denied(fVar);
    }

    public /* bridge */ void deniedPermanently(@NotNull jm.f fVar) {
        super.deniedPermanently(fVar);
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.unlock.presentation.ui.ARPlusUnlockView.ARPlusUnlockListener
    public void dismissUnlockModal() {
        if (getViewModel().getScreenState().getValue() == ARPlusCameraScreenViewType.SINGLE_LENS) {
            DisneyCarouselView disneyCarouselView = this.disneyCarouselView;
            if (disneyCarouselView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                disneyCarouselView = null;
            }
            disneyCarouselView.getExploreLensesIcon().performClick();
        }
    }

    public void finishLensSetUp() {
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.ARPlusTutorialView.ARPlusTutorialListener
    @NotNull
    public com.disney.wdpro.analytics.k getAnalyticsHelper() {
        com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.f) this).analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(kVar, "analyticsHelper");
        return kVar;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.a getAppVersionUtils() {
        com.disney.wdpro.commons.utils.a aVar = this.appVersionUtils;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersionUtils");
        return null;
    }

    @NotNull
    public final PhotoPassBannerHelper getBannerHelper() {
        PhotoPassBannerHelper photoPassBannerHelper = this.bannerHelper;
        if (photoPassBannerHelper != null) {
            return photoPassBannerHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerHelper");
        return null;
    }

    public void getLenses(@NotNull List<yk.a> snapCMSMatchedLenses) {
        Intrinsics.checkNotNullParameter(snapCMSMatchedLenses, "snapCMSMatchedLenses");
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        arrayList.addAll(CollectionsKt.mutableListOf(new yk.a[]{a.a()}));
        arrayList.addAll(snapCMSMatchedLenses);
        getViewModel().updateUnfilteredDisneyLenses(CollectionsKt.toList(arrayList));
        LensInfoDrawer lensInfoDrawer = this.lensInfoDrawer;
        DisneyCarouselView disneyCarouselView = null;
        if (lensInfoDrawer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lensInfoDrawer");
            lensInfoDrawer = null;
        }
        DisneyCarouselView disneyCarouselView2 = this.disneyCarouselView;
        if (disneyCarouselView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
        } else {
            disneyCarouselView = disneyCarouselView2;
        }
        lensInfoDrawer.setBottomSpace(disneyCarouselView.heightSpace());
        getViewModel().validateUserRestrictions();
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.ARPlusTutorialView.ARPlusTutorialListener
    @Nullable
    public View getLensesBubbleTargetView() {
        DisneyCarouselView disneyCarouselView = this.disneyCarouselView;
        DisneyCarouselView disneyCarouselView2 = null;
        if (disneyCarouselView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView = null;
        }
        int i = disneyCarouselView.isLastItemSelected() ? -1 : 1;
        DisneyCarouselView disneyCarouselView3 = this.disneyCarouselView;
        if (disneyCarouselView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView3 = null;
        }
        int iCurrentIndexItem = disneyCarouselView3.currentIndexItem() + i;
        DisneyCarouselView disneyCarouselView4 = this.disneyCarouselView;
        if (disneyCarouselView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
        } else {
            disneyCarouselView2 = disneyCarouselView4;
        }
        return disneyCarouselView2.getLensView(iCurrentIndexItem);
    }

    @NotNull
    public final g.c<Intent> getPermissionActivityResult() {
        g.c<Intent> cVar = this.permissionActivityResult;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionActivityResult");
        return null;
    }

    @NotNull
    public final PhotoPassSecretConfig getPhotoPassSecretConfig() {
        PhotoPassSecretConfig photoPassSecretConfig = this.photoPassSecretConfig;
        if (photoPassSecretConfig != null) {
            return photoPassSecretConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("photoPassSecretConfig");
        return null;
    }

    @NotNull
    public Rect getRectCarousel() {
        new Rect();
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        DisneyCarouselView disneyCarouselView = this.disneyCarouselView;
        FrameLayout frameLayout = null;
        if (disneyCarouselView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
            disneyCarouselView = null;
        }
        disneyCarouselView.getGlobalVisibleRect(rect2);
        FrameLayout frameLayout2 = this.arPlusLensFrame;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arPlusLensFrame");
        } else {
            frameLayout = frameLayout2;
        }
        frameLayout.getGlobalVisibleRect(rect);
        int i = rect.right;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return new Rect(resources.getDimensionPixelSize(R.dimen.lal_icon_large_margin_start), resources.getDimensionPixelSize(R.dimen.ar_plus_lent_bg_top_height) + resources.getDimensionPixelSize(R.dimen.ar_plus_lent_bg_top_extra_safe_margin), i - resources.getDimensionPixelSize(R.dimen.lal_icon_large_margin_top), rect2.top);
    }

    @NotNull
    public final RemoteConfiguration getRemoteConfiguration() {
        RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
        if (remoteConfiguration != null) {
            return remoteConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfiguration");
        return null;
    }

    @NotNull
    public final SharedPreferences getSharedPref() {
        SharedPreferences sharedPreferences = this.sharedPref;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPref");
        return null;
    }

    @NotNull
    public final UserInteractor getUserInteractor() {
        UserInteractor userInteractor = this.userInteractor;
        if (userInteractor != null) {
            return userInteractor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userInteractor");
        return null;
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public /* bridge */ void granted(@NotNull jm.f fVar) {
        super.granted(fVar);
    }

    public void initializeListeners() {
        showSnapIcon();
        setUpCaptureListener();
        startAccessibilityCameraEnable();
        updateEnabledIcons(true);
        ARPlusLensViewModel viewModel = getViewModel();
        ARPlusCameraScreenViewType aRPlusCameraScreenViewType = this.viewCameraScreenType;
        if (aRPlusCameraScreenViewType == null) {
            aRPlusCameraScreenViewType = ARPlusCameraScreenViewType.CAROUSEL;
        }
        viewModel.setScreenState(aRPlusCameraScreenViewType);
    }

    public void onClickInfoIcon(@NotNull String idLens, @NotNull String iconUri) {
        Intrinsics.checkNotNullParameter(idLens, "idLens");
        Intrinsics.checkNotNullParameter(iconUri, "iconUri");
        sendAnalyticsArPlus(AnalyticsTrackActions.AR_PLUS_LENS_MORE_INFO, AnalyticsTrackActions.STATE_AR_PLUS_LAL_CAMERA_LENS);
        getViewModel().showLensInfoView();
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.fragment.app.r activity = getActivity();
        Object applicationContext = activity != null ? activity.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_ar_plus_lens_fragment, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public void onDestroyView() {
        DisneyCarouselView disneyCarouselView = this.disneyCarouselView;
        if (disneyCarouselView != null) {
            if (disneyCarouselView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                disneyCarouselView = null;
            }
            disneyCarouselView.unregisterViewPagerCallback();
        }
        super.onDestroyView();
    }

    public void onResume() {
        super.onResume();
        validatePermissions();
    }

    public /* bridge */ void onSelectedLens(@NotNull String str, @NotNull String str2) {
        super.onSelectedLens(str, str2);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Serializable serializable;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(ARPlusLensActivity.PERMISSION_PARAM_ID, PERMISSION_DEFAULT_ID);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.permissionsID = string;
            Bundle arguments2 = getArguments();
            ARPlusCameraScreenViewType aRPlusCameraScreenViewType = null;
            if (arguments2 != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                    serializable = arguments2.getSerializable(ARPlusLensActivity.VIEW_TYPE, ARPlusCameraScreenViewType.class);
                } else {
                    Serializable serializable2 = arguments2.getSerializable(ARPlusLensActivity.VIEW_TYPE);
                    serializable = (ARPlusCameraScreenViewType) (serializable2 instanceof ARPlusCameraScreenViewType ? serializable2 : null);
                }
                aRPlusCameraScreenViewType = (ARPlusCameraScreenViewType) serializable;
            }
            this.viewCameraScreenType = aRPlusCameraScreenViewType;
        }
        setUpView(view);
        setUpAccessibility();
        setUpListeners();
        setUpObservers();
        initCamera();
        getViewModel().showLoaderView(true);
        getViewModel().initializeValidator();
        validateUnlockedLens();
        removeUnlockedLenses();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void selectLens(@NotNull yk.a disneyCarouselLens) throws NoWhenBranchMatchedException {
        ARPlusText aRPlusTextG;
        Intrinsics.checkNotNullParameter(disneyCarouselLens, "disneyCarouselLens");
        Context context = getContext();
        if (context != null) {
            DisneyCarouselView disneyCarouselView = this.disneyCarouselView;
            DisneyCarouselView disneyCarouselView2 = null;
            LensInfoDrawer lensInfoDrawer = null;
            if (disneyCarouselView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                disneyCarouselView = null;
            }
            String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getResources().getString(R.string.ar_plus_info_button_accessibility));
            DisneyLens disneyLensB = disneyCarouselLens.b();
            String str = String.format(strAsPhotoPassGlueText, Arrays.copyOf(new Object[]{(disneyLensB == null || (aRPlusTextG = disneyLensB.g()) == null) ? null : aRPlusTextG.a()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            disneyCarouselView.setInfoIconContentDescription(str);
            boolean zB = com.disney.wdpro.photopasscommons.ext.b.b(context);
            DisneyCarouselView disneyCarouselView3 = this.disneyCarouselView;
            if (disneyCarouselView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                disneyCarouselView3 = null;
            }
            int i = WhenMappings.$EnumSwitchMapping$2[ARPlusLensFragmentKt.resolveLensSelectionAction(zB, disneyCarouselView3.getShouldApplyLensAccessibility(), this.selectedLens, disneyCarouselLens).ordinal()];
            if (i == 1) {
                executeLens(disneyCarouselLens);
                return;
            }
            if (i == 2) {
                DisneyCarouselView disneyCarouselView4 = this.disneyCarouselView;
                if (disneyCarouselView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                } else {
                    disneyCarouselView2 = disneyCarouselView4;
                }
                disneyCarouselView2.takePhoto();
                return;
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            LensInfoDrawer lensInfoDrawer2 = this.lensInfoDrawer;
            if (lensInfoDrawer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lensInfoDrawer");
            } else {
                lensInfoDrawer = lensInfoDrawer2;
            }
            lensInfoDrawer.dismiss();
        }
    }

    public final void setAppVersionUtils(@NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.appVersionUtils = aVar;
    }

    public final void setBannerHelper(@NotNull PhotoPassBannerHelper photoPassBannerHelper) {
        Intrinsics.checkNotNullParameter(photoPassBannerHelper, "<set-?>");
        this.bannerHelper = photoPassBannerHelper;
    }

    public final void setPermissionActivityResult(@NotNull g.c<Intent> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.permissionActivityResult = cVar;
    }

    public final void setPhotoPassSecretConfig(@NotNull PhotoPassSecretConfig photoPassSecretConfig) {
        Intrinsics.checkNotNullParameter(photoPassSecretConfig, "<set-?>");
        this.photoPassSecretConfig = photoPassSecretConfig;
    }

    public final void setRemoteConfiguration(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<set-?>");
        this.remoteConfiguration = remoteConfiguration;
    }

    public final void setSharedPref(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPref = sharedPreferences;
    }

    public final void setUserInteractor(@NotNull UserInteractor userInteractor) {
        Intrinsics.checkNotNullParameter(userInteractor, "<set-?>");
        this.userInteractor = userInteractor;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.photopasslib.ar_plus.unlock.presentation.ui.ARPlusUnlockView.ARPlusUnlockListener
    public void unlockLens() throws NoWhenBranchMatchedException {
        yk.a aVarFindDisneyCarouselLensInLists = getViewModel().findDisneyCarouselLensInLists();
        if (aVarFindDisneyCarouselLensInLists != null) {
            getViewModel().unlockLens(aVarFindDisneyCarouselLensInLists);
            List<yk.a> mutableList = CollectionsKt.toMutableList(getViewModel().getFilteredDisneyLenses());
            mutableList.add(1, aVarFindDisneyCarouselLensInLists);
            DisneyCarouselView disneyCarouselView = null;
            if (getViewModel().getScreenState().getValue() == ARPlusCameraScreenViewType.CAROUSEL) {
                getViewModel().updateFilteredDisneyLenses(mutableList);
                DisneyCarouselView disneyCarouselView2 = this.disneyCarouselView;
                if (disneyCarouselView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                } else {
                    disneyCarouselView = disneyCarouselView2;
                }
                disneyCarouselView.updateLenses(mutableList);
                findAndSelectLens();
                return;
            }
            if (getViewModel().getScreenState().getValue() == ARPlusCameraScreenViewType.SINGLE_LENS) {
                DisneyCarouselView disneyCarouselView3 = this.disneyCarouselView;
                if (disneyCarouselView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselView");
                } else {
                    disneyCarouselView = disneyCarouselView3;
                }
                disneyCarouselView.updateLenses(CollectionsKt.mutableListOf(new yk.a[]{aVarFindDisneyCarouselLensInLists}));
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void updateLenses(@NotNull List<yk.a> lenses) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(lenses, "lenses");
        ArrayList arrayList = new ArrayList();
        arrayList.add(0, a.a());
        arrayList.addAll(lenses);
        getViewModel().updateFilteredDisneyLenses(CollectionsKt.toList(arrayList));
        updateDisneyCarousel(arrayList);
    }
}
