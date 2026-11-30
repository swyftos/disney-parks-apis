package com.disney.wdpro.photopasslib.gallery.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.f3;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.r0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopass.services.dto.CBGalleryBanner;
import com.disney.wdpro.photopass.services.dto.CBMissingPhotosBanner;
import com.disney.wdpro.photopass.services.dto.CBNavigationType;
import com.disney.wdpro.photopass.services.dto.CBNoPhotosScreen;
import com.disney.wdpro.photopass.services.dto.CBPhotoGalleryScreen;
import com.disney.wdpro.photopass.services.dto.CBPhotopassBanners;
import com.disney.wdpro.photopass.services.dto.CBPhotopassGalleryScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBText;
import com.disney.wdpro.photopass.services.model.PhotopassGalleryBannerType;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import com.disney.wdpro.photopasslib.databinding.GalleryFragmentBinding;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.domain.EntitlementUI;
import com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity;
import com.disney.wdpro.photopasslib.gallery.ui.filter.ui.PhotoPassGalleryFilterScreenKt;
import com.disney.wdpro.photopasslib.gallery.ui.filter.ui.PhotoPassGalleryFilterToolbarScreenKt;
import com.disney.wdpro.photopasslib.gallery.ui.menu.PhotoPassGalleryMenuKt;
import com.disney.wdpro.photopasslib.gallery.ui.model.ElementTransitionData;
import com.disney.wdpro.photopasslib.gallery.ui.model.EncounterUI;
import com.disney.wdpro.photopasslib.gallery.ui.model.GalleryUIModel;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.service.PhotoPassCacheRequestAction;
import com.disney.wdpro.photopasslib.ui.PhotoPassEntries;
import com.disney.wdpro.photopasslib.ui.accessibility.AccessibilityExtensionsKt;
import com.disney.wdpro.photopasslib.ui.cells.mediaitemui.MediaItemUICellDecoration;
import com.disney.wdpro.photopasslib.ui.cells.mediaitemui.TopMediaItemUICellDecoration;
import com.disney.wdpro.photopasslib.ui.cells.missingphotosbanner.MissingPhotosBanner;
import com.disney.wdpro.photopasslib.ui.cells.storybookbanner.GalleryBanner;
import com.disney.wdpro.photopasslib.ui.cells.storybookbanner.GalleryBannerKt;
import com.disney.wdpro.photopasslib.ui.extentions.FragmentKt;
import com.disney.wdpro.photopasslib.ui.pushNotification.PushPhotoPassContent;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassThemeKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBanner;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerView;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassNewRelic;
import com.disney.wdpro.photopasslib.util.PhotoPassEdgeToEdgeExt;
import com.disney.wdpro.photopasslib.util.universaladapter.PhotoPassAdapter;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWall;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.google.android.material.appbar.AppBarLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u009e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 Ò\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0004Ó\u0001Ò\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0007J\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0007J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0007J\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0007J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0007J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0007J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0007J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0007J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0007J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J#\u0010%\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\n2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010\u0007J\u000f\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010\u0007J\u000f\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010\u0007J\u000f\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010\u0007J\u0017\u0010,\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u001dH\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010\u0007J\u0019\u00101\u001a\u00020\b2\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0018H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\bH\u0002¢\u0006\u0004\b5\u0010\u0007J\u0017\u00106\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u001dH\u0002¢\u0006\u0004\b6\u0010-J\u000f\u00107\u001a\u00020\bH\u0002¢\u0006\u0004\b7\u0010\u0007J\u000f\u00108\u001a\u00020\bH\u0002¢\u0006\u0004\b8\u0010\u0007J\u000f\u00109\u001a\u00020\bH\u0002¢\u0006\u0004\b9\u0010\u0007J\u000f\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\b2\u0006\u0010=\u001a\u00020\u0018H\u0002¢\u0006\u0004\b>\u0010\u001aJ\u000f\u0010?\u001a\u00020\bH\u0002¢\u0006\u0004\b?\u0010\u0007J\u0017\u0010@\u001a\u00020\b2\u0006\u0010=\u001a\u00020\u0018H\u0002¢\u0006\u0004\b@\u0010\u001aJ\u0017\u0010B\u001a\u00020\b2\u0006\u0010A\u001a\u00020\u001fH\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020\b2\u0006\u0010D\u001a\u00020\nH\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\b2\u0006\u0010D\u001a\u00020\nH\u0002¢\u0006\u0004\bG\u0010FJ\u001f\u0010K\u001a\u00020\b2\u0006\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020\nH\u0002¢\u0006\u0004\bK\u0010LJ\u0019\u0010O\u001a\u00020\b2\b\u0010N\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\bO\u0010PJ-\u0010V\u001a\u0004\u0018\u00010U2\u0006\u0010R\u001a\u00020Q2\b\u0010T\u001a\u0004\u0018\u00010S2\b\u0010N\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\bV\u0010WJ!\u0010Y\u001a\u00020\b2\u0006\u0010X\u001a\u00020U2\b\u0010N\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\bY\u0010ZJ\u0015\u0010\\\u001a\b\u0012\u0004\u0012\u00020U0[H\u0016¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\bH\u0016¢\u0006\u0004\b^\u0010\u0007J\u000f\u0010_\u001a\u00020\bH\u0016¢\u0006\u0004\b_\u0010\u0007J)\u0010d\u001a\u00020\b2\u0006\u0010`\u001a\u00020\u001f2\u0006\u0010a\u001a\u00020\u001f2\b\u0010c\u001a\u0004\u0018\u00010bH\u0016¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\nH\u0016¢\u0006\u0004\bf\u0010gJ#\u0010k\u001a\u00020\b2\b\u0010i\u001a\u0004\u0018\u00010h2\b\u0010j\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\bk\u0010lJ\u0017\u0010n\u001a\u00020\b2\u0006\u0010m\u001a\u00020\nH\u0016¢\u0006\u0004\bn\u0010FJ\u001f\u0010k\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\bk\u0010\u000eJ\u001f\u0010o\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\bo\u0010\u000eJ\u000f\u0010p\u001a\u00020\bH\u0016¢\u0006\u0004\bp\u0010\u0007J\u000f\u0010q\u001a\u00020\bH\u0016¢\u0006\u0004\bq\u0010\u0007J\u000f\u0010r\u001a\u00020\bH\u0016¢\u0006\u0004\br\u0010\u0007J\u0019\u0010t\u001a\u00020\b2\b\u0010s\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bt\u0010FJ\u0017\u0010u\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bu\u0010vJ\u000f\u0010w\u001a\u00020\bH\u0016¢\u0006\u0004\bw\u0010\u0007J\u0019\u0010y\u001a\u00020\b2\b\u0010x\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\by\u0010FR#\u0010{\u001a\u00020z8\u0006@\u0006X\u0087.¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R*\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R*\u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R*\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R*\u0010\u0097\u0001\u001a\u00030\u0096\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R*\u0010\u009e\u0001\u001a\u00030\u009d\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R!\u0010©\u0001\u001a\u00030¤\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001R!\u0010¯\u0001\u001a\u00030ª\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001R#\u0010´\u0001\u001a\u0005\u0018\u00010°\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b±\u0001\u0010¬\u0001\u001a\u0006\b²\u0001\u0010³\u0001R\"\u0010¶\u0001\u001a\u0004\u0018\u00010\u00188BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bµ\u0001\u0010¬\u0001\u001a\u0006\b¶\u0001\u0010·\u0001R \u0010x\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b¸\u0001\u0010¬\u0001\u001a\u0005\b¹\u0001\u0010gR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001c\u0010º\u0001R \u0010¼\u0001\u001a\t\u0012\u0004\u0012\u00020h0»\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R \u0010¿\u0001\u001a\t\u0012\u0005\u0012\u00030¾\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010½\u0001R \u0010Á\u0001\u001a\t\u0012\u0005\u0012\u00030À\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010½\u0001R\u001c\u0010Ã\u0001\u001a\u0005\u0018\u00010Â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R \u0010Æ\u0001\u001a\t\u0012\u0005\u0012\u00030Å\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010½\u0001R\u0019\u0010Ç\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u001a\u0010Ê\u0001\u001a\u00030É\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u001a\u0010Í\u0001\u001a\u00030Ì\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u001a\u0010Ð\u0001\u001a\u00030Ï\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001¨\u0006Ô\u0001"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryFragmentActions;", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/c;", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/e;", "Lcom/disney/wdpro/support/bottombar/b0;", "<init>", "()V", "", "setUpFilterToolbarComposeView", "", "type", "uri", "handleGalleryBannerClick", "(Ljava/lang/String;Ljava/lang/String;)V", "setupUI", "setupAccesibilityHeading", "setupAdapters", "setupObservers", "setupClickListeners", "initGalleryData", "observableLiveData", "observableEntitlements", "observableVirtualPreviewWallLiveData", "", "navigateToVPW", "(Z)V", "Lcom/disney/wdpro/photopasslib/ui/pushNotification/PushPhotoPassContent;", "pushPhotoPassContent", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/GalleryUIModel;", "galleryModel", "", "getMediaPushPosition", "(Lcom/disney/wdpro/photopasslib/ui/pushNotification/PushPhotoPassContent;Lcom/disney/wdpro/photopasslib/gallery/ui/model/GalleryUIModel;)I", PhotoPassNewRelic.DownloadMetrics.GUEST_MEDIA_ID, "Lcom/disney/wdpro/photopasslib/gallery/ui/model/ElementTransitionData;", "elementTransitionData", "navigateToDetailView", "(Ljava/lang/String;Lcom/disney/wdpro/photopasslib/gallery/ui/model/ElementTransitionData;)V", "galleryBannerClicked", "missingPhotosBannerVisitSupportClicked", "checkPreferencesAndMakeRequest", "makeVPWRequestWDW", "payload", "processSuccessResponse", "(Lcom/disney/wdpro/photopasslib/gallery/ui/model/GalleryUIModel;)V", "addMissingPhotosBanner", "Lcom/disney/wdpro/photopass/services/model/PhotopassGalleryBannerType;", "bannerType", "addGalleryBanner", "(Lcom/disney/wdpro/photopass/services/model/PhotopassGalleryBannerType;)V", "canSendMissingPhotosAnalytics", "()Z", "sendMissingPhotosAnalytics", "navigateToPushMedia", "setupAttractionPreviewWallAlertView", "setupPullToRefresh", "setupGalleryRecycler", "Lcom/google/android/material/appbar/AppBarLayout$h;", "setupAppBarOffsetListener", "()Lcom/google/android/material/appbar/AppBarLayout$h;", "flag", "showEmptyView", "dismissLoaders", "setProgressWheelLoaderVisibility", "items", "sendTrackStateGallery", "(I)V", "action", "sendTrackActionVPWEntryPoint", "(Ljava/lang/String;)V", "sendTrackActionVPWAlertEvents", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "analytics", "state", "sendAnalytics", "(Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "getInsetTargetViews", "()Ljava/util/List;", "scrollToPosition", "onResume", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/j;", "item", "id", "onCellClicked", "(Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/j;Ljava/lang/Integer;)V", "navigateTo", "onCellRowClicked", "onCtaClicked", "processLinkedPhotos", "processPurchasedPhotos", "processVirtualPreviewWall", "ticketsPassesSuccessMessage", "processLinkedTicketsPasses", "showPushContent", "(Lcom/disney/wdpro/photopasslib/ui/pushNotification/PushPhotoPassContent;)V", "processPaywallActions", "extensionSuccessMessage", "processExpirationExtension", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "photoPassSecretConfig", "Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "getPhotoPassSecretConfig", "()Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "setPhotoPassSecretConfig", "(Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;)V", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "servicesConfig", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "getServicesConfig", "()Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "setServicesConfig", "(Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;)V", "Lcom/disney/wdpro/photopasslib/databinding/GalleryFragmentBinding;", "binding$delegate", "Lcom/disney/wdpro/photopasscommons/ext/i;", "getBinding", "()Lcom/disney/wdpro/photopasslib/databinding/GalleryFragmentBinding;", "binding", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel;", "galleryViewModel$delegate", "Lkotlin/Lazy;", "getGalleryViewModel", "()Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel;", "galleryViewModel", "Lcom/disney/wdpro/photopasslib/ui/PhotoPassEntries;", "flowCode$delegate", "getFlowCode", "()Lcom/disney/wdpro/photopasslib/ui/PhotoPassEntries;", "flowCode", "isLinkedTicketPasses$delegate", "isLinkedTicketPasses", "()Ljava/lang/Boolean;", "extensionSuccessMessage$delegate", "getExtensionSuccessMessage", "Lcom/disney/wdpro/photopasslib/ui/pushNotification/PushPhotoPassContent;", "", "gridRecyclerItems", "Ljava/util/List;", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/EncounterUI;", "encounterUIList", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", PhotoPassDetailViewActivity.KEY_ENTITLEMENTS, "Lcom/disney/wdpro/photopass/services/dto/CBPhotopassGalleryScreenDocument;", "cbPhotopassGalleryScreenDocument", "Lcom/disney/wdpro/photopass/services/dto/CBPhotopassGalleryScreenDocument;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "attractionPreviewWallItems", "encounterSize", "I", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryFragment$HeaderStatus;", "headerStatus", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryFragment$HeaderStatus;", "Lcom/disney/wdpro/photopasslib/util/universaladapter/PhotoPassAdapter;", "gridAdapter", "Lcom/disney/wdpro/photopasslib/util/universaladapter/PhotoPassAdapter;", "Landroidx/recyclerview/widget/StaggeredGridLayoutManager;", "getGridLayout", "Landroidx/recyclerview/widget/StaggeredGridLayoutManager;", "Companion", "HeaderStatus", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGalleryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryFragment.kt\ncom/disney/wdpro/photopasslib/gallery/ui/GalleryFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 5 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$1\n*L\n1#1,948:1\n360#2,7:949\n774#2:957\n865#2,2:958\n1#3:956\n23#4,3:960\n26#4:964\n23#5:963\n*S KotlinDebug\n*F\n+ 1 GalleryFragment.kt\ncom/disney/wdpro/photopasslib/gallery/ui/GalleryFragment\n*L\n197#1:949,7\n662#1:957\n662#1:958,2\n133#1:960,3\n133#1:964\n133#1:963\n*E\n"})
public final class GalleryFragment extends com.disney.wdpro.commons.f implements GalleryFragmentActions, com.disney.wdpro.photopasscommons.ext.ui.universaladapter.c, com.disney.wdpro.photopasscommons.ext.ui.universaladapter.e, com.disney.wdpro.support.bottombar.b0 {
    public static final float GALLERY_GRID_INNER_MARGIN = 8.0f;
    public static final float GALLERY_GRID_OUTER_MARGIN = 16.0f;
    public static final float GALLERY_GRID_TOP_MARGIN_DLR = 16.0f;
    public static final int POSITION_TO_ADD_BANNER_HELPER = 100;
    public static final int POSITION_TO_ADD_GALLERY_BANNER_HELPER = 0;
    public static final long SCROLL_PUSH_MEDIA_DELAY_MILLIS = 250;
    public static final int SPAN_COUNT = 2;
    public static final int VISIBLE_ITEM_POSITION_FOR_SPAN_INVALIDATION = 3;

    @Nullable
    private static String currentGuestMediaIdForTransition;
    private static GalleryActivityActions galleryActivityActions;

    @Nullable
    private CBPhotopassGalleryScreenDocument cbPhotopassGalleryScreenDocument;
    private int encounterSize;
    private PhotoPassAdapter gridAdapter;
    private HeaderStatus headerStatus;

    @Inject
    public PhotoPassSecretConfig photoPassSecretConfig;

    @Nullable
    private PushPhotoPassContent pushPhotoPassContent;

    @Inject
    public RemoteConfiguration remoteConfiguration;

    @Inject
    public PhotoPassServicesConfig servicesConfig;

    @Inject
    public SharedPreferences sharedPreferences;

    @Inject
    public com.disney.wdpro.commons.x time;

    @Inject
    public u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(GalleryFragment.class, "binding", "getBinding()Lcom/disney/wdpro/photopasslib/databinding/GalleryFragmentBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final com.disney.wdpro.photopasscommons.ext.i binding = com.disney.wdpro.photopasscommons.ext.g.b(this, GalleryFragment$binding$2.INSTANCE);

    /* JADX INFO: renamed from: galleryViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy galleryViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.p0
        public final Object invoke() {
            return GalleryFragment.galleryViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: flowCode$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flowCode = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.k
        public final Object invoke() {
            return GalleryFragment.flowCode_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: isLinkedTicketPasses$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isLinkedTicketPasses = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.l
        public final Object invoke() {
            return GalleryFragment.isLinkedTicketPasses_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: extensionSuccessMessage$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy extensionSuccessMessage = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.m
        public final Object invoke() {
            return GalleryFragment.extensionSuccessMessage_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private List<com.disney.wdpro.photopasscommons.ext.ui.universaladapter.j> gridRecyclerItems = new ArrayList();

    @NotNull
    private List<EncounterUI> encounterUIList = CollectionsKt.emptyList();

    @NotNull
    private List<EntitlementUI> entitlements = CollectionsKt.emptyList();

    @NotNull
    private List<AttractionPreviewWall> attractionPreviewWallItems = CollectionsKt.emptyList();

    @NotNull
    private StaggeredGridLayoutManager getGridLayout = new StaggeredGridLayoutManager(2, 1);

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryFragment$Companion;", "", "<init>", "()V", "POSITION_TO_ADD_BANNER_HELPER", "", "POSITION_TO_ADD_GALLERY_BANNER_HELPER", "SCROLL_PUSH_MEDIA_DELAY_MILLIS", "", "SPAN_COUNT", "GALLERY_GRID_OUTER_MARGIN", "", "GALLERY_GRID_INNER_MARGIN", "GALLERY_GRID_TOP_MARGIN_DLR", "VISIBLE_ITEM_POSITION_FOR_SPAN_INVALIDATION", "galleryActivityActions", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryActivityActions;", "currentGuestMediaIdForTransition", "", "getCurrentGuestMediaIdForTransition$photopass_release", "()Ljava/lang/String;", "setCurrentGuestMediaIdForTransition$photopass_release", "(Ljava/lang/String;)V", "newInstance", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryFragment;", "params", "Landroid/os/Bundle;", "activityActions", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGalleryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryFragment.kt\ncom/disney/wdpro/photopasslib/gallery/ui/GalleryFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,948:1\n1#2:949\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final String getCurrentGuestMediaIdForTransition$photopass_release() {
            return GalleryFragment.currentGuestMediaIdForTransition;
        }

        @NotNull
        public final GalleryFragment newInstance(@NotNull Bundle params, @NotNull GalleryActivityActions activityActions) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(activityActions, "activityActions");
            GalleryFragment.galleryActivityActions = activityActions;
            GalleryFragment galleryFragment = new GalleryFragment();
            galleryFragment.setArguments(params);
            return galleryFragment;
        }

        public final void setCurrentGuestMediaIdForTransition$photopass_release(@Nullable String str) {
            GalleryFragment.currentGuestMediaIdForTransition = str;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryFragment$HeaderStatus;", "", "<init>", "(Ljava/lang/String;I)V", "COLLAPSED", "EXPANDED", "BETWEEN", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum HeaderStatus {
        COLLAPSED,
        EXPANDED,
        BETWEEN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<HeaderStatus> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhotoPassEntries.values().length];
            try {
                iArr[PhotoPassEntries.LINKING_FLOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPassEntries.PURCHASE_FLOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhotoPassEntries.VIRTUAL_PREVIEW_WALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PhotoPassEntries.EXTENSION_SCREEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.ui.GalleryFragment$observableLiveData$5, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        AnonymousClass5(Object obj) {
            super(1, obj, GalleryFragment.class, "navigateToVPW", "navigateToVPW(Z)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            ((GalleryFragment) ((CallableReference) this).receiver).navigateToVPW(z);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void addGalleryBanner(PhotopassGalleryBannerType bannerType) throws NoWhenBranchMatchedException {
        CBPhotoGalleryScreen photoGalleryScreen;
        CBPhotopassBanners documentContent = null;
        if (bannerType != null) {
            CBPhotopassGalleryScreenDocument cBPhotopassGalleryScreenDocument = this.cbPhotopassGalleryScreenDocument;
            if (cBPhotopassGalleryScreenDocument != null && (photoGalleryScreen = cBPhotopassGalleryScreenDocument.getPhotoGalleryScreen()) != null) {
                documentContent = photoGalleryScreen.getBanners();
            }
            documentContent = GalleryBannerKt.getDocumentContent(bannerType, documentContent);
        }
        if (documentContent != null) {
            this.gridRecyclerItems.add(0, documentContent);
        }
    }

    private final void addMissingPhotosBanner() {
        CBPhotoGalleryScreen photoGalleryScreen;
        CBMissingPhotosBanner missingPhotosBanner;
        int size;
        CBPhotopassGalleryScreenDocument cBPhotopassGalleryScreenDocument = this.cbPhotopassGalleryScreenDocument;
        if (cBPhotopassGalleryScreenDocument == null || (photoGalleryScreen = cBPhotopassGalleryScreenDocument.getPhotoGalleryScreen()) == null || (missingPhotosBanner = photoGalleryScreen.getMissingPhotosBanner()) == null) {
            return;
        }
        if (this.gridRecyclerItems.size() >= 100) {
            Iterable iterableWithIndex = CollectionsKt.withIndex(this.gridRecyclerItems);
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterableWithIndex) {
                if (((IndexedValue) obj).getValue() instanceof MediaItemUI) {
                    arrayList.add(obj);
                }
            }
            IndexedValue indexedValue = (IndexedValue) CollectionsKt.getOrNull(arrayList, 99);
            size = indexedValue != null ? indexedValue.getIndex() + 1 : this.gridRecyclerItems.size();
        } else {
            size = this.gridRecyclerItems.size();
        }
        this.gridRecyclerItems.add(size, new MissingPhotosBanner(missingPhotosBanner));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean canSendMissingPhotosAnalytics() {
        StaggeredGridLayoutManager layoutManager = getBinding().galleryContentRecycler.galleryRecyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
        StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager;
        int[] iArrW = staggeredGridLayoutManager.w((int[]) null);
        Intrinsics.checkNotNullExpressionValue(iArrW, "findLastCompletelyVisibleItemPositions(...)");
        int iFirst = ArraysKt.first(iArrW);
        if (iFirst != -1 && iFirst < this.gridRecyclerItems.size()) {
            int[] iArrW2 = staggeredGridLayoutManager.w((int[]) null);
            Intrinsics.checkNotNullExpressionValue(iArrW2, "findLastCompletelyVisibleItemPositions(...)");
            if (ArraysKt.first(iArrW2) > 0) {
                List<com.disney.wdpro.photopasscommons.ext.ui.universaladapter.j> list = this.gridRecyclerItems;
                int[] iArrW3 = staggeredGridLayoutManager.w((int[]) null);
                Intrinsics.checkNotNullExpressionValue(iArrW3, "findLastCompletelyVisibleItemPositions(...)");
                if (list.get(ArraysKt.first(iArrW3)) instanceof MissingPhotosBanner) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void checkPreferencesAndMakeRequest() {
        setProgressWheelLoaderVisibility(true);
        getGalleryViewModel().getGuestMediaAndEntitlements(PhotoPassCacheRequestAction.FORCE_INVALIDATE_CACHE);
    }

    private final void dismissLoaders() {
        setProgressWheelLoaderVisibility(false);
        if (getBinding().galleryPullToRefresh.isRefreshing()) {
            getBinding().galleryPullToRefresh.refreshComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String extensionSuccessMessage_delegate$lambda$0(GalleryFragment galleryFragment) {
        Bundle arguments = galleryFragment.getArguments();
        if (arguments != null) {
            return arguments.getString(PhotoPassExtensionsUtils.EXTENSION_SUCCESS_MESSAGE, "");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoPassEntries flowCode_delegate$lambda$0(GalleryFragment galleryFragment) {
        Bundle arguments = galleryFragment.getArguments();
        return (PhotoPassEntries) (arguments != null ? arguments.getSerializable(PhotoPassExtensionsUtils.PHOTO_PASS_FLOW) : null);
    }

    private final void galleryBannerClicked() {
        CBPhotoGalleryScreen photoGalleryScreen;
        CBGalleryBanner storybookBanner;
        CBPhotopassGalleryScreenDocument cBPhotopassGalleryScreenDocument = this.cbPhotopassGalleryScreenDocument;
        if (cBPhotopassGalleryScreenDocument == null || (photoGalleryScreen = cBPhotopassGalleryScreenDocument.getPhotoGalleryScreen()) == null || (storybookBanner = photoGalleryScreen.getStorybookBanner()) == null) {
            return;
        }
        CBAnalytics analytics = storybookBanner.getAnalytics();
        if (analytics != null) {
            ((com.disney.wdpro.commons.f) this).analyticsHelper.l(new com.disney.wdpro.analytics.m.a(analytics.getAction()).a(analytics.getData()).d());
        }
        String deeplink = storybookBanner.getDeeplink();
        if (deeplink != null) {
            GalleryActivityActions galleryActivityActions2 = galleryActivityActions;
            if (galleryActivityActions2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("galleryActivityActions");
                galleryActivityActions2 = null;
            }
            galleryActivityActions2.navigateToDeepLinkFromActivity(deeplink);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GalleryViewModel galleryViewModel_delegate$lambda$0(GalleryFragment galleryFragment) {
        androidx.fragment.app.r rVarRequireActivity = galleryFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (GalleryViewModel) v1.f(rVarRequireActivity, galleryFragment.getViewModelFactory()).a(GalleryViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GalleryFragmentBinding getBinding() {
        return (GalleryFragmentBinding) this.binding.c(this, $$delegatedProperties[0]);
    }

    private final String getExtensionSuccessMessage() {
        return (String) this.extensionSuccessMessage.getValue();
    }

    private final PhotoPassEntries getFlowCode() {
        return (PhotoPassEntries) this.flowCode.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GalleryViewModel getGalleryViewModel() {
        return (GalleryViewModel) this.galleryViewModel.getValue();
    }

    private final int getMediaPushPosition(PushPhotoPassContent pushPhotoPassContent, GalleryUIModel galleryModel) {
        Iterator<T> it = galleryModel.getMediaItems().iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (Intrinsics.areEqual(pushPhotoPassContent.getEncounterId(), ((MediaItemUI) it.next()).getEncounterId())) {
                return i;
            }
            i = i2;
        }
        return 0;
    }

    private final void handleGalleryBannerClick(String type, String uri) {
        if (isAdded()) {
            if (Intrinsics.areEqual(type, CBNavigationType.PHONE_NUMBER.getValue())) {
                startActivity(new Intent("android.intent.action.DIAL", Uri.parse(uri)));
                return;
            }
            if (Intrinsics.areEqual(type, CBNavigationType.URL.getValue())) {
                GalleryActivityActions galleryActivityActions2 = galleryActivityActions;
                if (galleryActivityActions2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("galleryActivityActions");
                    galleryActivityActions2 = null;
                }
                galleryActivityActions2.navigateToDeepLinkFromActivity(uri);
            }
        }
    }

    private final void initGalleryData() {
        PhotoPassEntries flowCode = getFlowCode();
        if (flowCode != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[flowCode.ordinal()];
            if (i == 1) {
                processLinkedPhotos();
            } else if (i == 2) {
                processPurchasedPhotos();
            } else if (i == 3) {
                processVirtualPreviewWall();
            } else if (i == 4) {
                processExpirationExtension(getExtensionSuccessMessage());
            }
        }
        PushPhotoPassContent pushPhotoPassContent = this.pushPhotoPassContent;
        if (pushPhotoPassContent != null) {
            showPushContent(pushPhotoPassContent);
        }
        if (getFlowCode() == null && this.pushPhotoPassContent == null) {
            checkPreferencesAndMakeRequest();
            makeVPWRequestWDW();
        }
    }

    private final Boolean isLinkedTicketPasses() {
        return (Boolean) this.isLinkedTicketPasses.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean isLinkedTicketPasses_delegate$lambda$0(GalleryFragment galleryFragment) {
        Bundle arguments = galleryFragment.getArguments();
        if (arguments != null) {
            return Boolean.valueOf(arguments.getBoolean(PhotoPassExtensionsUtils.PAYWALL_SHOW_LINK_SUCCESSFUL, false));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void makeVPWRequestWDW() {
        if (PhotoPassExtensionsUtils.isVPWEnabled(getPhotoPassSecretConfig(), getRemoteConfiguration()) && getServicesConfig().getParkAffiliation() == PhotoPassPark.WDW) {
            getGalleryViewModel().getVirtualPreviewWallItems(PhotoPassCacheRequestAction.FORCE_INVALIDATE_CACHE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void missingPhotosBannerVisitSupportClicked() {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.l(new com.disney.wdpro.analytics.m.a(AnalyticsTrackActions.TRACK_ACTION_MISSING_PHOTOS).c("link.category", AnalyticsTrackActions.TRACK_LINK_CATEGORY_GALLERY).d());
        GalleryActivityActions galleryActivityActions2 = galleryActivityActions;
        if (galleryActivityActions2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("galleryActivityActions");
            galleryActivityActions2 = null;
        }
        galleryActivityActions2.navigateToMissingPhotosSupport();
    }

    private final void navigateToDetailView(String guestMediaId, ElementTransitionData elementTransitionData) {
        GalleryActivityActions galleryActivityActions2 = galleryActivityActions;
        if (galleryActivityActions2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("galleryActivityActions");
            galleryActivityActions2 = null;
        }
        galleryActivityActions2.navigateToDetailView(this, guestMediaId, elementTransitionData);
    }

    static /* synthetic */ void navigateToDetailView$default(GalleryFragment galleryFragment, String str, ElementTransitionData elementTransitionData, int i, Object obj) {
        if ((i & 2) != 0) {
            elementTransitionData = null;
        }
        galleryFragment.navigateToDetailView(str, elementTransitionData);
    }

    private final void navigateToPushMedia(GalleryUIModel payload) {
        PushPhotoPassContent pushPhotoPassContent = this.pushPhotoPassContent;
        if (pushPhotoPassContent != null) {
            final int mediaPushPosition = getMediaPushPosition(pushPhotoPassContent, payload);
            getBinding().galleryContentRecycler.galleryRecyclerView.postDelayed(new Runnable() { // from class: com.disney.wdpro.photopasslib.gallery.ui.z
                @Override // java.lang.Runnable
                public final void run() {
                    GalleryFragment.navigateToPushMedia$lambda$0$0(this.a, mediaPushPosition);
                }
            }, 250L);
            String mediaId = pushPhotoPassContent.getMediaId();
            if (mediaId != null) {
                navigateToDetailView$default(this, mediaId, null, 2, null);
            }
        }
        this.pushPhotoPassContent = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void navigateToPushMedia$lambda$0$0(GalleryFragment galleryFragment, int i) {
        if (FragmentKt.canSafelyAccessView(galleryFragment)) {
            galleryFragment.getBinding().galleryContentRecycler.galleryRecyclerView.smoothScrollToPosition(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToVPW(boolean navigateToVPW) {
        if (navigateToVPW) {
            sendTrackActionVPWAlertEvents(AnalyticsTrackActions.TRACK_PHOTO_PASS_VPW_CLAIM);
            GalleryActivityActions galleryActivityActions2 = galleryActivityActions;
            if (galleryActivityActions2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("galleryActivityActions");
                galleryActivityActions2 = null;
            }
            galleryActivityActions2.navigateToAttractionPreviewWall(this);
        }
    }

    private final void observableEntitlements() {
        getGalleryViewModel().getEntitlementSuccessLiveData().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.k0
            public final void onChanged(Object obj) {
                GalleryFragment.observableEntitlements$lambda$0(this.a, (List) obj);
            }
        });
        getGalleryViewModel().getEntitlementErrorLiveData().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.l0
            public final void onChanged(Object obj) {
                GalleryFragment.observableEntitlements$lambda$1(this.a, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observableEntitlements$lambda$0(GalleryFragment galleryFragment, List list) {
        Intrinsics.checkNotNull(list);
        galleryFragment.entitlements = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observableEntitlements$lambda$1(GalleryFragment galleryFragment, String str) {
        View view = galleryFragment.getView();
        if (view != null) {
            PhotoPassBanner.INSTANCE.make(view).setMessage(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(galleryFragment.getString(R.string.pp_media_list_load_error))).autoDismissable(false).isCancelable(true).show();
        }
    }

    private final void observableLiveData() {
        getGalleryViewModel().getGallerySuccessLiveData().observe(getViewLifecycleOwner(), new GalleryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.e0
            public final Object invoke(Object obj) {
                return GalleryFragment.observableLiveData$lambda$0(this.a, (GalleryUIModel) obj);
            }
        }));
        getGalleryViewModel().getGalleryErrorLiveData().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.g0
            public final void onChanged(Object obj) {
                GalleryFragment.observableLiveData$lambda$1(this.a, (String) obj);
            }
        });
        getGalleryViewModel().getMediasFiltered().observe(getViewLifecycleOwner(), new GalleryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.h0
            public final Object invoke(Object obj) {
                return GalleryFragment.observableLiveData$lambda$2(this.a, (List) obj);
            }
        }));
        getGalleryViewModel().getShowLoader().observe(getViewLifecycleOwner(), new GalleryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.i0
            public final Object invoke(Object obj) {
                return GalleryFragment.observableLiveData$lambda$3(this.a, (Boolean) obj);
            }
        }));
        com.disney.wdpro.photopasscommons.ext.d.b(this, getGalleryViewModel().getNavigateToVPW(), new AnonymousClass5(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observableLiveData$lambda$0(GalleryFragment galleryFragment, GalleryUIModel galleryUIModel) {
        Intrinsics.checkNotNull(galleryUIModel);
        galleryFragment.processSuccessResponse(galleryUIModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observableLiveData$lambda$1(GalleryFragment galleryFragment, String str) {
        if (FragmentKt.canSafelyAccessView(galleryFragment)) {
            galleryFragment.dismissLoaders();
            View view = galleryFragment.getView();
            if (view != null) {
                PhotoPassBanner.INSTANCE.make(view).setMessage(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(galleryFragment.getString(R.string.pp_media_list_load_error))).autoDismissable(false).isCancelable(true).show();
            }
            RecyclerView.h adapter = galleryFragment.getBinding().galleryContentRecycler.galleryRecyclerView.getAdapter();
            Integer numValueOf = adapter != null ? Integer.valueOf(adapter.getItemCount()) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                galleryFragment.showEmptyView(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observableLiveData$lambda$2(final GalleryFragment galleryFragment, final List list) {
        if (!FragmentKt.canSafelyAccessView(galleryFragment)) {
            return Unit.INSTANCE;
        }
        galleryFragment.getBinding().galleryContentRecycler.galleryRecyclerView.post(new Runnable() { // from class: com.disney.wdpro.photopasslib.gallery.ui.s
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // java.lang.Runnable
            public final void run() throws NoWhenBranchMatchedException {
                GalleryFragment.observableLiveData$lambda$2$0(this.a, list);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void observableLiveData$lambda$2$0(final GalleryFragment galleryFragment, List list) throws NoWhenBranchMatchedException {
        if (FragmentKt.canSafelyAccessView(galleryFragment)) {
            galleryFragment.gridRecyclerItems.clear();
            List<com.disney.wdpro.photopasscommons.ext.ui.universaladapter.j> list2 = galleryFragment.gridRecyclerItems;
            Intrinsics.checkNotNull(list);
            List list3 = list;
            list2.addAll(list3);
            androidx.recyclerview.widget.r rVar = null;
            if (list3.isEmpty()) {
                galleryFragment.showEmptyView(true);
            } else {
                galleryFragment.showEmptyView(false);
                if (galleryFragment.getServicesConfig().getParkAffiliation() == PhotoPassPark.WDW) {
                    GalleryUIModel galleryUIModel = (GalleryUIModel) galleryFragment.getGalleryViewModel().getGallerySuccessLiveData().getValue();
                    galleryFragment.addGalleryBanner(galleryUIModel != null ? galleryUIModel.getBannerType() : null);
                }
                galleryFragment.addMissingPhotosBanner();
            }
            galleryFragment.getGalleryViewModel().handleButtonsState(galleryFragment.encounterUIList.size());
            androidx.recyclerview.widget.r rVar2 = galleryFragment.gridAdapter;
            if (rVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridAdapter");
            } else {
                rVar = rVar2;
            }
            rVar.submitList(CollectionsKt.toList(galleryFragment.gridRecyclerItems), new Runnable() { // from class: com.disney.wdpro.photopasslib.gallery.ui.v
                @Override // java.lang.Runnable
                public final void run() {
                    GalleryFragment.observableLiveData$lambda$2$0$0(this.a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observableLiveData$lambda$2$0$0(final GalleryFragment galleryFragment) {
        galleryFragment.getBinding().galleryContentRecycler.galleryRecyclerView.post(new Runnable() { // from class: com.disney.wdpro.photopasslib.gallery.ui.b0
            @Override // java.lang.Runnable
            public final void run() {
                GalleryFragment.observableLiveData$lambda$2$0$0$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observableLiveData$lambda$2$0$0$0(GalleryFragment galleryFragment) {
        if (galleryFragment.getView() == null) {
            return;
        }
        galleryFragment.getGridLayout.scrollToPositionWithOffset(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observableLiveData$lambda$3(GalleryFragment galleryFragment, Boolean bool) {
        if (!FragmentKt.canSafelyAccessView(galleryFragment)) {
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNull(bool);
        galleryFragment.setProgressWheelLoaderVisibility(bool.booleanValue());
        if (!bool.booleanValue()) {
            galleryFragment.dismissLoaders();
        }
        return Unit.INSTANCE;
    }

    private final void observableVirtualPreviewWallLiveData() {
        getGalleryViewModel().getVpwSuccessLiveData().observe(getViewLifecycleOwner(), new GalleryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.c0
            public final Object invoke(Object obj) {
                return GalleryFragment.observableVirtualPreviewWallLiveData$lambda$0(this.a, (List) obj);
            }
        }));
        getGalleryViewModel().getVpwErrorLiveData().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.d0
            public final void onChanged(Object obj) {
                GalleryFragment.observableVirtualPreviewWallLiveData$lambda$1(this.a, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observableVirtualPreviewWallLiveData$lambda$0(final GalleryFragment galleryFragment, List list) {
        if (!FragmentKt.canSafelyAccessView(galleryFragment)) {
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNull(list);
        galleryFragment.attractionPreviewWallItems = list;
        if (!PhotoPassExtensionsUtils.isVPWEnabled(galleryFragment.getPhotoPassSecretConfig(), galleryFragment.getRemoteConfiguration()) || galleryFragment.attractionPreviewWallItems.isEmpty()) {
            galleryFragment.sendTrackActionVPWEntryPoint(AnalyticsTrackActions.PHOTO_PASS_NO_VPW_NOTIFICATION);
        } else {
            galleryFragment.getBinding().attractionPreviewWallAlertView.setFocusable(true);
            galleryFragment.getBinding().attractionPreviewWallAlertView.post(new Runnable() { // from class: com.disney.wdpro.photopasslib.gallery.ui.a0
                @Override // java.lang.Runnable
                public final void run() {
                    GalleryFragment.observableVirtualPreviewWallLiveData$lambda$0$0(this.a);
                }
            });
            galleryFragment.sendTrackActionVPWEntryPoint(AnalyticsTrackActions.PHOTO_PASS_VPW_NOTIFICATION);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observableVirtualPreviewWallLiveData$lambda$0$0(GalleryFragment galleryFragment) {
        if (FragmentKt.canSafelyAccessView(galleryFragment)) {
            galleryFragment.getBinding().attractionPreviewWallAlertView.showFABButton();
            GalleryActivityActions galleryActivityActions2 = galleryActivityActions;
            if (galleryActivityActions2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("galleryActivityActions");
                galleryActivityActions2 = null;
            }
            galleryActivityActions2.navigateToVPWConfirmationDialog(galleryFragment.attractionPreviewWallItems);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observableVirtualPreviewWallLiveData$lambda$1(GalleryFragment galleryFragment, String str) {
        galleryFragment.getBinding().attractionPreviewWallAlertView.concealAnimatedAlertWithFabView();
    }

    private final void processSuccessResponse(GalleryUIModel payload) {
        if (FragmentKt.canSafelyAccessView(this)) {
            List<EncounterUI> encountersUI = payload.getEncountersUI();
            this.encounterUIList = encountersUI;
            this.encounterSize = encountersUI.size();
            getGalleryViewModel().handleButtonsState(this.encounterSize);
            if (!this.encounterUIList.isEmpty()) {
                navigateToPushMedia(payload);
            }
            sendTrackStateGallery(this.encounterSize);
        }
    }

    private final void sendAnalytics(CBAnalytics analytics, String state) {
        com.disney.wdpro.analytics.m mVarD = new com.disney.wdpro.analytics.m.a(analytics.getAction()).a(analytics.getData()).d();
        ((com.disney.wdpro.commons.f) this).analyticsHelper.l(mVarD);
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d(state, GalleryFragment.class.getSimpleName(), mVarD.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendMissingPhotosAnalytics() {
        CBPhotoGalleryScreen photoGalleryScreen;
        CBAnalytics screenAnalytics;
        CBPhotopassGalleryScreenDocument cBPhotopassGalleryScreenDocument = this.cbPhotopassGalleryScreenDocument;
        if (cBPhotopassGalleryScreenDocument == null || (photoGalleryScreen = cBPhotopassGalleryScreenDocument.getPhotoGalleryScreen()) == null || (screenAnalytics = photoGalleryScreen.getScreenAnalytics()) == null) {
            return;
        }
        sendAnalytics(screenAnalytics, AnalyticsTrackActions.TRACK_STATE_PHOTO_PASS_HOME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendTrackActionVPWAlertEvents(String action) {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.l(new com.disney.wdpro.analytics.m.a(action).c("link.category", AnalyticsTrackActions.PHOTOPASS_GALLERY).d());
    }

    private final void sendTrackActionVPWEntryPoint(String action) {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.l(new com.disney.wdpro.analytics.m.a(action).c(AnalyticsTrackActions.PHOTO_PASS_SCREEN_VARIANT, action).d());
    }

    private final void sendTrackStateGallery(int items) {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d(items == 0 ? AnalyticsTrackActions.TRACK_STATE_PHOTO_PASS_HOME : AnalyticsTrackActions.TRACK_STATE_PHOTO_PASS_GALLERY, GalleryFragment.class.getSimpleName(), new com.disney.wdpro.analytics.m.a(AnalyticsTrackActions.PHOTOPASS_CATEGORY).c("view.type", AnalyticsTrackActions.TRACK_GALLERY_2UP).d().b());
    }

    private final void setProgressWheelLoaderVisibility(boolean flag) {
        getBinding().galleryLoader.setVisibility(flag ? 0 : 8);
    }

    private final void setUpFilterToolbarComposeView() {
        ComposeView composeView = getBinding().photoPassGalleryToolbar.filterComposeView;
        f3.d dVar = f3.d.b;
        composeView.setViewCompositionStrategy(dVar);
        composeView.setContent(v1.v.c(-1713870388, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.w
            public final Object invoke(Object obj, Object obj2) {
                return GalleryFragment.setUpFilterToolbarComposeView$lambda$0$0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }));
        ComposeView composeView2 = getBinding().menuComposeView;
        composeView2.setViewCompositionStrategy(dVar);
        composeView2.setContent(v1.v.c(2053103733, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.x
            public final Object invoke(Object obj, Object obj2) {
                return GalleryFragment.setUpFilterToolbarComposeView$lambda$1$0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }));
        ComposeView composeView3 = getBinding().filterDrawerComposeView;
        composeView3.setViewCompositionStrategy(dVar);
        composeView3.setContent(v1.v.c(-2097453868, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.y
            public final Object invoke(Object obj, Object obj2) {
                return GalleryFragment.setUpFilterToolbarComposeView$lambda$2$0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpFilterToolbarComposeView$lambda$0$0(final GalleryFragment galleryFragment, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1713870388, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.GalleryFragment.setUpFilterToolbarComposeView.<anonymous>.<anonymous> (GalleryFragment.kt:211)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, v1.v.e(-180501439, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.m0
                public final Object invoke(Object obj, Object obj2) {
                    return GalleryFragment.setUpFilterToolbarComposeView$lambda$0$0$0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpFilterToolbarComposeView$lambda$0$0$0(GalleryFragment galleryFragment, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-180501439, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.GalleryFragment.setUpFilterToolbarComposeView.<anonymous>.<anonymous>.<anonymous> (GalleryFragment.kt:212)");
            }
            GalleryViewModel galleryViewModel = galleryFragment.getGalleryViewModel();
            GalleryActivityActions galleryActivityActions2 = galleryActivityActions;
            if (galleryActivityActions2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("galleryActivityActions");
                galleryActivityActions2 = null;
            }
            PhotoPassGalleryFilterToolbarScreenKt.PhotoPassGalleryFilterToolbarScreen(galleryViewModel, galleryActivityActions2, galleryFragment.getServicesConfig().getParkAffiliation(), mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpFilterToolbarComposeView$lambda$1$0(final GalleryFragment galleryFragment, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2053103733, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.GalleryFragment.setUpFilterToolbarComposeView.<anonymous>.<anonymous> (GalleryFragment.kt:221)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, v1.v.e(-1848086102, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.n
                public final Object invoke(Object obj, Object obj2) {
                    return GalleryFragment.setUpFilterToolbarComposeView$lambda$1$0$0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpFilterToolbarComposeView$lambda$1$0$0(GalleryFragment galleryFragment, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1848086102, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.GalleryFragment.setUpFilterToolbarComposeView.<anonymous>.<anonymous>.<anonymous> (GalleryFragment.kt:222)");
            }
            GalleryViewModel galleryViewModel = galleryFragment.getGalleryViewModel();
            GalleryActivityActions galleryActivityActions2 = galleryActivityActions;
            if (galleryActivityActions2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("galleryActivityActions");
                galleryActivityActions2 = null;
            }
            PhotoPassGalleryMenuKt.PhotoPassGalleryMenuScreen(galleryViewModel, galleryActivityActions2, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpFilterToolbarComposeView$lambda$2$0(final GalleryFragment galleryFragment, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2097453868, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.GalleryFragment.setUpFilterToolbarComposeView.<anonymous>.<anonymous> (GalleryFragment.kt:231)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, v1.v.e(-1703676407, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.t
                public final Object invoke(Object obj, Object obj2) {
                    return GalleryFragment.setUpFilterToolbarComposeView$lambda$2$0$0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpFilterToolbarComposeView$lambda$2$0$0(GalleryFragment galleryFragment, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1703676407, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.GalleryFragment.setUpFilterToolbarComposeView.<anonymous>.<anonymous>.<anonymous> (GalleryFragment.kt:232)");
            }
            PhotoPassGalleryFilterScreenKt.PhotoPassGalleryFilterScreen(galleryFragment.getGalleryViewModel(), mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private final void setupAccesibilityHeading() {
        r0.o0(getBinding().photoPassGalleryToolbar.galleryTitle, true);
        r0.o0(getBinding().galleryEmptyViewItem.txtEmptyGalleryHeader, true);
    }

    private final void setupAdapters() {
        this.gridAdapter = new PhotoPassAdapter(this, this);
        setupGalleryRecycler();
    }

    private final AppBarLayout.h setupAppBarOffsetListener() {
        return new AppBarLayout.h() { // from class: com.disney.wdpro.photopasslib.gallery.ui.o0
            public final void a(AppBarLayout appBarLayout, int i) {
                GalleryFragment.setupAppBarOffsetListener$lambda$0(this.a, appBarLayout, i);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupAppBarOffsetListener$lambda$0(GalleryFragment galleryFragment, AppBarLayout appBarLayout, int i) {
        if (FragmentKt.canSafelyAccessView(galleryFragment)) {
            if (i == 0) {
                LinearLayoutManager layoutManager = galleryFragment.getBinding().galleryContentRecycler.galleryRecyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
                if (linearLayoutManager != null && linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0) {
                    galleryFragment.getBinding().galleryPullToRefresh.setEnabled(true);
                }
                galleryFragment.headerStatus = HeaderStatus.EXPANDED;
                return;
            }
            if (Math.abs(i) == appBarLayout.getTotalScrollRange()) {
                galleryFragment.headerStatus = HeaderStatus.COLLAPSED;
                galleryFragment.getBinding().galleryPullToRefresh.setEnabled(false);
            } else {
                galleryFragment.headerStatus = HeaderStatus.BETWEEN;
                galleryFragment.getBinding().galleryPullToRefresh.setEnabled(false);
            }
        }
    }

    private final void setupAttractionPreviewWallAlertView() {
        CoordinatorLayout.f layoutParams = getBinding().attractionPreviewWallAlertView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        layoutParams.o(new AppBarLayout.ScrollingViewBehavior());
    }

    private final void setupClickListeners() {
        getBinding().photoPassGalleryToolbar.ibBackArrow.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.ui.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GalleryFragment.setupClickListeners$lambda$0(view);
            }
        });
        getBinding().photoPassGalleryToolbar.overflowButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.ui.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GalleryFragment.setupClickListeners$lambda$1(this.a, view);
            }
        });
        getBinding().attractionPreviewWallAlertView.setFloatingFABOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.ui.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GalleryFragment.setupClickListeners$lambda$2(this.a, view);
            }
        });
        getBinding().attractionPreviewWallAlertView.setCloseImageOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.ui.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.sendTrackActionVPWAlertEvents(AnalyticsTrackActions.TRACK_PHOTO_PASS_VPW_EXIT_CLAIM);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupClickListeners$lambda$0(View view) {
        GalleryActivityActions galleryActivityActions2 = galleryActivityActions;
        if (galleryActivityActions2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("galleryActivityActions");
            galleryActivityActions2 = null;
        }
        galleryActivityActions2.navigateBack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupClickListeners$lambda$1(GalleryFragment galleryFragment, View view) {
        galleryFragment.getGalleryViewModel().showOverflowMenu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupClickListeners$lambda$2(GalleryFragment galleryFragment, View view) {
        galleryFragment.sendTrackActionVPWAlertEvents(AnalyticsTrackActions.TRACK_PHOTO_PASS_VPW_EXPAND_CLAIM);
        GalleryActivityActions galleryActivityActions2 = galleryActivityActions;
        if (galleryActivityActions2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("galleryActivityActions");
            galleryActivityActions2 = null;
        }
        galleryActivityActions2.navigateToVPWConfirmationDialog(galleryFragment.attractionPreviewWallItems);
    }

    private final void setupGalleryRecycler() {
        MediaItemUICellDecoration mediaItemUICellDecoration = new MediaItemUICellDecoration(com.disney.wdpro.support.util.e0.d(16.0f, getContext()), com.disney.wdpro.support.util.e0.d(8.0f, getContext()));
        this.getGridLayout.V(0);
        RecyclerView recyclerView = getBinding().galleryContentRecycler.galleryRecyclerView;
        recyclerView.setLayoutManager(this.getGridLayout);
        RecyclerView.h hVar = this.gridAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridAdapter");
            hVar = null;
        }
        recyclerView.setAdapter(hVar);
        Intrinsics.checkNotNull(recyclerView);
        PhotoPassExtensionsUtils.removeItemDecorations(recyclerView);
        recyclerView.addItemDecoration(mediaItemUICellDecoration);
        recyclerView.setItemAnimator((RecyclerView.n) null);
        if (getServicesConfig().getParkAffiliation() == PhotoPassPark.DLR) {
            getBinding().galleryContentRecycler.galleryRecyclerView.addItemDecoration(new TopMediaItemUICellDecoration(com.disney.wdpro.support.util.e0.d(16.0f, getContext())));
        }
        if (canSendMissingPhotosAnalytics()) {
            sendMissingPhotosAnalytics();
        }
        RecyclerView recyclerView2 = getBinding().galleryContentRecycler.galleryRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView2, "galleryRecyclerView");
        AccessibilityExtensionsKt.setupTalkBackAccessibilityDelegate(recyclerView2, this.getGridLayout);
        getBinding().galleryContentRecycler.galleryRecyclerView.addOnScrollListener(new RecyclerView.v() { // from class: com.disney.wdpro.photopasslib.gallery.ui.GalleryFragment.setupGalleryRecycler.2
            /* JADX WARN: Code duplicated, block: B:13:0x004c  */
            /* JADX WARN: Code duplicated, block: B:16:0x0062  */
            public void onScrolled(RecyclerView recyclerView3, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                super.onScrolled(recyclerView3, dx, dy);
                if (FragmentKt.canSafelyAccessView(GalleryFragment.this)) {
                    StaggeredGridLayoutManager layoutManager = recyclerView3.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
                    StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager;
                    int[] iArrQ = staggeredGridLayoutManager.q((int[]) null);
                    Intrinsics.checkNotNullExpressionValue(iArrQ, "findFirstCompletelyVisibleItemPositions(...)");
                    if (ArraysKt.first(iArrQ) != 0) {
                        PtrDisneyContainer ptrDisneyContainer = GalleryFragment.this.getBinding().galleryPullToRefresh;
                        int[] iArrQ2 = staggeredGridLayoutManager.q((int[]) null);
                        Intrinsics.checkNotNullExpressionValue(iArrQ2, "findFirstCompletelyVisibleItemPositions(...)");
                        ptrDisneyContainer.setEnabled(ArraysKt.first(iArrQ2) == 0);
                    } else {
                        HeaderStatus headerStatus = GalleryFragment.this.headerStatus;
                        if (headerStatus == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("headerStatus");
                            headerStatus = null;
                        }
                        if (headerStatus == HeaderStatus.EXPANDED) {
                            GalleryFragment.this.getBinding().galleryPullToRefresh.setEnabled(true);
                        } else {
                            PtrDisneyContainer ptrDisneyContainer2 = GalleryFragment.this.getBinding().galleryPullToRefresh;
                            int[] iArrQ3 = staggeredGridLayoutManager.q((int[]) null);
                            Intrinsics.checkNotNullExpressionValue(iArrQ3, "findFirstCompletelyVisibleItemPositions(...)");
                            ptrDisneyContainer2.setEnabled(ArraysKt.first(iArrQ3) == 0);
                        }
                    }
                    if (GalleryFragment.this.canSendMissingPhotosAnalytics()) {
                        GalleryFragment.this.sendMissingPhotosAnalytics();
                    }
                    recyclerView3.invalidateItemDecorations();
                    int[] iArrV = staggeredGridLayoutManager.v((int[]) null);
                    Intrinsics.checkNotNullExpressionValue(iArrV, "findFirstVisibleItemPositions(...)");
                    if (ArraysKt.first(iArrV) < 3) {
                        Intrinsics.checkNotNull(recyclerView3.getLayoutManager(), "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
                        StaggeredGridLayoutManager layoutManager2 = recyclerView3.getLayoutManager();
                        Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
                        layoutManager2.K();
                    }
                }
            }
        });
    }

    private final void setupObservers() {
        observableLiveData();
        observableEntitlements();
        observableVirtualPreviewWallLiveData();
        getGalleryViewModel().getGalleryScreenInfo().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.n0
            public final void onChanged(Object obj) {
                this.a.cbPhotopassGalleryScreenDocument = (CBPhotopassGalleryScreenDocument) obj;
            }
        });
    }

    private final void setupPullToRefresh() {
        CoordinatorLayout.f layoutParams = getBinding().galleryPullToRefresh.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        layoutParams.o(new AppBarLayout.ScrollingViewBehavior());
        Context context = getBinding().galleryPullToRefresh.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PhotoPassGalleryPtrHeader photoPassGalleryPtrHeader = new PhotoPassGalleryPtrHeader(context, getTime());
        PtrDisneyContainer ptrDisneyContainer = getBinding().galleryPullToRefresh;
        ptrDisneyContainer.addPtrUIHandler(photoPassGalleryPtrHeader);
        ptrDisneyContainer.setHeaderView(photoPassGalleryPtrHeader);
        getBinding().galleryPullToRefresh.setPtrHandler(new e80.b() { // from class: com.disney.wdpro.photopasslib.gallery.ui.GalleryFragment.setupPullToRefresh.2
            public /* bridge */ /* synthetic */ boolean checkCanDoRefresh(PtrBaseContainer ptrBaseContainer, View view, View view2) {
                return super.checkCanDoRefresh(ptrBaseContainer, view, view2);
            }

            public void onRefreshBegin(PtrBaseContainer frame) {
                if (FragmentKt.canSafelyAccessView(GalleryFragment.this)) {
                    GalleryFragment.this.getBinding().galleryPullToRefresh.setEnabled(false);
                    GalleryFragment.this.getGalleryViewModel().resetFilter(true);
                    GalleryFragment.this.getGalleryViewModel().getGuestMediaAndEntitlements(PhotoPassCacheRequestAction.FORCE_INVALIDATE_CACHE);
                    GalleryFragment.this.makeVPWRequestWDW();
                }
            }

            public void onRefreshFinish() {
                if (FragmentKt.canSafelyAccessView(GalleryFragment.this)) {
                    GalleryFragment.this.getBinding().galleryPullToRefresh.setEnabled(true);
                }
            }
        });
    }

    private final void setupUI() {
        getBinding().galleryBar.addOnOffsetChangedListener(setupAppBarOffsetListener());
        getBinding().photoPassGalleryToolbar.galleryTitle.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.title_action_bar)));
        getBinding().photoPassGalleryToolbar.overflowButton.setContentDescription(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.photopass_menu_accessibility)));
        setupAttractionPreviewWallAlertView();
        setupPullToRefresh();
        Activity activity = getActivity();
        if (activity != null) {
            PhotoPassEdgeToEdgeExt photoPassEdgeToEdgeExt = PhotoPassEdgeToEdgeExt.INSTANCE;
            CoordinatorLayout coordinatorLayout = getBinding().galleryBaseLayout;
            Intrinsics.checkNotNullExpressionValue(coordinatorLayout, "galleryBaseLayout");
            photoPassEdgeToEdgeExt.applyEdgeToEdgeInsetsWithView(activity, coordinatorLayout);
        }
    }

    private final void showEmptyView(boolean flag) {
        CBNoPhotosScreen noPhotosScreen;
        if (!flag) {
            getBinding().galleryEmptyViewItem.scrollViewEmptyViewContainer.setOnScrollChangeListener(null);
            getBinding().galleryEmptyViewItem.galleryEmptyContent.setVisibility(8);
            getBinding().galleryContentRecycler.galleryRecyclerView.setVisibility(0);
            return;
        }
        getBinding().galleryEmptyViewItem.galleryEmptyContent.setVisibility(0);
        getBinding().galleryContentRecycler.galleryRecyclerView.setVisibility(8);
        getBinding().galleryEmptyViewItem.scrollViewEmptyViewContainer.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.disney.wdpro.photopasslib.gallery.ui.j
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                GalleryFragment.showEmptyView$lambda$0(this.a, view, i, i2, i3, i4);
            }
        });
        CBPhotopassGalleryScreenDocument cBPhotopassGalleryScreenDocument = this.cbPhotopassGalleryScreenDocument;
        if (cBPhotopassGalleryScreenDocument != null && (noPhotosScreen = cBPhotopassGalleryScreenDocument.getNoPhotosScreen()) != null) {
            AppCompatTextView appCompatTextView = getBinding().galleryEmptyViewItem.txtEmptyGalleryHeader;
            CBText header = noPhotosScreen.getHeader();
            appCompatTextView.setText(header != null ? header.getText() : null);
        }
        getBinding().galleryEmptyViewItem.emptyGalleryMissingPhotosBanner.linkPhotosRowContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.ui.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GalleryFragment.showEmptyView$lambda$2(view);
            }
        });
        getBinding().galleryEmptyViewItem.emptyGalleryMissingPhotosBanner.visitSupportRowContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.ui.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.missingPhotosBannerVisitSupportClicked();
            }
        });
        getBinding().galleryEmptyViewItem.emptyGalleryMissingPhotosBanner.linkPhotosHeadline.setContentDescription(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(getString(R.string.button_for_accessibility), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.pp_gallery_missing_photos_banner_link_photos_headline))));
        getBinding().galleryEmptyViewItem.emptyGalleryMissingPhotosBanner.visitSupportHeadline.setContentDescription(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(getString(R.string.button_for_accessibility), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.pp_gallery_missing_photos_banner_visit_support_headline))));
        if (getServicesConfig().getParkAffiliation() == PhotoPassPark.DLR) {
            getBinding().galleryEmptyViewItem.emptyGalleryBuyPhotosHeader.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.empty_gallery_buy_photos_header_dlr)));
        }
        getBinding().galleryEmptyViewItem.emptyGalleryBuyPhotosContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.ui.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GalleryFragment.showEmptyView$lambda$4(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEmptyView$lambda$0(GalleryFragment galleryFragment, View view, int i, int i2, int i3, int i4) {
        if (FragmentKt.canSafelyAccessView(galleryFragment)) {
            galleryFragment.getBinding().galleryPullToRefresh.setEnabled(i2 == 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEmptyView$lambda$2(View view) {
        GalleryActivityActions galleryActivityActions2 = galleryActivityActions;
        if (galleryActivityActions2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("galleryActivityActions");
            galleryActivityActions2 = null;
        }
        galleryActivityActions2.navigateToLinkPhotos();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEmptyView$lambda$4(View view) {
        GalleryActivityActions galleryActivityActions2 = galleryActivityActions;
        if (galleryActivityActions2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("galleryActivityActions");
            galleryActivityActions2 = null;
        }
        galleryActivityActions2.navigateToPurchaseFlowFromEmptyGallery();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public /* bridge */ List<View> getInsetMarginViews() {
        return super.getInsetMarginViews();
    }

    @NotNull
    public List<View> getInsetTargetViews() {
        ViewGroup viewGroup = getBinding().galleryContentRecycler.galleryRecyclerView;
        Intrinsics.checkNotNullExpressionValue(viewGroup, "galleryRecyclerView");
        ViewGroup viewGroup2 = getBinding().galleryEmptyViewItem.galleryEmptyContent;
        Intrinsics.checkNotNullExpressionValue(viewGroup2, "galleryEmptyContent");
        return CollectionsKt.listOf(new ViewGroup[]{viewGroup, viewGroup2});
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
    public final RemoteConfiguration getRemoteConfiguration() {
        RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
        if (remoteConfiguration != null) {
            return remoteConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfiguration");
        return null;
    }

    @NotNull
    public final PhotoPassServicesConfig getServicesConfig() {
        PhotoPassServicesConfig photoPassServicesConfig = this.servicesConfig;
        if (photoPassServicesConfig != null) {
            return photoPassServicesConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("servicesConfig");
        return null;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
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

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (-1 != resultCode) {
            if (1334 == resultCode) {
                setProgressWheelLoaderVisibility(true);
                getGalleryViewModel().getGuestMediaAndEntitlements(PhotoPassCacheRequestAction.FORCE_INVALIDATE_CACHE);
                return;
            }
            return;
        }
        if (requestCode == 1333) {
            setProgressWheelLoaderVisibility(true);
            getGalleryViewModel().getGuestMediaAndEntitlements(PhotoPassCacheRequestAction.FORCE_INVALIDATE_CACHE);
        } else {
            if (requestCode != 1380) {
                return;
            }
            processVirtualPreviewWall();
        }
    }

    public void onCellClicked(@Nullable com.disney.wdpro.photopasscommons.ext.ui.universaladapter.j item, @Nullable Integer id) {
        if (item instanceof MediaItemUI) {
            MediaItemUI mediaItemUI = (MediaItemUI) item;
            currentGuestMediaIdForTransition = mediaItemUI.getGuestMediaId();
            navigateToDetailView(mediaItemUI.getGuestMediaId(), id != null ? new ElementTransitionData(id.intValue(), mediaItemUI.getGuestMediaId()) : null);
        } else if (item instanceof GalleryBanner) {
            galleryBannerClicked();
        }
    }

    public void onCellRowClicked(@NotNull String navigateTo) {
        Intrinsics.checkNotNullParameter(navigateTo, "navigateTo");
        GalleryActivityActions galleryActivityActions2 = null;
        if (Intrinsics.areEqual(navigateTo, PhotoPassExtensionsUtils.LINK_PHOTOS)) {
            GalleryActivityActions galleryActivityActions3 = galleryActivityActions;
            if (galleryActivityActions3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("galleryActivityActions");
            } else {
                galleryActivityActions2 = galleryActivityActions3;
            }
            galleryActivityActions2.navigateToLinkPhotos();
            return;
        }
        if (Intrinsics.areEqual(navigateTo, PhotoPassExtensionsUtils.VISIT_MISSING_PHOTOS_SUPPORT)) {
            missingPhotosBannerVisitSupportClicked();
            return;
        }
        GalleryActivityActions galleryActivityActions4 = galleryActivityActions;
        if (galleryActivityActions4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("galleryActivityActions");
        } else {
            galleryActivityActions2 = galleryActivityActions4;
        }
        galleryActivityActions2.navigateUrlFromActivity(navigateTo);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.fragment.app.r activity = getActivity();
        Object applicationContext = activity != null ? activity.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
        getGalleryViewModel().initPhotoPassFilterOptions();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.gallery_fragment, container, false);
    }

    public void onCtaClicked(@NotNull String type, @NotNull String uri) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(uri, "uri");
        handleGalleryBannerClick(type, uri);
    }

    public void onResume() {
        super.onResume();
        if (com.disney.wdpro.support.util.b.r(getContext()).t()) {
            com.disney.wdpro.support.util.b.E(getActivity(), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.pp_gallery_screen_accessibility_title)));
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        this.pushPhotoPassContent = (PushPhotoPassContent) (arguments != null ? arguments.getSerializable(PhotoPassExtensionsUtils.PHOTO_PUSH_NOTIFICATION) : null);
        setUpFilterToolbarComposeView();
        setupUI();
        setupAccesibilityHeading();
        setupAdapters();
        setupObservers();
        setupClickListeners();
        getGalleryViewModel().fetchScreenInfo();
        initGalleryData();
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.GalleryFragmentActions
    public void processExpirationExtension(@Nullable String extensionSuccessMessage) {
        setProgressWheelLoaderVisibility(true);
        getGalleryViewModel().getGuestMediaAndEntitlements(PhotoPassCacheRequestAction.FORCE_INVALIDATE_CACHE);
        View view = getView();
        if (view != null) {
            if (extensionSuccessMessage == null) {
                extensionSuccessMessage = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.extension_success_message));
            }
            PhotoPassBanner.INSTANCE.make(view).setMessage(extensionSuccessMessage).setBannerType(PhotoPassBannerView.PhotoPassBannerType.ACTIVE_BLUE).show();
        }
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.GalleryFragmentActions
    public void processLinkedPhotos() {
        setProgressWheelLoaderVisibility(true);
        getGalleryViewModel().resetFilter(false);
        getGalleryViewModel().getGuestMediaAndEntitlements(PhotoPassCacheRequestAction.FORCE_INVALIDATE_CACHE);
        View view = getView();
        if (view != null) {
            String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.photo_link_successful));
            PhotoPassBanner.INSTANCE.make(view).setMessage(strAsPhotoPassGlueText).setContentDescription(strAsPhotoPassGlueText).show();
        }
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.GalleryFragmentActions
    public void processLinkedTicketsPasses(@Nullable String ticketsPassesSuccessMessage) {
        View view = getView();
        if (view != null) {
            PhotoPassBanner.INSTANCE.make(view).setMessage(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.photo_link_successful))).show();
        }
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.GalleryFragmentActions
    public void processPaywallActions() {
        if (Intrinsics.areEqual(isLinkedTicketPasses(), Boolean.TRUE)) {
            processLinkedPhotos();
        } else {
            processPurchasedPhotos();
        }
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.GalleryFragmentActions
    public void processPurchasedPhotos() {
        setProgressWheelLoaderVisibility(true);
        getGalleryViewModel().resetFilter(false);
        getGalleryViewModel().getGuestMediaAndEntitlements(PhotoPassCacheRequestAction.FORCE_INVALIDATE_CACHE);
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.GalleryFragmentActions
    public void processVirtualPreviewWall() {
        getBinding().attractionPreviewWallAlertView.concealAnimatedAlertWithFabView();
        setProgressWheelLoaderVisibility(true);
        getGalleryViewModel().resetFilter(false);
        GalleryViewModel galleryViewModel = getGalleryViewModel();
        PhotoPassCacheRequestAction photoPassCacheRequestAction = PhotoPassCacheRequestAction.FORCE_INVALIDATE_CACHE;
        galleryViewModel.getGuestMediaAndEntitlements(photoPassCacheRequestAction);
        getGalleryViewModel().getVirtualPreviewWallItems(photoPassCacheRequestAction);
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.GalleryFragmentActions
    public void scrollToPosition() {
        String str = currentGuestMediaIdForTransition;
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        RecyclerView.q layoutManager = getBinding().galleryContentRecycler.galleryRecyclerView.getLayoutManager();
        androidx.recyclerview.widget.r rVar = this.gridAdapter;
        if (rVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridAdapter");
            rVar = null;
        }
        List currentList = rVar.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        Iterator it = currentList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            com.disney.wdpro.photopasscommons.ext.ui.universaladapter.j jVar = (com.disney.wdpro.photopasscommons.ext.ui.universaladapter.j) it.next();
            if ((jVar instanceof MediaItemUI) && Intrinsics.areEqual(((MediaItemUI) jVar).getGuestMediaId(), currentGuestMediaIdForTransition)) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(i) : null;
        if (viewFindViewByPosition == null || layoutManager.isViewPartiallyVisible(viewFindViewByPosition, false, true)) {
            getBinding().galleryContentRecycler.galleryRecyclerView.scrollToPosition(i);
        }
    }

    public final void setPhotoPassSecretConfig(@NotNull PhotoPassSecretConfig photoPassSecretConfig) {
        Intrinsics.checkNotNullParameter(photoPassSecretConfig, "<set-?>");
        this.photoPassSecretConfig = photoPassSecretConfig;
    }

    public final void setRemoteConfiguration(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<set-?>");
        this.remoteConfiguration = remoteConfiguration;
    }

    public final void setServicesConfig(@NotNull PhotoPassServicesConfig photoPassServicesConfig) {
        Intrinsics.checkNotNullParameter(photoPassServicesConfig, "<set-?>");
        this.servicesConfig = photoPassServicesConfig;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }

    public final void setTime(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.GalleryFragmentActions
    public void showPushContent(@NotNull PushPhotoPassContent pushPhotoPassContent) {
        Intrinsics.checkNotNullParameter(pushPhotoPassContent, "pushPhotoPassContent");
        this.pushPhotoPassContent = pushPhotoPassContent;
        setProgressWheelLoaderVisibility(true);
        getGalleryViewModel().resetFilter(false);
        getGalleryViewModel().getGuestMediaAndEntitlements(PhotoPassCacheRequestAction.FORCE_INVALIDATE_CACHE);
    }

    public void onCellClicked(@NotNull String type, @NotNull String uri) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(uri, "uri");
        handleGalleryBannerClick(type, uri);
    }
}
