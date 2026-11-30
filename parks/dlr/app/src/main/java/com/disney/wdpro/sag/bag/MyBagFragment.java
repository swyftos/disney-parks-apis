package com.disney.wdpro.sag.bag;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.fnb.commons.analytics.FnbCommonsAnalyticsModel;
import com.disney.wdpro.fnb.commons.geolocation.LocationValidatorActivity;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.fnb.commons.geolocation.model.LocationValidatorParams;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.ScanAndGoCheckoutActivity;
import com.disney.wdpro.sag.bag.adapter.DisneyDiscountDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.DvicBannerDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.FeesDisclaimerDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.FooterBagDiscountsFaqDa;
import com.disney.wdpro.sag.bag.adapter.FooterCheckoutTotalWidgetDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagRecyclerAdapter;
import com.disney.wdpro.sag.bag.adapter.OnBagAdapterEvent;
import com.disney.wdpro.sag.bag.di.MyBagModule;
import com.disney.wdpro.sag.base.ScanAndGoBaseFragment;
import com.disney.wdpro.sag.checkout.CheckoutViewModel;
import com.disney.wdpro.sag.checkout.model.CartSession;
import com.disney.wdpro.sag.common.OnBackButtonPressedListener;
import com.disney.wdpro.sag.common.ScanAndGoParcelableViewType;
import com.disney.wdpro.sag.common.adapter.OnAccessibilityItemFocusedEvent;
import com.disney.wdpro.sag.common.custom.FooterScanCheckoutView;
import com.disney.wdpro.sag.common.custom.FullScreenErrorView;
import com.disney.wdpro.sag.common.ext.FacilityExtensionsKt;
import com.disney.wdpro.sag.common.ext.ViewExtensionsKt;
import com.disney.wdpro.sag.common.header.HeaderManager;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.model.StoreSettings;
import com.disney.wdpro.sag.databinding.FragmentScanandgoMyBagBinding;
import com.disney.wdpro.sag.loader.FullScreenLoaderDialogFragment;
import com.disney.wdpro.sag.scanner.ScannerActivity;
import com.disney.wdpro.sag.stores.ScanAndGoStoreListFragment;
import com.disney.wdpro.sag.tutorial.ScanAndGoTutorialActivity;
import com.disney.wdpro.sag.util.BannerUtils;
import com.disney.wdpro.sag.util.DialogUtils;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.ScanAndGoUtilsKt;
import com.disney.wdpro.sag.util.crash_helper.ScanAndGoCrashHelper;
import com.disney.wdpro.sag.webpage.WebViewFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000ð\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 ©\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0002©\u0002B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u000bJ\u000f\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u000bJ\u000f\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u000bJ\u001f\u0010\u001b\u001a\u00020\u00132\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010!\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0019H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00132\u0006\u0010'\u001a\u00020#H\u0002¢\u0006\u0004\b(\u0010&J\u0017\u0010)\u001a\u00020\u00132\u0006\u0010'\u001a\u00020#H\u0002¢\u0006\u0004\b)\u0010&J\u000f\u0010*\u001a\u00020\u0013H\u0002¢\u0006\u0004\b*\u0010\u000bJ\u000f\u0010+\u001a\u00020\u0013H\u0002¢\u0006\u0004\b+\u0010\u000bJ\u000f\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020,H\u0002¢\u0006\u0004\b/\u0010.J\u000f\u00100\u001a\u00020\u0013H\u0002¢\u0006\u0004\b0\u0010\u000bJ\u000f\u00101\u001a\u00020\u0013H\u0002¢\u0006\u0004\b1\u0010\u000bJ\u0017\u00104\u001a\u00020\u00132\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J1\u00108\u001a\u00020\u00132\b\u00103\u001a\u0004\u0018\u0001022\u0006\u0010$\u001a\u00020#2\u0006\u00106\u001a\u00020#2\u0006\u00107\u001a\u00020#H\u0002¢\u0006\u0004\b8\u00109J'\u0010;\u001a\u00020\u00132\u0006\u0010'\u001a\u00020#2\u0006\u00106\u001a\u00020#2\u0006\u0010:\u001a\u00020#H\u0002¢\u0006\u0004\b;\u0010<J'\u0010=\u001a\u00020\u00132\u0006\u0010'\u001a\u00020#2\u0006\u00106\u001a\u00020#2\u0006\u0010:\u001a\u00020#H\u0002¢\u0006\u0004\b=\u0010<J/\u0010B\u001a\u00020\u00132\u0006\u0010>\u001a\u00020#2\u0006\u0010?\u001a\u00020#2\u0006\u0010@\u001a\u00020#2\u0006\u0010A\u001a\u00020#H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020\u00132\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020\u00132\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bJ\u0010KJG\u0010R\u001a\u00020\u00132\b\u00103\u001a\u0004\u0018\u0001022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\u0006\u0010M\u001a\u00020L2\u0006\u0010O\u001a\u00020N2\u0006\u0010$\u001a\u00020#2\u0006\u0010Q\u001a\u00020PH\u0002¢\u0006\u0004\bR\u0010SJ3\u0010V\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\u0006\u0010O\u001a\u00020N2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010T2\u0006\u0010Q\u001a\u00020PH\u0002¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020\u00132\u0006\u0010X\u001a\u00020#H\u0002¢\u0006\u0004\bY\u0010&J\u001f\u0010[\u001a\u00020\u00132\u0006\u0010'\u001a\u00020#2\u0006\u0010Z\u001a\u00020#H\u0002¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020\u00132\u0006\u0010]\u001a\u00020\u001dH\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020\u00132\u0006\u0010O\u001a\u00020NH\u0002¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u00020\u0013H\u0002¢\u0006\u0004\bb\u0010\u000bJ\u000f\u0010c\u001a\u00020\u0013H\u0002¢\u0006\u0004\bc\u0010\u000bJ\u000f\u0010d\u001a\u00020\u0013H\u0002¢\u0006\u0004\bd\u0010\u000bJ\u000f\u0010e\u001a\u00020\u0013H\u0002¢\u0006\u0004\be\u0010\u000bJ\u0017\u0010f\u001a\u00020\u00132\u0006\u0010U\u001a\u00020TH\u0002¢\u0006\u0004\bf\u0010gJ\u001f\u0010k\u001a\u00020\u00132\u0006\u0010h\u001a\u00020,2\u0006\u0010j\u001a\u00020iH\u0002¢\u0006\u0004\bk\u0010lJ\u0017\u0010m\u001a\u00020\u00132\u0006\u0010j\u001a\u00020iH\u0002¢\u0006\u0004\bm\u0010nJ\u0017\u0010q\u001a\u00020\u00132\u0006\u0010p\u001a\u00020oH\u0002¢\u0006\u0004\bq\u0010rJ\u001f\u0010t\u001a\u00020\u00132\u0006\u0010s\u001a\u00020L2\u0006\u0010Q\u001a\u00020PH\u0002¢\u0006\u0004\bt\u0010uJ\u000f\u0010v\u001a\u00020\u0013H\u0002¢\u0006\u0004\bv\u0010\u000bJ\u000f\u0010w\u001a\u00020\u0013H\u0002¢\u0006\u0004\bw\u0010\u000bJ)\u0010{\u001a\u00020\u00132\u0006\u0010x\u001a\u00020,2\b\u00103\u001a\u0004\u0018\u0001022\u0006\u0010z\u001a\u00020yH\u0002¢\u0006\u0004\b{\u0010|J\u0017\u0010}\u001a\u00020\u00132\u0006\u0010z\u001a\u00020yH\u0002¢\u0006\u0004\b}\u0010~JG\u0010\u0081\u0001\u001a\u00020\u00132\u0006\u0010'\u001a\u00020#2\u0006\u00106\u001a\u00020#2\u0010\b\u0002\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00192\u0011\b\u0002\u0010\u0080\u0001\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0019H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J!\u0010\u0083\u0001\u001a\u00020\u00132\u0006\u0010'\u001a\u00020#2\u0006\u00106\u001a\u00020#H\u0002¢\u0006\u0005\b\u0083\u0001\u0010\\J\u001c\u0010\u0086\u0001\u001a\u00020\u00132\b\u0010\u0085\u0001\u001a\u00030\u0084\u0001H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J5\u0010\u008c\u0001\u001a\u00020\u00132\u0007\u0010\u0088\u0001\u001a\u00020#2\u0007\u0010\u0089\u0001\u001a\u00020#2\u0007\u0010\u008a\u0001\u001a\u00020#2\u0007\u0010\u008b\u0001\u001a\u00020#H\u0002¢\u0006\u0005\b\u008c\u0001\u0010CJ,\u0010\u008f\u0001\u001a\u00020\u00132\u000e\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00020#0\u008d\u00012\b\u0010\u0085\u0001\u001a\u00030\u0084\u0001H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J4\u0010\u0091\u0001\u001a\u00020\u00132\u0006\u00106\u001a\u00020#2\u000e\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00020#0\u008d\u00012\b\u0010\u0085\u0001\u001a\u00030\u0084\u0001H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001e\u0010\u0095\u0001\u001a\u00020\u00132\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u0001H\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0011\u0010\u0097\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u0097\u0001\u0010\u000bJ\u0011\u0010\u0098\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u0098\u0001\u0010\u000bJ\u0011\u0010\u0099\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u0099\u0001\u0010\u000bJ\u0011\u0010\u009a\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u009a\u0001\u0010\u000bJ\u0011\u0010\u009b\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u009b\u0001\u0010\u000bJS\u0010£\u0001\u001a\u00020\u00132\u0006\u0010'\u001a\u00020#2\u0007\u0010\u009c\u0001\u001a\u00020\u001d2\u000e\u0010\u009e\u0001\u001a\t\u0012\u0005\u0012\u00030\u009d\u00010\u00112\u000e\u0010 \u0001\u001a\t\u0012\u0005\u0012\u00030\u009f\u00010\u00112\u000e\u0010¢\u0001\u001a\t\u0012\u0005\u0012\u00030¡\u00010\u0011H\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J3\u0010§\u0001\u001a\u00020\u00132\u0006\u0010'\u001a\u00020#2\u0006\u00106\u001a\u00020#2\u0007\u0010¥\u0001\u001a\u00020#2\u0007\u0010¦\u0001\u001a\u00020#H\u0002¢\u0006\u0005\b§\u0001\u0010CJ3\u0010¨\u0001\u001a\u00020\u00132\u0006\u0010'\u001a\u00020#2\u0006\u00106\u001a\u00020#2\u0007\u0010¥\u0001\u001a\u00020#2\u0007\u0010¦\u0001\u001a\u00020#H\u0002¢\u0006\u0005\b¨\u0001\u0010CJ\u001b\u0010ª\u0001\u001a\u00020\u00132\u0007\u0010I\u001a\u00030©\u0001H\u0002¢\u0006\u0006\bª\u0001\u0010«\u0001J\u001b\u0010\u00ad\u0001\u001a\u00020\u00132\u0007\u0010I\u001a\u00030¬\u0001H\u0002¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J(\u0010±\u0001\u001a\u00020\u00132\u0014\u0010°\u0001\u001a\u000f\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#0¯\u0001H\u0002¢\u0006\u0006\b±\u0001\u0010²\u0001J\u0011\u0010³\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b³\u0001\u0010\u000bJ\u0011\u0010´\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b´\u0001\u0010\u000bJ\u0011\u0010µ\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\bµ\u0001\u0010\u000bJ\u001e\u0010¸\u0001\u001a\u00020\u00132\n\u0010·\u0001\u001a\u0005\u0018\u00010¶\u0001H\u0002¢\u0006\u0006\b¸\u0001\u0010¹\u0001J5\u0010Á\u0001\u001a\u00030À\u00012\b\u0010»\u0001\u001a\u00030º\u00012\n\u0010½\u0001\u001a\u0005\u0018\u00010¼\u00012\n\u0010¿\u0001\u001a\u0005\u0018\u00010¾\u0001H\u0016¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J\u001e\u0010Ã\u0001\u001a\u00020\u00132\n\u0010¿\u0001\u001a\u0005\u0018\u00010¾\u0001H\u0016¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u001e\u0010Å\u0001\u001a\u00020\u00132\n\u0010¿\u0001\u001a\u0005\u0018\u00010¾\u0001H\u0016¢\u0006\u0006\bÅ\u0001\u0010Ä\u0001J\u001c\u0010Ç\u0001\u001a\u00020\u00132\b\u0010Æ\u0001\u001a\u00030¾\u0001H\u0016¢\u0006\u0006\bÇ\u0001\u0010Ä\u0001J\u0011\u0010È\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\bÈ\u0001\u0010\u000bJ5\u0010Ê\u0001\u001a\u00020\u00132\u0007\u0010É\u0001\u001a\u00020\u001d2\u000e\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00020#0\u008d\u00012\b\u0010\u0085\u0001\u001a\u00030\u0084\u0001H\u0016¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J0\u0010Í\u0001\u001a\u00020\u00132\u0007\u0010É\u0001\u001a\u00020\u001d2\u0007\u0010Ì\u0001\u001a\u00020\u001d2\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u0001H\u0016¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J\u001a\u0010Ð\u0001\u001a\u00020\u00132\u0007\u0010Ï\u0001\u001a\u00020TH\u0016¢\u0006\u0005\bÐ\u0001\u0010gJ$\u0010Ò\u0001\u001a\u00020\u00132\u0007\u0010Ï\u0001\u001a\u00020T2\u0007\u0010Ñ\u0001\u001a\u00020\u001dH\u0016¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J\u001a\u0010Ô\u0001\u001a\u00020\u00132\u0007\u0010Ï\u0001\u001a\u00020TH\u0016¢\u0006\u0005\bÔ\u0001\u0010gJ\u001a\u0010Õ\u0001\u001a\u00020\u00132\u0007\u0010Ï\u0001\u001a\u00020TH\u0016¢\u0006\u0005\bÕ\u0001\u0010gJ\u001a\u0010Ö\u0001\u001a\u00020\u00132\u0007\u0010Ï\u0001\u001a\u00020TH\u0016¢\u0006\u0005\bÖ\u0001\u0010gJ\u001c\u0010Ø\u0001\u001a\u00020\u00132\b\u0010×\u0001\u001a\u00030À\u0001H\u0016¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J\u0011\u0010Ú\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\bÚ\u0001\u0010\u000bJ\u0011\u0010Û\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\bÛ\u0001\u0010\u000bJ\u001c\u0010Þ\u0001\u001a\u00020\u00132\b\u0010Ý\u0001\u001a\u00030Ü\u0001H\u0016¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J\u0011\u0010à\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\bà\u0001\u0010\u000bJ%\u0010ã\u0001\u001a\u00020\u00132\u0007\u0010á\u0001\u001a\u00020#2\t\u0010â\u0001\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0005\bã\u0001\u0010\\J\u0011\u0010ä\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\bä\u0001\u0010\u000bR*\u0010æ\u0001\u001a\u00030å\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bæ\u0001\u0010ç\u0001\u001a\u0006\bè\u0001\u0010é\u0001\"\u0006\bê\u0001\u0010ë\u0001R*\u0010í\u0001\u001a\u00030ì\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bí\u0001\u0010î\u0001\u001a\u0006\bï\u0001\u0010ð\u0001\"\u0006\bñ\u0001\u0010ò\u0001R1\u0010õ\u0001\u001a\n\u0012\u0005\u0012\u00030ô\u00010ó\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bõ\u0001\u0010ö\u0001\u001a\u0006\b÷\u0001\u0010ø\u0001\"\u0006\bù\u0001\u0010ú\u0001R*\u0010ü\u0001\u001a\u00030û\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bü\u0001\u0010ý\u0001\u001a\u0006\bþ\u0001\u0010ÿ\u0001\"\u0006\b\u0080\u0002\u0010\u0081\u0002R*\u0010\u0083\u0002\u001a\u00030\u0082\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0083\u0002\u0010\u0084\u0002\u001a\u0006\b\u0085\u0002\u0010\u0086\u0002\"\u0006\b\u0087\u0002\u0010\u0088\u0002R*\u0010\u008a\u0002\u001a\u00030\u0089\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008a\u0002\u0010\u008b\u0002\u001a\u0006\b\u008c\u0002\u0010\u008d\u0002\"\u0006\b\u008e\u0002\u0010\u008f\u0002R\u0019\u0010\u0090\u0002\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u0091\u0002R\u0019\u0010\u0092\u0002\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u0091\u0002R\u0019\u0010\u0093\u0002\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0002\u0010\u0091\u0002R\u0019\u0010\u0094\u0002\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u0091\u0002R\u0019\u0010\u0095\u0002\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0002\u0010\u0096\u0002R\u0019\u0010\u0097\u0002\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0002\u0010\u0091\u0002R!\u0010\u009c\u0002\u001a\u00030ô\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0098\u0002\u0010\u0099\u0002\u001a\u0006\b\u009a\u0002\u0010\u009b\u0002R)\u0010\u009f\u0002\u001a\u0014\u0012\u000f\u0012\r \u009e\u0002*\u0005\u0018\u00010\u0093\u00010\u0093\u00010\u009d\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0002\u0010 \u0002R!\u0010¥\u0002\u001a\u00030¡\u00028VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b¢\u0002\u0010\u0099\u0002\u001a\u0006\b£\u0002\u0010¤\u0002R\u001a\u0010§\u0002\u001a\u00030¦\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b§\u0002\u0010¨\u0002¨\u0006ª\u0002"}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagFragment;", "Lcom/disney/wdpro/sag/base/ScanAndGoBaseFragment;", "Lcom/disney/wdpro/sag/bag/adapter/FooterCheckoutTotalWidgetDelegateAdapter$FooterCheckoutClickListener;", "Lcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa$FooterDiscountsFaqDaListener;", "Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Listener;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/sag/common/OnBackButtonPressedListener;", "Lcom/disney/wdpro/sag/bag/adapter/OnBagAdapterEvent;", "Lcom/disney/wdpro/support/permissions/s;", "Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;", "<init>", "()V", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/sag/common/ScanAndGoParcelableViewType;", "Lkotlin/collections/ArrayList;", "getAdapterItems", "()Ljava/util/ArrayList;", "", "itemList", "", "restoreAdapterItems", "(Ljava/util/List;)V", "initViews", "configureMyBagRecyclerViewAccessibility", "updateFooterButtonsLayout", "Lkotlin/Function0;", "actionAfterFill", "fillSpaceForAligningFooterItems", "(Lkotlin/jvm/functions/Function0;)V", "", "indexItem", "paddingTop", "actionPost", "setPaddingTopToViewItem", "(IILkotlin/jvm/functions/Function0;)V", "", "headerTitle", "initHeader", "(Ljava/lang/String;)V", "title", "initBackHeader", "initCloseHeader", "navigateToScanner", "navigateToManualEnterCode", "", "launchPermissionRequestForCamera", "()Z", "launchPermissionRequestForLocation", "startFlow", "loadCartDataAndObserve", "Lcom/disney/wdpro/facility/model/Facility;", "store", "setStoreHeader", "(Lcom/disney/wdpro/facility/model/Facility;)V", "message", "findStoreCta", "showStoreClosedDialogScreen", "(Lcom/disney/wdpro/facility/model/Facility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "enableLocationCta", "handleLocationServicesRequired", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "showLocationServicesRequiredScreen", "toolbarTitle", "farAwayTitle", "errorMessage", "closeCta", "showTooFarAwayScreen", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates;", "state", "handleStateChange", "(Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagStates;)V", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;", "event", "handleBagEvents", "(Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents;)V", "", "subtotal", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "disneyVisaDiscountDisclaimerState", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagCheckoutModel;", "bagCheckoutModel", "refreshEntireSection", "(Lcom/disney/wdpro/facility/model/Facility;Ljava/util/List;FLcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;Ljava/lang/String;Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagCheckoutModel;)V", "Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;", "itemAddedOrRemoved", "refreshBottomSection", "(FLcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagCheckoutModel;)V", "whereIsMyDiscount", "addOrRemoveDiscountsFaqLink", "link", "openDiscountsFaq", "(Ljava/lang/String;Ljava/lang/String;)V", "visibility", "setDisneyVisaDisclaimerAndFooterCheckoutVisibility", "(I)V", "handleDisneyVisaDisclaimer", "(Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;)V", "announceItemAddedForAccessibility", "announceItemRemovedForAccessibility", "announceDiscountAppliedForAccessibility", "announceDiscountRemovedForAccessibility", "updateProp65SectionIfNecessary", "(Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;)V", "isCartEmpty", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$LeaveCopyModel;", "leaveCopyModel", "handleDismissButtonClick", "(ZLcom/disney/wdpro/sag/bag/MyBagViewModel$LeaveCopyModel;)V", "showWarningPopup", "(Lcom/disney/wdpro/sag/bag/MyBagViewModel$LeaveCopyModel;)V", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$RestoredCartCopyModel;", "restoredCartCopies", "showKeepBagPopup", "(Lcom/disney/wdpro/sag/bag/MyBagViewModel$RestoredCartCopyModel;)V", "newSubtotal", "updateSubtotal", "(FLcom/disney/wdpro/sag/bag/MyBagViewModel$BagCheckoutModel;)V", "prepareForAddingItemsToItemList", "hideListViews", "displayTutorial", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$EmptyCopyModel;", "emptyCopies", "presentEmptyBag", "(ZLcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/sag/bag/MyBagViewModel$EmptyCopyModel;)V", "setEmptyBagCopies", "(Lcom/disney/wdpro/sag/bag/MyBagViewModel$EmptyCopyModel;)V", "onRetry", "onDismiss", "showBannerError", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "showPrivacyErrorMessage", "", "grantResults", "handleCameraPermissionsResult", "([I)V", "snowBallHeader", "header", "subHeader", "locationCta", "requestPreciseLocation", "", "permissions", "handleLocationPermissionsResult", "([Ljava/lang/String;[I)V", "showEnableLocationMessage", "(Ljava/lang/String;[Ljava/lang/String;[I)V", "Landroid/content/Intent;", "data", "handleScannerResult", "(Landroid/content/Intent;)V", "navigateToStoreSelection", "clearBag", "finishFlow", "abandonFlow", "goToCheckout", "distanceInMeters", "Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "geolocationCoordinates", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "contentOverride", "Lcom/disney/wdpro/fnb/commons/analytics/FnbCommonsAnalyticsModel;", "analyticsModels", "openGeolocationValidatorToCheckout", "(Ljava/lang/String;ILjava/util/List;Ljava/util/List;Ljava/util/List;)V", "settingsCta", "cancelCta", "showDialogSettingsWhenCameraPermissionsAreDenied", "showDialogSettingsWhenLocationPermissionsAreDenied", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$Prop65Warnings;", "updateProp65Warnings", "(Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$Prop65Warnings;)V", "Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$FeesDisclaimer;", "updateFeesDisclaimer", "(Lcom/disney/wdpro/sag/bag/MyBagViewModel$BagEvents$FeesDisclaimer;)V", "", "itemsWithWarning", "updateItemsWithWarning", "(Ljava/util/Map;)V", "setEmptyBagViewTutorialAction", "launchTutorial", "checkForDvicBannerEligibility", "Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Model;", "model", "updateDvicBannerSection", "(Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Model;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onViewStateRestored", "outState", "onSaveInstanceState", "onDiscountsFaqClicked", "requestCode", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "resultCode", "onActivityResult", "(IILandroid/content/Intent;)V", ScanAndGoApiPathConstants.PATH_ITEM, "onRemoveItem", "quantity", "onQuantityChangedItem", "(Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;I)V", "onConfirmDialogRemove", "onCancelDialogRemove", "onRemoveItemFromSwipe", "itemView", "onAccessibilityFocused", "(Landroid/view/View;)V", "onCheckoutButtonClicked", "onScanButtonClicked", "Ljm/f;", "permission", "granted", "(Ljm/f;)V", "onBackPressed", "analytics", "url", "onDvicBannerClick", "onResume", "Lcom/disney/wdpro/sag/bag/adapter/MyBagRecyclerAdapter;", "recyclerAdapter", "Lcom/disney/wdpro/sag/bag/adapter/MyBagRecyclerAdapter;", "getRecyclerAdapter", "()Lcom/disney/wdpro/sag/bag/adapter/MyBagRecyclerAdapter;", "setRecyclerAdapter", "(Lcom/disney/wdpro/sag/bag/adapter/MyBagRecyclerAdapter;)V", "Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLinearLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLinearLayoutManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/sag/bag/MyBagViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/monitor/l;", "getLocationMonitor", "()Lcom/disney/wdpro/commons/monitor/l;", "setLocationMonitor", "(Lcom/disney/wdpro/commons/monitor/l;)V", "Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;", "crashHelper", "Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;", "getCrashHelper", "()Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;", "setCrashHelper", "(Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;)V", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/k;)V", "launchedFromStoreList", "Z", "isQRcode", "isPriceCheck", "navigateDirectlyToScanner", "recyclerViewBottom", "I", "showDismissButton", "myBagViewModel$delegate", "Lkotlin/Lazy;", "getMyBagViewModel", "()Lcom/disney/wdpro/sag/bag/MyBagViewModel;", "myBagViewModel", "Lg/c;", "kotlin.jvm.PlatformType", "locationCheckoutValidatorResult", "Lg/c;", "Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "fullScreenLoader$delegate", "getFullScreenLoader", "()Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "fullScreenLoader", "Lcom/disney/wdpro/sag/databinding/FragmentScanandgoMyBagBinding;", "binding", "Lcom/disney/wdpro/sag/databinding/FragmentScanandgoMyBagBinding;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMyBagFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyBagFragment.kt\ncom/disney/wdpro/sag/bag/MyBagFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1456:1\n808#2,11:1457\n1563#2:1468\n1634#2,3:1469\n360#2,7:1472\n360#2,7:1480\n1878#2,3:1487\n1#3:1479\n*S KotlinDebug\n*F\n+ 1 MyBagFragment.kt\ncom/disney/wdpro/sag/bag/MyBagFragment\n*L\n220#1:1457,11\n220#1:1468\n220#1:1469,3\n325#1:1472,7\n907#1:1480,7\n1323#1:1487,3\n*E\n"})
public final class MyBagFragment extends ScanAndGoBaseFragment implements FooterCheckoutTotalWidgetDelegateAdapter.FooterCheckoutClickListener, FooterBagDiscountsFaqDa.FooterDiscountsFaqDaListener, DvicBannerDelegateAdapter.Listener, androidx.lifecycle.d0, OnBackButtonPressedListener, OnBagAdapterEvent, com.disney.wdpro.support.permissions.s, OnAccessibilityItemFocusedEvent {

    @NotNull
    private static final String ASTERISK = "*";
    public static final int CHECKOUT_REQUEST_CODE = 9002;

    @NotNull
    private static final String FACILITY_ID = "FACILITY_ID";

    @NotNull
    private static final String IS_COMING_FROM_PRICE_CHECK = "IS_PRICE_CHECK";

    @NotNull
    private static final String IS_QR_CODE = "IS_QR_CODE";

    @NotNull
    private static final String LAUNCH_FROM_STORE_LIST = "LAUNCH_FROM_STORE_LIST";
    private static final int LOCATION_VALIDATOR_ACTIVITY_REQUEST_CODE = 9003;

    @NotNull
    private static final String MY_BAG_ADAPTER_ITEMS_KEY = "MY_BAG_ADAPTER_ITEMS_KEY";

    @NotNull
    private static final String NAVIGATE_DIRECTLY_TO_SCANNER = "NAVIGATE_DIRECTLY_TO_SCANNER";
    private static final int SCAN_BARCODE_REQUEST_CODE = 9001;

    @NotNull
    private static final String SKUS = "SKUS";

    @NotNull
    private static final String STORE_SETTINGS = "STORE_SETTINGS";

    @Inject
    public com.disney.wdpro.analytics.k analyticsHelper;
    private FragmentScanandgoMyBagBinding binding;

    @Inject
    public ScanAndGoCrashHelper crashHelper;

    /* JADX INFO: renamed from: fullScreenLoader$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy fullScreenLoader;
    private boolean isPriceCheck;
    private boolean isQRcode;
    private boolean launchedFromStoreList;

    @Inject
    public LinearLayoutManager linearLayoutManager;

    @NotNull
    private final g.c<Intent> locationCheckoutValidatorResult;

    @Inject
    public com.disney.wdpro.commons.monitor.l locationMonitor;

    /* JADX INFO: renamed from: myBagViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy myBagViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.disney.wdpro.sag.bag.r
        public final Object invoke() {
            return MyBagFragment.myBagViewModel_delegate$lambda$0(this.a);
        }
    });
    private boolean navigateDirectlyToScanner;

    @Inject
    public MyBagRecyclerAdapter recyclerAdapter;
    private int recyclerViewBottom;
    private boolean showDismissButton;

    @Inject
    public com.disney.wdpro.fnb.commons.k<MyBagViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jn\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00152\u001c\b\u0002\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u001aj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u00152\b\b\u0002\u0010\u001f\u001a\u00020\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/sag/bag/MyBagFragment$Companion;", "", "<init>", "()V", "SCAN_BARCODE_REQUEST_CODE", "", "CHECKOUT_REQUEST_CODE", "LOCATION_VALIDATOR_ACTIVITY_REQUEST_CODE", MyBagFragment.LAUNCH_FROM_STORE_LIST, "", MyBagFragment.FACILITY_ID, MyBagFragment.IS_QR_CODE, "IS_COMING_FROM_PRICE_CHECK", MyBagFragment.NAVIGATE_DIRECTLY_TO_SCANNER, MyBagFragment.SKUS, MyBagFragment.STORE_SETTINGS, "ASTERISK", MyBagFragment.MY_BAG_ADAPTER_ITEMS_KEY, "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "launchFromStoreList", "", "facilityId", "push", "isQRcode", "externalSkus", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "storeSettings", "Lcom/disney/wdpro/sag/data/service/model/StoreSettings;", "isComingFromPriceCheck", "navigateDirectlyToScanner", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FragmentNavigationEntry createNavigationEntry$default(Companion companion, boolean z, String str, boolean z2, boolean z3, ArrayList arrayList, StoreSettings storeSettings, boolean z4, boolean z5, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                z2 = false;
            }
            if ((i & 8) != 0) {
                z3 = false;
            }
            if ((i & 16) != 0) {
                arrayList = null;
            }
            if ((i & 32) != 0) {
                storeSettings = null;
            }
            if ((i & 64) != 0) {
                z4 = false;
            }
            if ((i & 128) != 0) {
                z5 = false;
            }
            return companion.createNavigationEntry(z, str, z2, z3, arrayList, storeSettings, z4, z5);
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(boolean launchFromStoreList, @Nullable String facilityId, boolean push, boolean isQRcode, @Nullable ArrayList<String> externalSkus, @Nullable StoreSettings storeSettings, boolean isComingFromPriceCheck, boolean navigateDirectlyToScanner) {
            MyBagFragment myBagFragment = new MyBagFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean(MyBagFragment.LAUNCH_FROM_STORE_LIST, launchFromStoreList);
            bundle.putString(MyBagFragment.FACILITY_ID, facilityId);
            bundle.putBoolean(MyBagFragment.IS_QR_CODE, isQRcode);
            bundle.putStringArrayList(MyBagFragment.SKUS, externalSkus);
            bundle.putParcelable(MyBagFragment.STORE_SETTINGS, storeSettings);
            bundle.putBoolean(MyBagFragment.IS_COMING_FROM_PRICE_CHECK, isComingFromPriceCheck);
            bundle.putBoolean(MyBagFragment.NAVIGATE_DIRECTLY_TO_SCANNER, navigateDirectlyToScanner);
            myBagFragment.setArguments(bundle);
            FragmentNavigationEntry.b bVarWithAnimations = new FragmentNavigationEntry.b(myBagFragment).withAnimations(new com.disney.wdpro.support.anim.e());
            if (!push) {
                bVarWithAnimations.m();
            }
            FragmentNavigationEntry fragmentNavigationEntryK = bVarWithAnimations.k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    public MyBagFragment() {
        g.c<Intent> cVarRegisterForActivityResult = registerForActivityResult(new h.i(), new g.a() { // from class: com.disney.wdpro.sag.bag.s
            public final void a(Object obj) {
                MyBagFragment.locationCheckoutValidatorResult$lambda$0(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.locationCheckoutValidatorResult = cVarRegisterForActivityResult;
        this.fullScreenLoader = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.sag.bag.t
            public final Object invoke() {
                return MyBagFragment.fullScreenLoader_delegate$lambda$0();
            }
        });
    }

    private final void abandonFlow() {
        getCrashHelper().recordAbandonFlow();
        finishFlow();
    }

    private final void addOrRemoveDiscountsFaqLink(String whereIsMyDiscount) {
        getRecyclerAdapter().addOrRemoveDiscountsFaqLink(getSession().getEnableDiscountsInCart(), new FooterBagDiscountsFaqDa.Model(whereIsMyDiscount));
    }

    private final void announceDiscountAppliedForAccessibility() {
        announceForAccessibility(getString(R.string.scanngo_accessibility_discount_applied));
    }

    private final void announceDiscountRemovedForAccessibility() {
        announceForAccessibility(getString(R.string.scanngo_accessibility_discount_removed));
    }

    private final void announceItemAddedForAccessibility() {
        announceForAccessibility(getString(R.string.scanngo_accessibility_item_added));
    }

    private final void announceItemRemovedForAccessibility() {
        announceForAccessibility(getString(R.string.scanngo_accessibility_item_removed));
    }

    private final void checkForDvicBannerEligibility() {
        getMyBagViewModel().checkForDvicBannerEligibility();
    }

    private final void clearBag() {
        MyBagViewModel.clearBag$default(getMyBagViewModel(), false, 1, null);
    }

    private final void configureMyBagRecyclerViewAccessibility() {
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding = this.binding;
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding2 = null;
        if (fragmentScanandgoMyBagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding = null;
        }
        RecyclerView recyclerView = fragmentScanandgoMyBagBinding.myBagViewsRecyclerView;
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding3 = this.binding;
        if (fragmentScanandgoMyBagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoMyBagBinding2 = fragmentScanandgoMyBagBinding3;
        }
        recyclerView.setAccessibilityDelegateCompat(new androidx.recyclerview.widget.w(fragmentScanandgoMyBagBinding2.myBagViewsRecyclerView) { // from class: com.disney.wdpro.sag.bag.MyBagFragment.configureMyBagRecyclerViewAccessibility.1
            public void onInitializeAccessibilityNodeInfo(View host, y4.j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                y4.j.g gVarS = info.s();
                if (gVarS != null) {
                    info.s0(y4.j.g.e(MyBagFragment.this.getRecyclerAdapter().getBagItemsCount(), gVarS.a(), gVarS.c(), gVarS.b()));
                }
            }
        });
    }

    private final void fillSpaceForAligningFooterItems(final Function0<Unit> actionAfterFill) {
        List items = getRecyclerAdapter().getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        Iterator it = items.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            ScanAndGoParcelableViewType scanAndGoParcelableViewType = (ScanAndGoParcelableViewType) it.next();
            if ((scanAndGoParcelableViewType instanceof DisneyDiscountDelegateAdapter.Model) || (scanAndGoParcelableViewType instanceof FooterCheckoutTotalWidgetDelegateAdapter.Model)) {
                break;
            } else {
                i++;
            }
        }
        final int i2 = i;
        final int indexFooter = getRecyclerAdapter().getIndexFooter();
        final int indexLastItem = getRecyclerAdapter().getIndexLastItem();
        setPaddingTopToViewItem(i2, 0, new Function0() { // from class: com.disney.wdpro.sag.bag.g0
            public final Object invoke() {
                return MyBagFragment.fillSpaceForAligningFooterItems$lambda$1(actionAfterFill, this, indexLastItem, i2, indexFooter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fillSpaceForAligningFooterItems$lambda$1(Function0 function0, MyBagFragment myBagFragment, int i, int i2, int i3) {
        int bottom;
        if (function0 != null) {
            function0.invoke();
        }
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding = myBagFragment.binding;
        if (fragmentScanandgoMyBagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding = null;
        }
        RecyclerView recyclerView = fragmentScanandgoMyBagBinding.myBagViewsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "myBagViewsRecyclerView");
        if (ViewExtensionsKt.canScrollVertically(recyclerView)) {
            setPaddingTopToViewItem$default(myBagFragment, i2, 0, null, 4, null);
            if (i3 != i2) {
                setPaddingTopToViewItem$default(myBagFragment, i3, 0, null, 4, null);
            }
        } else {
            View viewFindViewByPosition = myBagFragment.getLinearLayoutManager().findViewByPosition(i);
            if (viewFindViewByPosition != null && (bottom = myBagFragment.recyclerViewBottom - viewFindViewByPosition.getBottom()) >= 0) {
                setPaddingTopToViewItem$default(myBagFragment, i2, bottom, null, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    private final void finishFlow() {
        getSession().finish();
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FullScreenLoaderDialogFragment fullScreenLoader_delegate$lambda$0() {
        return FullScreenLoaderDialogFragment.INSTANCE.createNewInstance(Integer.valueOf(R.string.loading), Integer.valueOf(R.color.scanngo_color_transparent_white), FullScreenLoaderDialogFragment.LoaderPosition.CENTER);
    }

    private final ArrayList<ScanAndGoParcelableViewType> getAdapterItems() {
        ArrayList<ScanAndGoParcelableViewType> arrayList = new ArrayList<>();
        List items = getRecyclerAdapter().getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : items) {
            if (obj instanceof ScanAndGoParcelableViewType) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add((ScanAndGoParcelableViewType) it.next());
        }
        CollectionsKt.toCollection(arrayList3, arrayList);
        return arrayList;
    }

    private final MyBagViewModel getMyBagViewModel() {
        return (MyBagViewModel) this.myBagViewModel.getValue();
    }

    private final void goToCheckout() {
        MyBagFragment myBagFragment;
        Context activity = getActivity();
        if (activity != null) {
            myBagFragment = this;
            ScanAndGoBaseFragment.navigate$default(myBagFragment, ScanAndGoCheckoutActivity.INSTANCE.createNavigationEntry(activity, this, CHECKOUT_REQUEST_CODE), true, new Function0() { // from class: com.disney.wdpro.sag.bag.a
                public final Object invoke() {
                    return MyBagFragment.goToCheckout$lambda$0(this.a);
                }
            }, new Function0() { // from class: com.disney.wdpro.sag.bag.l
                public final Object invoke() {
                    return MyBagFragment.goToCheckout$lambda$1(this.a);
                }
            }, new Function0() { // from class: com.disney.wdpro.sag.bag.w
                public final Object invoke() {
                    return MyBagFragment.goToCheckout$lambda$2(this.a);
                }
            }, null, 32, null);
        } else {
            myBagFragment = this;
        }
        MyBagViewModel.handleAnalytics$default(myBagFragment.getMyBagViewModel(), MyBagViewModel.AnalyticsStatesAndActions.ACTION_CHECKOUT_CLICKED, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit goToCheckout$lambda$0(MyBagFragment myBagFragment) {
        myBagFragment.getMyBagViewModel().recordDisplaySecondarySignInSuccess();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit goToCheckout$lambda$1(MyBagFragment myBagFragment) {
        myBagFragment.getMyBagViewModel().recordDisplaySecondarySignInFailure();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit goToCheckout$lambda$2(MyBagFragment myBagFragment) {
        myBagFragment.getMyBagViewModel().recordDisplaySecondarySignInBegin();
        return Unit.INSTANCE;
    }

    private final void handleBagEvents(final MyBagViewModel.BagEvents event) {
        Context context;
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding = null;
        if (event instanceof MyBagViewModel.BagEvents.NewProductScanned) {
            prepareForAddingItemsToItemList();
            MyBagViewModel.BagEvents.NewProductScanned newProductScanned = (MyBagViewModel.BagEvents.NewProductScanned) event;
            getRecyclerAdapter().addNewScannedProduct(newProductScanned.getItems());
            announceItemAddedForAccessibility();
            refreshBottomSection(newProductScanned.getNewSubtotal(), newProductScanned.getDisneyVisaDiscountDisclaimerState(), newProductScanned.getNewItemAdded(), newProductScanned.getBagCheckoutModel());
            FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding2 = this.binding;
            if (fragmentScanandgoMyBagBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentScanandgoMyBagBinding = fragmentScanandgoMyBagBinding2;
            }
            fragmentScanandgoMyBagBinding.footerScanCheckoutView.announceScanItemsButton();
            return;
        }
        if (event instanceof MyBagViewModel.BagEvents.UpdateSubtotalAfterRemoveItem) {
            prepareForAddingItemsToItemList();
            setDisneyVisaDisclaimerAndFooterCheckoutVisibility(4);
            MyBagViewModel.BagEvents.UpdateSubtotalAfterRemoveItem updateSubtotalAfterRemoveItem = (MyBagViewModel.BagEvents.UpdateSubtotalAfterRemoveItem) event;
            getRecyclerAdapter().removeItemProduct(updateSubtotalAfterRemoveItem.getItemToRemove(), updateSubtotalAfterRemoveItem.getItems());
            announceItemRemovedForAccessibility();
            refreshBottomSection(updateSubtotalAfterRemoveItem.getNewSubtotal(), updateSubtotalAfterRemoveItem.getDisneyVisaDiscountDisclaimerState(), updateSubtotalAfterRemoveItem.getItemToRemove(), updateSubtotalAfterRemoveItem.getBagCheckoutModel());
            return;
        }
        if (event instanceof MyBagViewModel.BagEvents.OpenScanner) {
            navigateToScanner();
            return;
        }
        if (event instanceof MyBagViewModel.BagEvents.NoStoreSelected) {
            jm.f fVar = jm.f.LOCATION;
            if (com.disney.wdpro.support.permissions.z.i(this, fVar.ordinal(), (com.disney.wdpro.support.permissions.s) null, new jm.f[]{fVar})) {
                navigateToStoreSelection();
                return;
            }
            return;
        }
        if (event instanceof MyBagViewModel.BagEvents.DismissFlow) {
            MyBagViewModel.BagEvents.DismissFlow dismissFlow = (MyBagViewModel.BagEvents.DismissFlow) event;
            handleDismissButtonClick(dismissFlow.getIsBagEmpty(), dismissFlow.getLeaveCopyModel());
            return;
        }
        if (event instanceof MyBagViewModel.BagEvents.Prop65Warnings) {
            updateProp65Warnings((MyBagViewModel.BagEvents.Prop65Warnings) event);
            return;
        }
        if (event instanceof MyBagViewModel.BagEvents.FeesDisclaimer) {
            updateFeesDisclaimer((MyBagViewModel.BagEvents.FeesDisclaimer) event);
            return;
        }
        if (event instanceof MyBagViewModel.BagEvents.RemoveItemError) {
            MyBagViewModel.BagEvents.RemoveItemError removeItemError = (MyBagViewModel.BagEvents.RemoveItemError) event;
            showBannerError$default(this, removeItemError.getErrorTitle(), removeItemError.getErrorMessage(), new Function0() { // from class: com.disney.wdpro.sag.bag.c
                public final Object invoke() {
                    return MyBagFragment.handleBagEvents$lambda$0(this.a, event);
                }
            }, null, 8, null);
            return;
        }
        if (event instanceof MyBagViewModel.BagEvents.OpenCheckout) {
            goToCheckout();
            return;
        }
        if (event instanceof MyBagViewModel.BagEvents.ValidateCheckoutGeolocation) {
            MyBagViewModel.BagEvents.ValidateCheckoutGeolocation validateCheckoutGeolocation = (MyBagViewModel.BagEvents.ValidateCheckoutGeolocation) event;
            openGeolocationValidatorToCheckout(validateCheckoutGeolocation.getTitle(), validateCheckoutGeolocation.getDistanceInMeters(), validateCheckoutGeolocation.getListOfCoordinates(), validateCheckoutGeolocation.getContentOverride(), validateCheckoutGeolocation.getAnalyticsModels());
            return;
        }
        if (event instanceof MyBagViewModel.BagEvents.OpenDiscountsFaqLink) {
            MyBagViewModel.BagEvents.OpenDiscountsFaqLink openDiscountsFaqLink = (MyBagViewModel.BagEvents.OpenDiscountsFaqLink) event;
            openDiscountsFaq(openDiscountsFaqLink.getTitle(), openDiscountsFaqLink.getLink());
            return;
        }
        if (event instanceof MyBagViewModel.BagEvents.DvicBannerEvent) {
            updateDvicBannerSection(((MyBagViewModel.BagEvents.DvicBannerEvent) event).getContent());
            return;
        }
        if (event instanceof MyBagViewModel.BagEvents.ShowBannerError) {
            MyBagViewModel.BagEvents.ShowBannerError showBannerError = (MyBagViewModel.BagEvents.ShowBannerError) event;
            showBannerError(showBannerError.getTitle(), showBannerError.getMessage(), showBannerError.getOnRetry(), null);
        } else if (event instanceof MyBagViewModel.BagEvents.NavigateDirectlyToScanner) {
            onScanButtonClicked();
        } else {
            if (!(event instanceof MyBagViewModel.BagEvents.OpenAppSettings) || (context = getContext()) == null) {
                return;
            }
            com.disney.wdpro.support.util.c.a(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleBagEvents$lambda$0(MyBagFragment myBagFragment, MyBagViewModel.BagEvents bagEvents) {
        myBagFragment.onRemoveItem(((MyBagViewModel.BagEvents.RemoveItemError) bagEvents).getItemToRemove());
        return Unit.INSTANCE;
    }

    private final void handleCameraPermissionsResult(int[] grantResults) {
        if (ArraysKt.first(grantResults) == 0) {
            getMyBagViewModel().openScannerRequested();
        } else {
            getMyBagViewModel().showCameraPermissionsAreDenied();
        }
    }

    private final void handleDismissButtonClick(boolean isCartEmpty, MyBagViewModel.LeaveCopyModel leaveCopyModel) {
        if (!isCartEmpty) {
            showWarningPopup(leaveCopyModel);
        } else if (this.launchedFromStoreList) {
            getNavigator().j();
        } else {
            abandonFlow();
        }
    }

    private final void handleDisneyVisaDisclaimer(CheckoutViewModel.DisneyVisaDiscountDisclaimerState disneyVisaDiscountDisclaimerState) {
        if (disneyVisaDiscountDisclaimerState instanceof CheckoutViewModel.DisneyVisaDiscountDisclaimerState.DiscountReminder) {
            boolean zHasDisneyDiscount = getRecyclerAdapter().hasDisneyDiscount();
            getRecyclerAdapter().showDisneyDiscountDisclaimer(((CheckoutViewModel.DisneyVisaDiscountDisclaimerState.DiscountReminder) disneyVisaDiscountDisclaimerState).getMessage());
            if (zHasDisneyDiscount) {
                return;
            }
            announceDiscountAppliedForAccessibility();
            return;
        }
        if (disneyVisaDiscountDisclaimerState instanceof CheckoutViewModel.DisneyVisaDiscountDisclaimerState.Hide) {
            boolean zHasDisneyDiscount2 = getRecyclerAdapter().hasDisneyDiscount();
            getRecyclerAdapter().removeDisneyDiscountDisclaimer();
            if (zHasDisneyDiscount2) {
                announceDiscountRemovedForAccessibility();
            }
        }
    }

    private final void handleLocationPermissionsResult(String[] permissions, int[] grantResults) {
        if (Build.VERSION.SDK_INT < 31) {
            getMyBagViewModel().showEnableLocationMessage(permissions, grantResults);
        } else if (ScanAndGoUtilsKt.isLocationPermissionTotallyDisabled(getContext())) {
            getMyBagViewModel().showLocationPermissionsAreDenied();
        } else {
            if (ScanAndGoUtilsKt.isPreciseLocationEnabled(grantResults)) {
                return;
            }
            getMyBagViewModel().showLocationServiceDisabled();
        }
    }

    private final void handleLocationServicesRequired(String title, String message, String enableLocationCta) {
        if (Build.VERSION.SDK_INT < 31) {
            showLocationServicesRequiredScreen(title, message, enableLocationCta);
        } else if (ScanAndGoUtilsKt.isLocationPermissionTotallyDisabled(getContext())) {
            showLocationServicesRequiredScreen(title, message, enableLocationCta);
        } else {
            requestPreciseLocation(title, title, message, enableLocationCta);
        }
    }

    private final void handleScannerResult(Intent data) {
        if (data != null ? data.getBooleanExtra(ScannerActivity.KEEP_BAG_WHEN_RETURN, false) : false) {
            getMyBagViewModel().keepBag();
            return;
        }
        CartSession cartSession = data != null ? (CartSession) data.getParcelableExtra(ScannerActivity.SCAN_RESULT_CART_SESSION_KEY) : null;
        if (cartSession == null) {
            getMyBagViewModel().restoreCart();
        } else {
            performHapticFeedback();
            getMyBagViewModel().updateCartSession(cartSession);
        }
    }

    private final void handleStateChange(MyBagViewModel.BagStates state) {
        if (state instanceof MyBagViewModel.BagStates.LoadingState) {
            ScanAndGoBaseFragment.addLoaderFragment$default(this, null, null, 3, null);
            return;
        }
        if (state instanceof MyBagViewModel.BagStates.EmptyState) {
            MyBagViewModel.BagStates.EmptyState emptyState = (MyBagViewModel.BagStates.EmptyState) state;
            presentEmptyBag(emptyState.getDisplayTutorial(), emptyState.getStore(), emptyState.getEmptyCopies());
            boolean zHasDisneyDiscount = getRecyclerAdapter().hasDisneyDiscount();
            getRecyclerAdapter().setItemsAndNotify(emptyState.getItemList());
            MyBagViewModel.handleAnalytics$default(getMyBagViewModel(), MyBagViewModel.AnalyticsStatesAndActions.EMPTY_BAG_STATE, null, 2, null);
            if (emptyState.getWasItemRemoved()) {
                announceItemRemovedForAccessibility();
                if (zHasDisneyDiscount) {
                    announceDiscountRemovedForAccessibility();
                    return;
                }
                return;
            }
            return;
        }
        if (state instanceof MyBagViewModel.BagStates.RestoredCart) {
            if (this.isPriceCheck) {
                performHapticFeedback();
            }
            MyBagViewModel.BagStates.RestoredCart restoredCart = (MyBagViewModel.BagStates.RestoredCart) state;
            refreshEntireSection(restoredCart.getStore(), restoredCart.getItemList(), restoredCart.getSubTotal(), restoredCart.getDisneyVisaDiscountDisclaimerState(), restoredCart.getRestoredCartCopies().getAppBarTitle(), restoredCart.getBagCheckoutModel());
            if (restoredCart.getShowDialogToRestoreCart()) {
                showKeepBagPopup(restoredCart.getRestoredCartCopies());
                return;
            }
            return;
        }
        if (state instanceof MyBagViewModel.BagStates.RestoredCartError) {
            MyBagViewModel.BagStates.RestoredCartError restoredCartError = (MyBagViewModel.BagStates.RestoredCartError) state;
            refreshEntireSection(restoredCartError.getStore(), restoredCartError.getItemList(), restoredCartError.getSubTotal(), restoredCartError.getDisneyVisaDiscountDisclaimerState(), restoredCartError.getAppBarTitle(), restoredCartError.getBagCheckoutModel());
            showBannerError$default(this, restoredCartError.getErrorTitle(), restoredCartError.getErrorMessage(), restoredCartError.getOnRetry(), null, 8, null);
            return;
        }
        if (state instanceof MyBagViewModel.BagStates.ErrorState) {
            MyBagViewModel.BagStates.ErrorState errorState = (MyBagViewModel.BagStates.ErrorState) state;
            showBannerError$default(this, errorState.getErrorTitle(), errorState.getErrorMessage(), null, null, 12, null);
            return;
        }
        if (state instanceof MyBagViewModel.BagStates.StoreClosedState) {
            MyBagViewModel.BagStates.StoreClosedState storeClosedState = (MyBagViewModel.BagStates.StoreClosedState) state;
            showStoreClosedDialogScreen(storeClosedState.getStore(), storeClosedState.getAppBarTitle(), storeClosedState.getMessage(), storeClosedState.getFindStoreCta());
            return;
        }
        if (state instanceof MyBagViewModel.BagStates.LocationServicesDisabled) {
            MyBagViewModel.BagStates.LocationServicesDisabled locationServicesDisabled = (MyBagViewModel.BagStates.LocationServicesDisabled) state;
            handleLocationServicesRequired(locationServicesDisabled.getTitle(), locationServicesDisabled.getMessage(), locationServicesDisabled.getEnableLocationCta());
            return;
        }
        if (state instanceof MyBagViewModel.BagStates.LocationPermissionsAreDenied) {
            MyBagViewModel.BagStates.LocationPermissionsAreDenied locationPermissionsAreDenied = (MyBagViewModel.BagStates.LocationPermissionsAreDenied) state;
            showDialogSettingsWhenLocationPermissionsAreDenied(locationPermissionsAreDenied.getTitle(), locationPermissionsAreDenied.getMessage(), locationPermissionsAreDenied.getSettingsCta(), locationPermissionsAreDenied.getCancelCta());
            return;
        }
        if (state instanceof MyBagViewModel.BagStates.CameraPermissionsAreDenied) {
            MyBagViewModel.BagStates.CameraPermissionsAreDenied cameraPermissionsAreDenied = (MyBagViewModel.BagStates.CameraPermissionsAreDenied) state;
            showDialogSettingsWhenCameraPermissionsAreDenied(cameraPermissionsAreDenied.getTitle(), cameraPermissionsAreDenied.getMessage(), cameraPermissionsAreDenied.getSettingsCta(), cameraPermissionsAreDenied.getCancelCta());
            return;
        }
        if (state instanceof MyBagViewModel.BagStates.EnableLocationMessage) {
            MyBagViewModel.BagStates.EnableLocationMessage enableLocationMessage = (MyBagViewModel.BagStates.EnableLocationMessage) state;
            showEnableLocationMessage(enableLocationMessage.getMessage(), enableLocationMessage.getPermissions(), enableLocationMessage.getGrantResults());
            return;
        }
        if (state instanceof MyBagViewModel.BagStates.PrivacySettingsMessage) {
            MyBagViewModel.BagStates.PrivacySettingsMessage privacySettingsMessage = (MyBagViewModel.BagStates.PrivacySettingsMessage) state;
            showPrivacyErrorMessage(privacySettingsMessage.getTitle(), privacySettingsMessage.getMessage());
        } else if (state instanceof MyBagViewModel.BagStates.LocationTooFarAway) {
            MyBagViewModel.BagStates.LocationTooFarAway locationTooFarAway = (MyBagViewModel.BagStates.LocationTooFarAway) state;
            showTooFarAwayScreen(locationTooFarAway.getToolbarTitle(), locationTooFarAway.getFarAwayTitle(), locationTooFarAway.getErrorMessage(), locationTooFarAway.getCloseCta());
        } else if (state instanceof MyBagViewModel.BagStates.StoreSettingsError) {
            MyBagViewModel.BagStates.StoreSettingsError storeSettingsError = (MyBagViewModel.BagStates.StoreSettingsError) state;
            showBannerError$default(this, storeSettingsError.getErrorTitle(), storeSettingsError.getErrorMessage(), null, new Function0() { // from class: com.disney.wdpro.sag.bag.q
                public final Object invoke() {
                    return MyBagFragment.handleStateChange$lambda$0(this.a);
                }
            }, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleStateChange$lambda$0(MyBagFragment myBagFragment) {
        myBagFragment.startFlow();
        return Unit.INSTANCE;
    }

    private final void hideListViews() {
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding = this.binding;
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding2 = null;
        if (fragmentScanandgoMyBagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding = null;
        }
        RecyclerView recyclerView = fragmentScanandgoMyBagBinding.myBagViewsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "myBagViewsRecyclerView");
        ViewExtensionsKt.makeGone(recyclerView);
        removeLoaderFragment();
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding3 = this.binding;
        if (fragmentScanandgoMyBagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding3 = null;
        }
        ConstraintLayout root = fragmentScanandgoMyBagBinding3.myBagEmptyBag.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewExtensionsKt.makeGone(root);
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding4 = this.binding;
        if (fragmentScanandgoMyBagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding4 = null;
        }
        ConstraintLayout constraintLayout = fragmentScanandgoMyBagBinding4.footerScanCheckoutView;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "footerScanCheckoutView");
        ViewExtensionsKt.makeGone(constraintLayout);
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding5 = this.binding;
        if (fragmentScanandgoMyBagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoMyBagBinding2 = fragmentScanandgoMyBagBinding5;
        }
        ConstraintLayout constraintLayout2 = fragmentScanandgoMyBagBinding2.myBagFullScreenErrorView;
        Intrinsics.checkNotNullExpressionValue(constraintLayout2, "myBagFullScreenErrorView");
        ViewExtensionsKt.makeGone(constraintLayout2);
    }

    private final void initBackHeader(String title) {
        HeaderManager headerManager = getHeaderManager();
        headerManager.showActionBarHeaderNoAnimation();
        headerManager.updateTitle(title);
        headerManager.modifyHeaderRightView(null);
        headerManager.hideDismissNavigation();
    }

    private final void initCloseHeader(String title) {
        HeaderManager headerManager = getHeaderManager();
        headerManager.showActionBarHeaderNoAnimation();
        headerManager.updateTitle(title);
        headerManager.modifyHeaderRightView(null);
        headerManager.showDismissNavigation();
        headerManager.setNavigationBehavior(new Function0() { // from class: com.disney.wdpro.sag.bag.c0
            public final Object invoke() {
                return MyBagFragment.initCloseHeader$lambda$0$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initCloseHeader$lambda$0$0(MyBagFragment myBagFragment) {
        myBagFragment.onBackPressed();
        return Unit.INSTANCE;
    }

    private final void initHeader(String headerTitle) {
        if (this.showDismissButton) {
            initCloseHeader(headerTitle);
        } else {
            initBackHeader(headerTitle);
        }
        getCrashHelper().recordEnterFlow();
    }

    private final void initViews() {
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding = this.binding;
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding2 = null;
        if (fragmentScanandgoMyBagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding = null;
        }
        fragmentScanandgoMyBagBinding.myBagViewsRecyclerView.setAdapter(getRecyclerAdapter());
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding3 = this.binding;
        if (fragmentScanandgoMyBagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding3 = null;
        }
        fragmentScanandgoMyBagBinding3.myBagViewsRecyclerView.setLayoutManager(getLinearLayoutManager());
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding4 = this.binding;
        if (fragmentScanandgoMyBagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding4 = null;
        }
        fragmentScanandgoMyBagBinding4.myBagEmptyBag.scanAnItemButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.bag.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.onScanButtonClicked();
            }
        });
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding5 = this.binding;
        if (fragmentScanandgoMyBagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding5 = null;
        }
        fragmentScanandgoMyBagBinding5.footerScanCheckoutView.setOnScanClickListener(new Function1() { // from class: com.disney.wdpro.sag.bag.n
            public final Object invoke(Object obj) {
                return MyBagFragment.initViews$lambda$1(this.a, (View) obj);
            }
        });
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding6 = this.binding;
        if (fragmentScanandgoMyBagBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding6 = null;
        }
        fragmentScanandgoMyBagBinding6.footerScanCheckoutView.setOnCheckoutClickListener(new Function1() { // from class: com.disney.wdpro.sag.bag.o
            public final Object invoke(Object obj) {
                return MyBagFragment.initViews$lambda$2(this.a, (View) obj);
            }
        });
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding7 = this.binding;
        if (fragmentScanandgoMyBagBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding7 = null;
        }
        fragmentScanandgoMyBagBinding7.myBagViewsRecyclerView.addOnScrollListener(new RecyclerView.v() { // from class: com.disney.wdpro.sag.bag.MyBagFragment.initViews.4
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                MyBagFragment.this.updateFooterButtonsLayout();
            }
        });
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding8 = this.binding;
        if (fragmentScanandgoMyBagBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoMyBagBinding2 = fragmentScanandgoMyBagBinding8;
        }
        fragmentScanandgoMyBagBinding2.myBagViewsRecyclerView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.disney.wdpro.sag.bag.p
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                MyBagFragment.initViews$lambda$3(this.a, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
        configureMyBagRecyclerViewAccessibility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initViews$lambda$1(MyBagFragment myBagFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        myBagFragment.onScanButtonClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initViews$lambda$2(MyBagFragment myBagFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        myBagFragment.onCheckoutButtonClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$3(MyBagFragment myBagFragment, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i4 != myBagFragment.recyclerViewBottom) {
            myBagFragment.recyclerViewBottom = i4;
        }
    }

    private final boolean launchPermissionRequestForCamera() {
        jm.f fVar = jm.f.CAMERA;
        return com.disney.wdpro.support.permissions.z.i(this, fVar.ordinal(), (com.disney.wdpro.support.permissions.s) null, new jm.f[]{fVar});
    }

    private final boolean launchPermissionRequestForLocation() {
        jm.f fVar = jm.f.LOCATION;
        return com.disney.wdpro.support.permissions.z.i(this, fVar.ordinal(), this, new jm.f[]{fVar});
    }

    private final void launchTutorial() {
        Context context = getContext();
        if (context != null) {
            getNavigator().o(ScanAndGoTutorialActivity.Companion.createNavigationEntry$default(ScanAndGoTutorialActivity.INSTANCE, context, null, 2, null));
        }
    }

    private final void loadCartDataAndObserve() {
        getMyBagViewModel().getBagStatesLiveData().removeObservers(getViewLifecycleOwner());
        getMyBagViewModel().getBagEventsLiveData().removeObservers(getViewLifecycleOwner());
        getMyBagViewModel().getBagStatesLiveData().observe(getViewLifecycleOwner(), new MyBagFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.sag.bag.a0
            public final Object invoke(Object obj) {
                return MyBagFragment.loadCartDataAndObserve$lambda$0(this.a, (MyBagViewModel.BagStates) obj);
            }
        }));
        getMyBagViewModel().getBagEventsLiveData().observe(getViewLifecycleOwner(), new MyBagFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.sag.bag.b0
            public final Object invoke(Object obj) {
                return MyBagFragment.loadCartDataAndObserve$lambda$1(this.a, (MyBagViewModel.BagEvents) obj);
            }
        }));
        MyBagViewModel.checkCartEmpty$default(getMyBagViewModel(), false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadCartDataAndObserve$lambda$0(MyBagFragment myBagFragment, MyBagViewModel.BagStates bagStates) {
        Intrinsics.checkNotNull(bagStates);
        myBagFragment.handleStateChange(bagStates);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadCartDataAndObserve$lambda$1(MyBagFragment myBagFragment, MyBagViewModel.BagEvents bagEvents) {
        Intrinsics.checkNotNull(bagEvents);
        myBagFragment.handleBagEvents(bagEvents);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void locationCheckoutValidatorResult$lambda$0(MyBagFragment myBagFragment, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        myBagFragment.getMyBagViewModel().onCheckoutLocationValidatorResult(activityResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MyBagViewModel myBagViewModel_delegate$lambda$0(MyBagFragment myBagFragment) {
        return (MyBagViewModel) v1.d(myBagFragment, myBagFragment.getViewModelFactory()).a(MyBagViewModel.class);
    }

    private final void navigateToManualEnterCode() {
        Context context = getContext();
        if (context != null) {
            getNavigator().w(ScannerActivity.Companion.createIntent$default(ScannerActivity.INSTANCE, context, true, null, 4, null)).v(SCAN_BARCODE_REQUEST_CODE).r(this).navigate();
        }
    }

    private final void navigateToScanner() {
        Context context = getContext();
        if (context != null) {
            getNavigator().w(ScannerActivity.Companion.createIntent$default(ScannerActivity.INSTANCE, context, false, null, 6, null)).v(SCAN_BARCODE_REQUEST_CODE).r(this).navigate();
        }
    }

    private final void navigateToStoreSelection() {
        getNavigator().o(ScanAndGoStoreListFragment.INSTANCE.createNavigationEntry());
    }

    private final void openDiscountsFaq(String title, String link) {
        getNavigator().o(WebViewFragment.Companion.createNavigationEntry$default(WebViewFragment.INSTANCE, title, link, null, 4, null));
    }

    private final void openGeolocationValidatorToCheckout(String title, int distanceInMeters, List<Coordinates> geolocationCoordinates, List<ContentModel> contentOverride, List<FnbCommonsAnalyticsModel> analyticsModels) {
        LocationValidatorActivity.a aVar = LocationValidatorActivity.Companion;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.locationCheckoutValidatorResult.a(aVar.a(contextRequireContext, new LocationValidatorParams((Coordinates) null, geolocationCoordinates, contentOverride, distanceInMeters, title, true, cq.c.LOCATION_VALIDATOR, analyticsModels, 0, false, false, 1793, (DefaultConstructorMarker) null)));
    }

    private final void prepareForAddingItemsToItemList() {
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding = this.binding;
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding2 = null;
        if (fragmentScanandgoMyBagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding = null;
        }
        RecyclerView recyclerView = fragmentScanandgoMyBagBinding.myBagViewsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "myBagViewsRecyclerView");
        ViewExtensionsKt.makeVisible(recyclerView);
        removeLoaderFragment();
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding3 = this.binding;
        if (fragmentScanandgoMyBagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding3 = null;
        }
        ConstraintLayout root = fragmentScanandgoMyBagBinding3.myBagEmptyBag.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewExtensionsKt.makeGone(root);
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding4 = this.binding;
        if (fragmentScanandgoMyBagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding4 = null;
        }
        ViewExtKt.j(fragmentScanandgoMyBagBinding4.footerScanCheckoutView);
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding5 = this.binding;
        if (fragmentScanandgoMyBagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoMyBagBinding2 = fragmentScanandgoMyBagBinding5;
        }
        ConstraintLayout constraintLayout = fragmentScanandgoMyBagBinding2.myBagFullScreenErrorView;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "myBagFullScreenErrorView");
        ViewExtensionsKt.makeGone(constraintLayout);
    }

    private final void presentEmptyBag(boolean displayTutorial, Facility store, MyBagViewModel.EmptyCopyModel emptyCopies) {
        initHeader(emptyCopies.getAppBarTitle());
        setEmptyBagCopies(emptyCopies);
        if (store != null) {
            setStoreHeader(store);
        }
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding = this.binding;
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding2 = null;
        if (fragmentScanandgoMyBagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding = null;
        }
        ConstraintLayout constraintLayout = fragmentScanandgoMyBagBinding.myBagFullScreenErrorView;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "myBagFullScreenErrorView");
        ViewExtensionsKt.makeGone(constraintLayout);
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding3 = this.binding;
        if (fragmentScanandgoMyBagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding3 = null;
        }
        RecyclerView recyclerView = fragmentScanandgoMyBagBinding3.myBagViewsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "myBagViewsRecyclerView");
        ViewExtensionsKt.makeGone(recyclerView);
        removeLoaderFragment();
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding4 = this.binding;
        if (fragmentScanandgoMyBagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding4 = null;
        }
        ConstraintLayout root = fragmentScanandgoMyBagBinding4.myBagEmptyBag.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewExtensionsKt.makeVisible(root);
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding5 = this.binding;
        if (fragmentScanandgoMyBagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoMyBagBinding2 = fragmentScanandgoMyBagBinding5;
        }
        ViewExtKt.i(fragmentScanandgoMyBagBinding2.footerScanCheckoutView);
        setEmptyBagViewTutorialAction();
        if (displayTutorial) {
            launchTutorial();
        }
    }

    private final void refreshBottomSection(float subtotal, CheckoutViewModel.DisneyVisaDiscountDisclaimerState disneyVisaDiscountDisclaimerState, MyBagItemDelegateAdapter.Model itemAddedOrRemoved, MyBagViewModel.BagCheckoutModel bagCheckoutModel) {
        updateSubtotal(subtotal, bagCheckoutModel);
        handleDisneyVisaDisclaimer(disneyVisaDiscountDisclaimerState);
        addOrRemoveDiscountsFaqLink(bagCheckoutModel.getWhereIsMyDiscount());
        getMyBagViewModel().checkFeesDisclaimerVisibility();
        if (itemAddedOrRemoved != null) {
            updateProp65SectionIfNecessary(itemAddedOrRemoved);
            checkForDvicBannerEligibility();
        }
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding = this.binding;
        if (fragmentScanandgoMyBagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding = null;
        }
        fragmentScanandgoMyBagBinding.myBagViewsRecyclerView.post(new Runnable() { // from class: com.disney.wdpro.sag.bag.g
            @Override // java.lang.Runnable
            public final void run() {
                MyBagFragment.refreshBottomSection$lambda$1(this.a);
            }
        });
    }

    static /* synthetic */ void refreshBottomSection$default(MyBagFragment myBagFragment, float f, CheckoutViewModel.DisneyVisaDiscountDisclaimerState disneyVisaDiscountDisclaimerState, MyBagItemDelegateAdapter.Model model, MyBagViewModel.BagCheckoutModel bagCheckoutModel, int i, Object obj) {
        if ((i & 4) != 0) {
            model = null;
        }
        myBagFragment.refreshBottomSection(f, disneyVisaDiscountDisclaimerState, model, bagCheckoutModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshBottomSection$lambda$1(final MyBagFragment myBagFragment) {
        myBagFragment.fillSpaceForAligningFooterItems(new Function0() { // from class: com.disney.wdpro.sag.bag.h
            public final Object invoke() {
                return MyBagFragment.refreshBottomSection$lambda$1$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit refreshBottomSection$lambda$1$0(MyBagFragment myBagFragment) {
        myBagFragment.updateFooterButtonsLayout();
        myBagFragment.setDisneyVisaDisclaimerAndFooterCheckoutVisibility(0);
        return Unit.INSTANCE;
    }

    private final void refreshEntireSection(Facility store, List<? extends ScanAndGoParcelableViewType> itemList, float subtotal, CheckoutViewModel.DisneyVisaDiscountDisclaimerState disneyVisaDiscountDisclaimerState, String headerTitle, MyBagViewModel.BagCheckoutModel bagCheckoutModel) {
        initHeader(headerTitle);
        if (store != null) {
            setStoreHeader(store);
        }
        prepareForAddingItemsToItemList();
        getRecyclerAdapter().setItemsAndNotify(itemList);
        getMyBagViewModel().updateProp65WarningsSection();
        refreshBottomSection$default(this, subtotal, disneyVisaDiscountDisclaimerState, null, bagCheckoutModel, 4, null);
    }

    private final void requestPreciseLocation(String snowBallHeader, String header, String subHeader, String locationCta) {
        LocationValidatorActivity.a aVar = LocationValidatorActivity.Companion;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        startActivityForResult(aVar.a(contextRequireContext, new LocationValidatorParams((Coordinates) null, (List) null, CollectionsKt.listOf(new ContentModel((String) null, header, subHeader, locationCta, "", cq.a.PRECISE_LOCATION, 1, (DefaultConstructorMarker) null)), 0, snowBallHeader, true, cq.c.PRECISE_LOCATION, (List) null, 0, false, false, 1931, (DefaultConstructorMarker) null)), LOCATION_VALIDATOR_ACTIVITY_REQUEST_CODE);
    }

    private final void restoreAdapterItems(List<? extends ScanAndGoParcelableViewType> itemList) {
        if (itemList == null || itemList.isEmpty()) {
            return;
        }
        getRecyclerAdapter().restoreItems(itemList);
    }

    private final void setDisneyVisaDisclaimerAndFooterCheckoutVisibility(int visibility) {
        View viewFindViewByPosition = getLinearLayoutManager().findViewByPosition(getRecyclerAdapter().getIndexFooter());
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.setVisibility(visibility);
        }
        View viewFindViewByPosition2 = getLinearLayoutManager().findViewByPosition(getRecyclerAdapter().getIndexDisneyDiscount());
        if (viewFindViewByPosition2 != null) {
            viewFindViewByPosition2.setVisibility(visibility);
        }
    }

    private final void setEmptyBagCopies(MyBagViewModel.EmptyCopyModel emptyCopies) {
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding = this.binding;
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding2 = null;
        if (fragmentScanandgoMyBagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding = null;
        }
        fragmentScanandgoMyBagBinding.myBagEmptyBag.emptyBagMessage.setText(emptyCopies.getTitle());
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding3 = this.binding;
        if (fragmentScanandgoMyBagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding3 = null;
        }
        fragmentScanandgoMyBagBinding3.myBagEmptyBag.labelStartScanItems.setText(emptyCopies.getDescription());
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding4 = this.binding;
        if (fragmentScanandgoMyBagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding4 = null;
        }
        fragmentScanandgoMyBagBinding4.myBagEmptyBag.labelViewTutorial.setText(emptyCopies.getViewTutorial());
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding5 = this.binding;
        if (fragmentScanandgoMyBagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoMyBagBinding2 = fragmentScanandgoMyBagBinding5;
        }
        fragmentScanandgoMyBagBinding2.myBagEmptyBag.scanAnItemButton.setText(emptyCopies.getScanCTA());
    }

    private final void setEmptyBagViewTutorialAction() {
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding = this.binding;
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding2 = null;
        if (fragmentScanandgoMyBagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding = null;
        }
        fragmentScanandgoMyBagBinding.myBagEmptyBag.labelViewTutorial.setPaintFlags(8);
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding3 = this.binding;
        if (fragmentScanandgoMyBagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoMyBagBinding2 = fragmentScanandgoMyBagBinding3;
        }
        fragmentScanandgoMyBagBinding2.myBagEmptyBag.labelViewTutorial.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.bag.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyBagFragment.setEmptyBagViewTutorialAction$lambda$0(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setEmptyBagViewTutorialAction$lambda$0(MyBagFragment myBagFragment, View view) {
        myBagFragment.getMyBagViewModel().trackActionViewTutorial();
        myBagFragment.launchTutorial();
    }

    private final void setPaddingTopToViewItem(int indexItem, int paddingTop, final Function0<Unit> actionPost) {
        View viewFindViewByPosition = getLinearLayoutManager().findViewByPosition(indexItem);
        if (viewFindViewByPosition != null) {
            if (viewFindViewByPosition.getPaddingTop() != paddingTop) {
                viewFindViewByPosition.setPadding(0, paddingTop, 0, 0);
            }
            viewFindViewByPosition.post(new Runnable() { // from class: com.disney.wdpro.sag.bag.k
                @Override // java.lang.Runnable
                public final void run() {
                    MyBagFragment.setPaddingTopToViewItem$lambda$0$0(actionPost);
                }
            });
        } else if (actionPost != null) {
            actionPost.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void setPaddingTopToViewItem$default(MyBagFragment myBagFragment, int i, int i2, Function0 function0, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            function0 = null;
        }
        myBagFragment.setPaddingTopToViewItem(i, i2, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setPaddingTopToViewItem$lambda$0$0(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void setStoreHeader(Facility store) {
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding = this.binding;
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding2 = null;
        if (fragmentScanandgoMyBagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding = null;
        }
        fragmentScanandgoMyBagBinding.myBagEmptyBag.headerEmptyBag.storeName.setText(store.getName());
        String ancestorName = FacilityExtensionsKt.getAncestorName(store);
        String ancestorLand = store.getAncestorLand();
        if (ancestorLand != null && ancestorLand.length() != 0) {
            ancestorName = getResources().getString(R.string.scanngo_store_location, store.getAncestorLand(), ancestorName);
        }
        Intrinsics.checkNotNull(ancestorName);
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding3 = this.binding;
        if (fragmentScanandgoMyBagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding3 = null;
        }
        fragmentScanandgoMyBagBinding3.myBagEmptyBag.headerEmptyBag.storeLocation.setText(ancestorName);
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding4 = this.binding;
        if (fragmentScanandgoMyBagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoMyBagBinding2 = fragmentScanandgoMyBagBinding4;
        }
        FullScreenErrorView fullScreenErrorView = fragmentScanandgoMyBagBinding2.myBagFullScreenErrorView;
        String name = store.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        fullScreenErrorView.setStoreInformation(name, ancestorName);
    }

    private final void showBannerError(String title, String message, Function0<Unit> onRetry, Function0<Unit> onDismiss) {
        removeLoaderFragment();
        BannerUtils.showBanner$default(BannerUtils.INSTANCE, getActivity(), title, message, null, null, onRetry, onDismiss, 24, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void showBannerError$default(final MyBagFragment myBagFragment, String str, String str2, Function0 function0, Function0 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        if ((i & 8) != 0) {
            function1 = new Function0() { // from class: com.disney.wdpro.sag.bag.d0
                public final Object invoke() {
                    return MyBagFragment.showBannerError$lambda$0(this.a);
                }
            };
        }
        myBagFragment.showBannerError(str, str2, function0, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showBannerError$lambda$0(MyBagFragment myBagFragment) {
        myBagFragment.onBackPressed();
        return Unit.INSTANCE;
    }

    private final void showDialogSettingsWhenCameraPermissionsAreDenied(String title, String message, String settingsCta, String cancelCta) {
        DialogUtils.showDialog$default(DialogUtils.INSTANCE, getContext(), title, message, settingsCta, new Function0() { // from class: com.disney.wdpro.sag.bag.h0
            public final Object invoke() {
                return MyBagFragment.showDialogSettingsWhenCameraPermissionsAreDenied$lambda$0(this.a);
            }
        }, cancelCta, new Function0() { // from class: com.disney.wdpro.sag.bag.i0
            public final Object invoke() {
                return MyBagFragment.showDialogSettingsWhenCameraPermissionsAreDenied$lambda$1(this.a);
            }
        }, true, 0, 0, 768, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDialogSettingsWhenCameraPermissionsAreDenied$lambda$0(MyBagFragment myBagFragment) {
        myBagFragment.getMyBagViewModel().openAppSettings();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDialogSettingsWhenCameraPermissionsAreDenied$lambda$1(MyBagFragment myBagFragment) {
        myBagFragment.navigateToManualEnterCode();
        return Unit.INSTANCE;
    }

    private final void showDialogSettingsWhenLocationPermissionsAreDenied(String title, String message, String settingsCta, String cancelCta) {
        DialogUtils.showDialog$default(DialogUtils.INSTANCE, getContext(), title, message, settingsCta, new Function0() { // from class: com.disney.wdpro.sag.bag.e
            public final Object invoke() {
                return MyBagFragment.showDialogSettingsWhenLocationPermissionsAreDenied$lambda$0(this.a);
            }
        }, cancelCta, new Function0() { // from class: com.disney.wdpro.sag.bag.f
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, true, 0, 0, 768, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDialogSettingsWhenLocationPermissionsAreDenied$lambda$0(MyBagFragment myBagFragment) {
        Context context = myBagFragment.getContext();
        if (context != null) {
            com.disney.wdpro.support.util.c.a(context);
        }
        return Unit.INSTANCE;
    }

    private final void showEnableLocationMessage(String message, String[] permissions, int[] grantResults) {
        com.disney.wdpro.support.permissions.r rVar = new com.disney.wdpro.support.permissions.r((Map) null, (Map) null, false, 7, (DefaultConstructorMarker) null);
        rVar.a(jm.f.LOCATION, new com.disney.wdpro.support.permissions.p(getString(R.string.scanngo_permission_denied_location_title), message));
        com.disney.wdpro.support.permissions.z.m(this, permissions, grantResults, rVar, getAnalyticsHelper(), this);
    }

    private final void showKeepBagPopup(MyBagViewModel.RestoredCartCopyModel restoredCartCopies) {
        DialogUtils.showDialog$default(DialogUtils.INSTANCE, getActivity(), restoredCartCopies.getTitle(), restoredCartCopies.getMessage(), restoredCartCopies.getDenyCTA(), new Function0() { // from class: com.disney.wdpro.sag.bag.e0
            public final Object invoke() {
                return MyBagFragment.showKeepBagPopup$lambda$0(this.a);
            }
        }, restoredCartCopies.getConfirmCTA(), new Function0() { // from class: com.disney.wdpro.sag.bag.f0
            public final Object invoke() {
                return MyBagFragment.showKeepBagPopup$lambda$1(this.a);
            }
        }, false, 0, 0, 896, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showKeepBagPopup$lambda$0(MyBagFragment myBagFragment) {
        myBagFragment.getMyBagViewModel().notKeepingBag();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showKeepBagPopup$lambda$1(MyBagFragment myBagFragment) {
        myBagFragment.getMyBagViewModel().keepBag();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View, com.disney.wdpro.sag.common.custom.FullScreenErrorView, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void showLocationServicesRequiredScreen(String title, String message, String enableLocationCta) {
        hideListViews();
        HeaderManager headerManager = getHeaderManager();
        headerManager.showActionBarHeaderNoAnimation();
        headerManager.updateTitle(title);
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding = null;
        headerManager.modifyHeaderRightView(null);
        headerManager.hideDismissNavigation();
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding2 = this.binding;
        if (fragmentScanandgoMyBagBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoMyBagBinding = fragmentScanandgoMyBagBinding2;
        }
        ?? r0 = fragmentScanandgoMyBagBinding.myBagFullScreenErrorView;
        Intrinsics.checkNotNull((Object) r0);
        ViewExtensionsKt.makeVisible(r0);
        r0.hideStoreInformation();
        r0.setTitle(title);
        r0.setMessage(message);
        r0.setSecondaryButtonLabel(enableLocationCta);
        r0.setErrorMessageColor(R.color.text_dark_blue);
        r0.hideContainerDivider();
        r0.setSecondaryButtonBehavior(new Function0() { // from class: com.disney.wdpro.sag.bag.y
            public final Object invoke() {
                return MyBagFragment.showLocationServicesRequiredScreen$lambda$1$0(this.a);
            }
        });
        String titleMessageText = r0.getTitleMessageText();
        r0.setTitleContentDescription(titleMessageText);
        getMyBagViewModel().handleAnalytics(MyBagViewModel.AnalyticsStatesAndActions.NOT_SO_FAST, titleMessageText);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showLocationServicesRequiredScreen$lambda$1$0(MyBagFragment myBagFragment) {
        MyBagViewModel.handleAnalytics$default(myBagFragment.getMyBagViewModel(), MyBagViewModel.AnalyticsStatesAndActions.ENABLE_LOCATION_SERVICES, null, 2, null);
        myBagFragment.launchPermissionRequestForLocation();
        return Unit.INSTANCE;
    }

    private final void showPrivacyErrorMessage(String title, String message) {
        BannerUtils.showBanner$default(BannerUtils.INSTANCE, getActivity(), title, message, null, null, null, null, 120, null);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, com.disney.wdpro.sag.common.custom.FullScreenErrorView, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void showStoreClosedDialogScreen(Facility store, String headerTitle, String message, String findStoreCta) {
        initHeader(headerTitle);
        if (store != null) {
            setStoreHeader(store);
        }
        hideListViews();
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding = this.binding;
        if (fragmentScanandgoMyBagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding = null;
        }
        ?? r1 = fragmentScanandgoMyBagBinding.myBagFullScreenErrorView;
        Intrinsics.checkNotNull((Object) r1);
        ViewExtensionsKt.makeVisible(r1);
        r1.setSecondaryButtonLabel(findStoreCta);
        r1.setMessage(message);
        r1.setTitle(null);
        r1.setSecondaryButtonBehavior(new MyBagFragment$showStoreClosedDialogScreen$2$1(this));
        r1.setTitleContentDescription(message);
        r1.setErrorMessageColor(R.color.text_light_gray);
        removeLoaderFragment();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View, com.disney.wdpro.sag.common.custom.FullScreenErrorView, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void showTooFarAwayScreen(String toolbarTitle, String farAwayTitle, String errorMessage, String closeCta) {
        hideListViews();
        HeaderManager headerManager = getHeaderManager();
        headerManager.showActionBarHeaderNoAnimation();
        headerManager.updateTitle(toolbarTitle);
        headerManager.modifyHeaderRightView(null);
        headerManager.showDismissNavigation();
        headerManager.setNavigationBehavior(new Function0() { // from class: com.disney.wdpro.sag.bag.v
            public final Object invoke() {
                return MyBagFragment.showTooFarAwayScreen$lambda$0$0(this.a);
            }
        });
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding = this.binding;
        if (fragmentScanandgoMyBagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding = null;
        }
        ?? r0 = fragmentScanandgoMyBagBinding.myBagFullScreenErrorView;
        Intrinsics.checkNotNull((Object) r0);
        ViewExtensionsKt.makeVisible(r0);
        r0.hideStoreInformation();
        r0.setTitle(farAwayTitle);
        r0.setMessage(errorMessage);
        r0.setSecondaryButtonLabel(null);
        r0.setErrorMessageColor(R.color.text_dark_blue);
        r0.hideContainerDivider();
        r0.setPrimaryButtonLabel(closeCta);
        r0.setPrimaryButtonBehavior(new Function0() { // from class: com.disney.wdpro.sag.bag.x
            public final Object invoke() {
                return MyBagFragment.showTooFarAwayScreen$lambda$1$0(this.a);
            }
        });
        String titleMessageText = r0.getTitleMessageText();
        r0.setTitleContentDescription(titleMessageText);
        getMyBagViewModel().handleAnalytics(MyBagViewModel.AnalyticsStatesAndActions.NOT_SO_FAST, titleMessageText);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showTooFarAwayScreen$lambda$0$0(MyBagFragment myBagFragment) {
        MyBagViewModel.handleAnalytics$default(myBagFragment.getMyBagViewModel(), MyBagViewModel.AnalyticsStatesAndActions.DISMISS, null, 2, null);
        myBagFragment.onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showTooFarAwayScreen$lambda$1$0(MyBagFragment myBagFragment) {
        MyBagViewModel.handleAnalytics$default(myBagFragment.getMyBagViewModel(), MyBagViewModel.AnalyticsStatesAndActions.CLOSE, null, 2, null);
        myBagFragment.onBackPressed();
        return Unit.INSTANCE;
    }

    private final void showWarningPopup(MyBagViewModel.LeaveCopyModel leaveCopyModel) {
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.sag.bag.b
            public final Object invoke() {
                return MyBagFragment.showWarningPopup$lambda$0(this.a);
            }
        };
        DialogUtils.showDialog$default(DialogUtils.INSTANCE, getActivity(), getString(R.string.empty_string), leaveCopyModel.getTitle() + "\n" + leaveCopyModel.getMessage(), leaveCopyModel.getConfirmCTA(), function0, leaveCopyModel.getDenyCTA(), null, false, 0, 0, 960, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showWarningPopup$lambda$0(MyBagFragment myBagFragment) {
        myBagFragment.clearBag();
        if (myBagFragment.launchedFromStoreList) {
            myBagFragment.getNavigator().j();
        } else {
            myBagFragment.abandonFlow();
        }
        return Unit.INSTANCE;
    }

    private final void startFlow() {
        Context context = getContext();
        if (context != null) {
            getMyBagViewModel().startFlow(this.isQRcode, jm.g.e(context, jm.f.LOCATION), this.isPriceCheck, this.navigateDirectlyToScanner);
        }
    }

    private final void updateDvicBannerSection(DvicBannerDelegateAdapter.Model model) {
        if (model != null) {
            getRecyclerAdapter().addDvicBanner(model);
        } else {
            getRecyclerAdapter().removeDvicBanner();
        }
    }

    private final void updateFeesDisclaimer(MyBagViewModel.BagEvents.FeesDisclaimer event) {
        if (event.getVisible()) {
            List items = getRecyclerAdapter().getItems();
            Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
            CollectionsKt.removeAll(items, new Function1() { // from class: com.disney.wdpro.sag.bag.i
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(MyBagFragment.updateFeesDisclaimer$lambda$0((ScanAndGoParcelableViewType) obj));
                }
            });
            getRecyclerAdapter().getItems().add(getRecyclerAdapter().getItems().size(), new FeesDisclaimerDelegateAdapter.Model(event.getText()));
        } else {
            List items2 = getRecyclerAdapter().getItems();
            Intrinsics.checkNotNullExpressionValue(items2, "getItems(...)");
            CollectionsKt.removeAll(items2, new Function1() { // from class: com.disney.wdpro.sag.bag.j
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(MyBagFragment.updateFeesDisclaimer$lambda$1((ScanAndGoParcelableViewType) obj));
                }
            });
        }
        getRecyclerAdapter().notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateFeesDisclaimer$lambda$0(ScanAndGoParcelableViewType scanAndGoParcelableViewType) {
        return scanAndGoParcelableViewType.getViewType() == 4211;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateFeesDisclaimer$lambda$1(ScanAndGoParcelableViewType scanAndGoParcelableViewType) {
        return scanAndGoParcelableViewType.getViewType() == 4211;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateFooterButtonsLayout() {
        int iFindFirstCompletelyVisibleItemPosition = getLinearLayoutManager().findFirstCompletelyVisibleItemPosition();
        int iFindLastCompletelyVisibleItemPosition = getLinearLayoutManager().findLastCompletelyVisibleItemPosition();
        int indexFooter = getRecyclerAdapter().getIndexFooter();
        View viewFindViewByPosition = getLinearLayoutManager().findViewByPosition(indexFooter);
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding = null;
        FooterScanCheckoutView footerScanCheckoutView = viewFindViewByPosition != null ? (FooterScanCheckoutView) viewFindViewByPosition.findViewById(R.id.footerScanCheckoutItemView) : null;
        if (iFindFirstCompletelyVisibleItemPosition > indexFooter || indexFooter > iFindLastCompletelyVisibleItemPosition) {
            FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding2 = this.binding;
            if (fragmentScanandgoMyBagBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentScanandgoMyBagBinding2 = null;
            }
            ViewExtKt.j(fragmentScanandgoMyBagBinding2.footerScanCheckoutView);
            FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding3 = this.binding;
            if (fragmentScanandgoMyBagBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentScanandgoMyBagBinding = fragmentScanandgoMyBagBinding3;
            }
            fragmentScanandgoMyBagBinding.footerScanCheckoutView.showOnlyButtonScan();
            if (footerScanCheckoutView != null) {
                footerScanCheckoutView.showOnlyButtonScan();
                return;
            }
            return;
        }
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding4 = this.binding;
        if (fragmentScanandgoMyBagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding4 = null;
        }
        fragmentScanandgoMyBagBinding4.footerScanCheckoutView.showBothButtonsScanAndCheckout();
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding5 = this.binding;
        if (fragmentScanandgoMyBagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoMyBagBinding = fragmentScanandgoMyBagBinding5;
        }
        ViewExtKt.i(fragmentScanandgoMyBagBinding.footerScanCheckoutView);
        if (footerScanCheckoutView != null) {
            footerScanCheckoutView.showBothButtonsScanAndCheckout();
        }
    }

    private final void updateItemsWithWarning(Map<String, String> itemsWithWarning) {
        if (itemsWithWarning == null || itemsWithWarning.isEmpty()) {
            return;
        }
        List items = getRecyclerAdapter().getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        int i = 0;
        for (Object obj : items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ScanAndGoParcelableViewType scanAndGoParcelableViewType = (ScanAndGoParcelableViewType) obj;
            if (scanAndGoParcelableViewType instanceof MyBagItemDelegateAdapter.Model) {
                MyBagItemDelegateAdapter.Model model = (MyBagItemDelegateAdapter.Model) scanAndGoParcelableViewType;
                if (itemsWithWarning.containsKey(model.getSku())) {
                    String str = itemsWithWarning.get(model.getSku());
                    if (str == null) {
                        str = "";
                    }
                    if (getSession().getShoppingBag().countItems() > 1 && str.length() == 0) {
                        str = ASTERISK;
                    }
                    getRecyclerAdapter().getItems().set(i, new MyBagItemDelegateAdapter.Model(model.getProductId(), model.getSku(), model.getName(), model.getCost(), model.getTotal(), model.getQuantity(), model.getMaxQuantity(), model.getUuid(), model.getProductImage(), model.getProp65Warnings(), str, model.getDiscounts()));
                    getRecyclerAdapter().notifyItemChanged(i);
                }
            }
            i = i2;
        }
    }

    private final void updateProp65SectionIfNecessary(MyBagItemDelegateAdapter.Model itemAddedOrRemoved) {
        if (itemAddedOrRemoved.containsProp65()) {
            getMyBagViewModel().updateProp65WarningsSection();
        }
    }

    private final void updateProp65Warnings(MyBagViewModel.BagEvents.Prop65Warnings event) {
        List items = getRecyclerAdapter().getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        CollectionsKt.removeAll(items, new Function1() { // from class: com.disney.wdpro.sag.bag.d
            public final Object invoke(Object obj) {
                return Boolean.valueOf(MyBagFragment.updateProp65Warnings$lambda$0((ScanAndGoParcelableViewType) obj));
            }
        });
        getRecyclerAdapter().getItems().addAll(event.getWarnings());
        updateItemsWithWarning(event.getSkuWithWarning());
        getRecyclerAdapter().notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateProp65Warnings$lambda$0(ScanAndGoParcelableViewType scanAndGoParcelableViewType) {
        return scanAndGoParcelableViewType.getViewType() == 4207;
    }

    private final void updateSubtotal(float newSubtotal, final MyBagViewModel.BagCheckoutModel bagCheckoutModel) {
        List items = getRecyclerAdapter().getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        Iterator it = items.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((ScanAndGoParcelableViewType) it.next()) instanceof FooterCheckoutTotalWidgetDelegateAdapter.Model) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        final FooterCheckoutTotalWidgetDelegateAdapter.Model model = new FooterCheckoutTotalWidgetDelegateAdapter.Model(newSubtotal, newSubtotal > 0.0f, bagCheckoutModel.getSubtotal(), bagCheckoutModel.getScanCTA(), bagCheckoutModel.getCheckout());
        getRecyclerAdapter().getItems().set(i, model);
        getRecyclerAdapter().notifyItemChanged(i);
        if (isAccessibilityServiceEnabled()) {
            getRecyclerAdapter().notifyDataSetChanged();
        }
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding = this.binding;
        if (fragmentScanandgoMyBagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding = null;
        }
        fragmentScanandgoMyBagBinding.myBagViewsRecyclerView.post(new Runnable() { // from class: com.disney.wdpro.sag.bag.u
            @Override // java.lang.Runnable
            public final void run() {
                MyBagFragment.updateSubtotal$lambda$1(this.a, model, bagCheckoutModel);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateSubtotal$lambda$1(MyBagFragment myBagFragment, FooterCheckoutTotalWidgetDelegateAdapter.Model model, MyBagViewModel.BagCheckoutModel bagCheckoutModel) {
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding = myBagFragment.binding;
        if (fragmentScanandgoMyBagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding = null;
        }
        fragmentScanandgoMyBagBinding.footerScanCheckoutView.setData(model.getSubtotal(), model.getIsCheckoutEnabled(), bagCheckoutModel.getSubtotal(), bagCheckoutModel.getScanCTA(), bagCheckoutModel.getCheckout());
    }

    public /* bridge */ /* synthetic */ void denied(@NotNull jm.f fVar) {
        super.denied(fVar);
    }

    public /* bridge */ /* synthetic */ void deniedPermanently(@NotNull jm.f fVar) {
        super.deniedPermanently(fVar);
    }

    @NotNull
    public final com.disney.wdpro.analytics.k getAnalyticsHelper() {
        com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    @NotNull
    public final ScanAndGoCrashHelper getCrashHelper() {
        ScanAndGoCrashHelper scanAndGoCrashHelper = this.crashHelper;
        if (scanAndGoCrashHelper != null) {
            return scanAndGoCrashHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @Override // com.disney.wdpro.sag.base.ScanAndGoBaseFragment
    @NotNull
    public FullScreenLoaderDialogFragment getFullScreenLoader() {
        return (FullScreenLoaderDialogFragment) this.fullScreenLoader.getValue();
    }

    @NotNull
    public final LinearLayoutManager getLinearLayoutManager() {
        LinearLayoutManager linearLayoutManager = this.linearLayoutManager;
        if (linearLayoutManager != null) {
            return linearLayoutManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linearLayoutManager");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.monitor.l getLocationMonitor() {
        com.disney.wdpro.commons.monitor.l lVar = this.locationMonitor;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
        return null;
    }

    @NotNull
    public final MyBagRecyclerAdapter getRecyclerAdapter() {
        MyBagRecyclerAdapter myBagRecyclerAdapter = this.recyclerAdapter;
        if (myBagRecyclerAdapter != null) {
            return myBagRecyclerAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerAdapter");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<MyBagViewModel> getViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<MyBagViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void granted(@NotNull jm.f permission) {
        Context context;
        Intrinsics.checkNotNullParameter(permission, "permission");
        super.granted(permission);
        jm.f fVar = jm.f.LOCATION;
        if (permission != fVar || (context = getContext()) == null) {
            return;
        }
        MyBagViewModel.startFlow$default(getMyBagViewModel(), this.isQRcode, jm.g.e(context, fVar), false, this.navigateDirectlyToScanner, 4, null);
    }

    @Override // com.disney.wdpro.sag.common.adapter.OnAccessibilityItemFocusedEvent
    public void onAccessibilityFocused(@NotNull View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding = this.binding;
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding2 = null;
        if (fragmentScanandgoMyBagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBinding = null;
        }
        ConstraintLayout constraintLayout = fragmentScanandgoMyBagBinding.footerScanCheckoutView;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "footerScanCheckoutView");
        if (ViewExtensionsKt.isVisible(constraintLayout)) {
            int top = itemView.getTop() + itemView.getHeight();
            FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding3 = this.binding;
            if (fragmentScanandgoMyBagBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentScanandgoMyBagBinding3 = null;
            }
            if (top > fragmentScanandgoMyBagBinding3.footerScanCheckoutView.getTop()) {
                FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBinding4 = this.binding;
                if (fragmentScanandgoMyBagBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentScanandgoMyBagBinding2 = fragmentScanandgoMyBagBinding4;
                }
                fragmentScanandgoMyBagBinding2.myBagViewsRecyclerView.smoothScrollBy(0, itemView.getHeight());
            }
        }
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        String string;
        super.onActivityCreated(savedInstanceState);
        getScanAndGoComponent().getMyBagSubcomponentBuilder().myBagModule(new MyBagModule(this)).build().inject(this);
        Bundle arguments = getArguments();
        boolean z = false;
        this.launchedFromStoreList = arguments != null ? arguments.getBoolean(LAUNCH_FROM_STORE_LIST) : false;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString(FACILITY_ID)) == null) {
            string = "";
        }
        Bundle arguments3 = getArguments();
        ArrayList<String> stringArrayList = arguments3 != null ? arguments3.getStringArrayList(SKUS) : null;
        Bundle arguments4 = getArguments();
        StoreSettings storeSettings = arguments4 != null ? (StoreSettings) arguments4.getParcelable(STORE_SETTINGS) : null;
        Bundle arguments5 = getArguments();
        this.isQRcode = arguments5 != null ? arguments5.getBoolean(IS_QR_CODE) : false;
        Bundle arguments6 = getArguments();
        this.isPriceCheck = arguments6 != null ? arguments6.getBoolean(IS_COMING_FROM_PRICE_CHECK) : false;
        Bundle arguments7 = getArguments();
        this.navigateDirectlyToScanner = arguments7 != null ? arguments7.getBoolean(NAVIGATE_DIRECTLY_TO_SCANNER) : false;
        if (!this.launchedFromStoreList && stringArrayList == null) {
            z = true;
        }
        this.showDismissButton = z;
        if (string.length() > 0) {
            getMyBagViewModel().setSelectedStore(string, stringArrayList, storeSettings);
        }
        initViews();
        loadCartDataAndObserve();
        startFlow();
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        Bundle extras;
        if (requestCode == SCAN_BARCODE_REQUEST_CODE) {
            if (resultCode == -1) {
                handleScannerResult(data);
                return;
            }
            return;
        }
        Integer numValueOf = null;
        if (requestCode == 9002 && (resultCode == 100 || resultCode == 300)) {
            MyBagViewModel.clearBag$default(getMyBagViewModel(), false, 1, null);
            finishFlow();
            return;
        }
        if (requestCode != LOCATION_VALIDATOR_ACTIVITY_REQUEST_CODE) {
            super.onActivityResult(requestCode, resultCode, data);
            return;
        }
        if (data != null && (extras = data.getExtras()) != null) {
            numValueOf = Integer.valueOf(extras.getInt("LOCATION_VALIDATION_RESULT"));
        }
        int iOrdinal = cq.b.Dismiss.ordinal();
        if (numValueOf != null && numValueOf.intValue() == iOrdinal) {
            onBackPressed();
        } else {
            startFlow();
        }
    }

    @Override // com.disney.wdpro.sag.common.OnBackButtonPressedListener
    public void onBackPressed() {
        getMyBagViewModel().checkCartEmpty(true);
    }

    @Override // com.disney.wdpro.sag.bag.adapter.OnBagAdapterEvent
    public void onCancelDialogRemove(@NotNull MyBagItemDelegateAdapter.Model item) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        getMyBagViewModel().onAnalyticsSwipeableBagItem(item, MyBagViewModel.AnalyticsStatesAndActions.BAG_ITEM_DIALOG_REMOVE_CANCEL);
    }

    @Override // com.disney.wdpro.sag.bag.adapter.FooterCheckoutTotalWidgetDelegateAdapter.FooterCheckoutClickListener
    public void onCheckoutButtonClicked() {
        getMyBagViewModel().validatePassToCheckout();
    }

    @Override // com.disney.wdpro.sag.bag.adapter.OnBagAdapterEvent
    public void onConfirmDialogRemove(@NotNull MyBagItemDelegateAdapter.Model item) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        getMyBagViewModel().onAnalyticsSwipeableBagItem(item, MyBagViewModel.AnalyticsStatesAndActions.BAG_ITEM_DIALOG_REMOVE_CONFIRM);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentScanandgoMyBagBinding fragmentScanandgoMyBagBindingInflate = FragmentScanandgoMyBagBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentScanandgoMyBagBindingInflate, "inflate(...)");
        this.binding = fragmentScanandgoMyBagBindingInflate;
        if (fragmentScanandgoMyBagBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoMyBagBindingInflate = null;
        }
        ConstraintLayout constraintLayoutM202getRoot = fragmentScanandgoMyBagBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM202getRoot, "getRoot(...)");
        return constraintLayoutM202getRoot;
    }

    @Override // com.disney.wdpro.sag.bag.adapter.FooterBagDiscountsFaqDa.FooterDiscountsFaqDaListener
    public void onDiscountsFaqClicked() {
        getMyBagViewModel().openDiscountsFaqLink();
    }

    @Override // com.disney.wdpro.sag.bag.adapter.DvicBannerDelegateAdapter.Listener
    public void onDvicBannerClick(@NotNull String analytics, @Nullable String url) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        if (url != null) {
            com.disney.wdpro.fnb.commons.util.h.f(getContext(), url);
        }
        getMyBagViewModel().handleAnalytics(MyBagViewModel.AnalyticsStatesAndActions.DVIC_BANNER_CLICK, analytics);
    }

    @Override // com.disney.wdpro.sag.bag.adapter.OnBagAdapterEvent
    public void onQuantityChangedItem(@NotNull MyBagItemDelegateAdapter.Model item, int quantity) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        getMyBagViewModel().onChangeQuantityItem(item, quantity);
    }

    @Override // com.disney.wdpro.sag.bag.adapter.OnBagAdapterEvent
    public void onRemoveItem(@NotNull MyBagItemDelegateAdapter.Model item) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        getMyBagViewModel().removeBagItem(item);
    }

    @Override // com.disney.wdpro.sag.bag.adapter.OnBagAdapterEvent
    public void onRemoveItemFromSwipe(@NotNull MyBagItemDelegateAdapter.Model item) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        getMyBagViewModel().onAnalyticsSwipeableBagItem(item, MyBagViewModel.AnalyticsStatesAndActions.BAG_ITEM_REMOVE_FROM_SWIPE);
    }

    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        jm.f fVar = jm.f.CAMERA;
        if (requestCode == fVar.ordinal()) {
            if (!(grantResults.length == 0)) {
                handleCameraPermissionsResult(grantResults);
                return;
            }
        }
        if (requestCode == jm.f.LOCATION.ordinal()) {
            handleLocationPermissionsResult(permissions, grantResults);
        } else if (jm.g.d(this, fVar)) {
            getMyBagViewModel().showPrivacySettingsMessage();
        }
    }

    public void onResume() {
        super.onResume();
        if (isAccessibilityServiceEnabled()) {
            getMyBagViewModel().restoreCartIfNotEmpty();
        }
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putParcelableArrayList(MY_BAG_ADAPTER_ITEMS_KEY, getAdapterItems());
    }

    @Override // com.disney.wdpro.sag.bag.adapter.FooterCheckoutTotalWidgetDelegateAdapter.FooterCheckoutClickListener
    public void onScanButtonClicked() {
        if (launchPermissionRequestForCamera()) {
            getMyBagViewModel().openScannerRequested();
        }
    }

    public void onViewStateRestored(@Nullable Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
        if (savedInstanceState != null) {
            if (savedInstanceState.containsKey(MY_BAG_ADAPTER_ITEMS_KEY)) {
                restoreAdapterItems(savedInstanceState.getParcelableArrayList(MY_BAG_ADAPTER_ITEMS_KEY));
            }
            Facility facility = getSession().getFacility();
            if (facility != null) {
                setStoreHeader(facility);
            }
        }
    }

    public final void setAnalyticsHelper(@NotNull com.disney.wdpro.analytics.k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.analyticsHelper = kVar;
    }

    public final void setCrashHelper(@NotNull ScanAndGoCrashHelper scanAndGoCrashHelper) {
        Intrinsics.checkNotNullParameter(scanAndGoCrashHelper, "<set-?>");
        this.crashHelper = scanAndGoCrashHelper;
    }

    public final void setLinearLayoutManager(@NotNull LinearLayoutManager linearLayoutManager) {
        Intrinsics.checkNotNullParameter(linearLayoutManager, "<set-?>");
        this.linearLayoutManager = linearLayoutManager;
    }

    public final void setLocationMonitor(@NotNull com.disney.wdpro.commons.monitor.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.locationMonitor = lVar;
    }

    public final void setRecyclerAdapter(@NotNull MyBagRecyclerAdapter myBagRecyclerAdapter) {
        Intrinsics.checkNotNullParameter(myBagRecyclerAdapter, "<set-?>");
        this.recyclerAdapter = myBagRecyclerAdapter;
    }

    public final void setViewModelFactory(@NotNull com.disney.wdpro.fnb.commons.k<MyBagViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
