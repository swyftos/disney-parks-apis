package com.disney.commerce.hkdlcommercelib.extensions;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.Base64;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.x;
import androidx.navigation.n0;
import com.couchbase.lite.Defaults;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceDpaBasketItemBinding;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceMessageBarBinding;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceShowMoreTextBinding;
import com.disney.commerce.hkdlcommercelib.models.responses.MyPurchaseProductPOI;
import com.disney.commerce.hkdlcommercelib.models.responses.MyPurchaseResponse;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.commerce.hkdlcommercelib.models.ui.Item;
import com.disney.commerce.hkdlcommercelib.models.ui.ItemDetail;
import com.disney.commerce.hkdlcommercelib.models.ui.ProductPackageType;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.utilities.DateTimeUtils;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityParkLocationDisplay;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.appbar.AppBarLayout;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import dh.y;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import ug.m;
import wg.q;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001aA\u0010\u000b\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u000e\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000f\u001a1\u0010\u0015\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u001a)\u0010\u0017\u001a\u00020\u0013*\u00020\u00102\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001e\u001aD\u0010$\u001a\u00020\u001f*\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00192\u0017\u0010#\u001a\u0013\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00030!¢\u0006\u0002\b\"H\u0086\bø\u0001\u0000¢\u0006\u0004\b$\u0010%\u001a8\u0010(\u001a\u00020\u001f*\u00020\u001f2\u0006\u0010'\u001a\u00020&2\u0017\u0010#\u001a\u0013\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00030!¢\u0006\u0002\b\"H\u0086\bø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001a)\u0010/\u001a\u00020**\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u00132\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,¢\u0006\u0004\b/\u00100\u001aM\u00104\u001a\u00020**\u00020*2:\u00103\u001a\u001e\u0012\u001a\b\u0001\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0201\"\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,02¢\u0006\u0004\b4\u00105\u001a\u0019\u00109\u001a\u000208*\u0002062\u0006\u00107\u001a\u00020&¢\u0006\u0004\b9\u0010:\u001a\u0011\u0010<\u001a\u000208*\u00020;¢\u0006\u0004\b<\u0010=\u001a%\u0010@\u001a\u00020\u0003*\u00020>2\u0012\u0010?\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000001\"\u00020\u0000¢\u0006\u0004\b@\u0010A\u001a\u0019\u0010C\u001a\u00020&*\u00020\u001a2\u0006\u0010B\u001a\u00020&¢\u0006\u0004\bC\u0010D\u001a!\u0010I\u001a\u00020\u0003*\u00020E2\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020\u0013¢\u0006\u0004\bI\u0010J\u001a1\u0010O\u001a\u00020\u0003*\u00020K2\u0006\u0010+\u001a\u00020\u00132\u0006\u0010L\u001a\u00020\u00132\u0006\u0010M\u001a\u00020\u00132\u0006\u0010N\u001a\u00020&¢\u0006\u0004\bO\u0010P\u001a;\u0010O\u001a\u00020\u0003*\u00020Q2\u0006\u0010R\u001a\u00020\u00132\u0006\u0010S\u001a\u00020\u00132\u0006\u0010L\u001a\u00020\u00132\u0006\u0010M\u001a\u00020\u00132\b\b\u0002\u0010T\u001a\u000208¢\u0006\u0004\bO\u0010U\u001a)\u0010Z\u001a\u00020\u00032\u0006\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020\u00132\b\b\u0002\u0010Y\u001a\u00020&H\u0002¢\u0006\u0004\bZ\u0010[\u001a#\u0010_\u001a\u00020\u0003*\u00020\\2\u0006\u0010]\u001a\u00020&2\b\b\u0001\u0010^\u001a\u00020&¢\u0006\u0004\b_\u0010`\u001a\u0019\u0010b\u001a\u00020\u0003*\u00020V2\u0006\u0010a\u001a\u00020\u0013¢\u0006\u0004\bb\u0010c\u001a#\u0010g\u001a\u00020\u0013*\u00020\u001a2\b\u0010e\u001a\u0004\u0018\u00010d2\u0006\u0010f\u001a\u00020&¢\u0006\u0004\bg\u0010h\u001a\u0019\u0010j\u001a\u00020i*\u00020&2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\bj\u0010k\u001a1\u0010p\u001a\u00020\u0003*\u00020\u00002\u0006\u0010l\u001a\u00020&2\u0006\u0010m\u001a\u00020&2\u0006\u0010n\u001a\u00020&2\u0006\u0010o\u001a\u00020&¢\u0006\u0004\bp\u0010q\u001a\u0019\u0010t\u001a\u00020\u0003*\u00020r2\u0006\u0010s\u001a\u00020\u0000¢\u0006\u0004\bt\u0010u\u001a#\u0010x\u001a\u00020w*\u00020\u001a2\b\u0010H\u001a\u0004\u0018\u00010\u00132\u0006\u0010v\u001a\u00020\u0013¢\u0006\u0004\bx\u0010y\u001a%\u0010~\u001a\u00020\u0003*\u00020z2\u0006\u0010|\u001a\u00020{2\n\b\u0002\u0010}\u001a\u0004\u0018\u00010&¢\u0006\u0004\b~\u0010\u007f\u001a\u001b\u0010~\u001a\u00020\u0003*\u00020z2\u0007\u0010|\u001a\u00030\u0080\u0001¢\u0006\u0005\b~\u0010\u0081\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0082\u0001"}, d2 = {"Landroid/view/View;", C4Constants.LogDomain.DEFAULT, "duration", C4Constants.LogDomain.DEFAULT, "animateSlidingUp", "(Landroid/view/View;J)V", "slideUpDuration", "fadeOutDelayMs", "fadeOutDuration", "Lkotlin/Function0;", "onEnd", "slideUpWithFadeOut", "(Landroid/view/View;JJJLkotlin/jvm/functions/Function0;)V", "onAnimationEnd", "fadeOut", "(Landroid/view/View;JLkotlin/jvm/functions/Function0;)V", "Lcom/disney/commerce/hkdlcommercelib/constants/AutomationID;", "const", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "map", "setContentDesc", "(Landroid/view/View;Lcom/disney/commerce/hkdlcommercelib/constants/AutomationID;Ljava/util/Map;)V", "applyValue", "(Lcom/disney/commerce/hkdlcommercelib/constants/AutomationID;Ljava/util/Map;)Ljava/lang/String;", "Lcom/disney/commerce/hkdlcommercelib/extensions/DisneyFont;", "Landroid/content/Context;", "context", "Landroid/graphics/Typeface;", "getFont", "(Lcom/disney/commerce/hkdlcommercelib/extensions/DisneyFont;Landroid/content/Context;)Landroid/graphics/Typeface;", "Landroid/text/SpannableStringBuilder;", "disneyFont", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "builderAction", "font", "(Landroid/text/SpannableStringBuilder;Landroid/content/Context;Lcom/disney/commerce/hkdlcommercelib/extensions/DisneyFont;Lkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder;", C4Constants.LogDomain.DEFAULT, "size", "fontSize", "(Landroid/text/SpannableStringBuilder;ILkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder;", "Landroid/text/SpannableString;", "text", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "spans", "modifyOne", "(Landroid/text/SpannableString;Ljava/lang/String;Ljava/util/List;)Landroid/text/SpannableString;", C4Constants.LogDomain.DEFAULT, "Lkotlin/Pair;", "styles", "modify", "(Landroid/text/SpannableString;[Lkotlin/Pair;)Landroid/text/SpannableString;", "Landroidx/navigation/n0;", "destinationId", C4Constants.LogDomain.DEFAULT, "isFragmentInBackStack", "(Landroidx/navigation/n0;I)Z", "Landroid/widget/TextView;", "isEllipsized", "(Landroid/widget/TextView;)Z", "Landroid/view/ViewGroup;", "views", "replaceViews", "(Landroid/view/ViewGroup;[Landroid/view/View;)V", "value", "dp", "(Landroid/content/Context;I)I", "Lcom/disney/hkdlcore/views/components/HKDLToolbar;", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "title", "observe", "(Lcom/disney/hkdlcore/views/components/HKDLToolbar;Lcom/google/android/material/appbar/AppBarLayout;Ljava/lang/String;)V", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceShowMoreTextBinding;", "showMore", "showLess", "maxLines", "set", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceShowMoreTextBinding;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceMessageBarBinding;", "abstract", "full", "isFullVisible", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceMessageBarBinding;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Landroid/widget/ImageView;", "qrCode", "url", "retryCount", "loadQRCode", "(Landroid/widget/ImageView;Ljava/lang/String;I)V", "Landroidx/cardview/widget/CardView;", "stroke", "color", "setBorder", "(Landroidx/cardview/widget/CardView;II)V", MethodChannelParams.DATA, "loadBase64", "(Landroid/widget/ImageView;Ljava/lang/String;)V", "Ljava/util/Locale;", "requestedLocale", "resourceId", "getLocaleStringResource", "(Landroid/content/Context;Ljava/util/Locale;I)Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "dpToPx", "(ILandroid/content/Context;)F", "left", "top", "right", "bottom", "setMargins", "(Landroid/view/View;IIII)V", "Landroidx/core/widget/NestedScrollView;", "targetView", "smoothScrollToTopOfView", "(Landroidx/core/widget/NestedScrollView;Landroid/view/View;)V", "content", "Landroid/text/SpannedString;", "createDPATitleContentSpannedString", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/text/SpannedString;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceDpaBasketItemBinding;", "Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseResponse;", "item", "position", "bind", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceDpaBasketItemBinding;Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseResponse;Ljava/lang/Integer;)V", "Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseProductPOI;", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceDpaBasketItemBinding;Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseProductPOI;)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nViewX.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewX.kt\ncom/disney/commerce/hkdlcommercelib/extensions/ViewXKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 SpannableStringBuilder.kt\nandroidx/core/text/SpannableStringBuilderKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 7 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,589:1\n161#1,2:613\n153#1,2:617\n156#1:628\n164#1:631\n161#1,2:634\n153#1,2:638\n156#1:649\n164#1:652\n216#2,2:590\n74#3,4:592\n74#3,4:596\n41#3,2:608\n87#3:610\n74#3,2:611\n74#3,2:615\n74#3,2:619\n115#3:621\n74#3,4:622\n76#3,2:626\n76#3,2:629\n76#3,2:632\n74#3,2:636\n74#3,2:640\n115#3:642\n74#3,4:643\n76#3,2:647\n76#3,2:650\n43#3:653\n1#4:600\n1869#5,2:601\n1869#5,2:654\n1869#5,2:656\n1869#5,2:658\n1869#5,2:660\n1869#5,2:662\n1869#5,2:664\n1869#5,2:666\n13805#6,2:603\n13805#6,2:605\n255#7:607\n255#7:668\n255#7:669\n*S KotlinDebug\n*F\n+ 1 ViewX.kt\ncom/disney/commerce/hkdlcommercelib/extensions/ViewXKt\n*L\n408#1:613,2\n409#1:617,2\n409#1:628\n408#1:631\n420#1:634,2\n421#1:638,2\n421#1:649\n420#1:652\n131#1:590,2\n153#1:592,4\n161#1:596,4\n405#1:608,2\n407#1:610\n407#1:611,2\n408#1:615,2\n409#1:619,2\n413#1:621\n413#1:622,4\n409#1:626,2\n408#1:629,2\n407#1:632,2\n420#1:636,2\n421#1:640,2\n425#1:642\n425#1:643,4\n421#1:647,2\n420#1:650,2\n405#1:653\n171#1:601,2\n491#1:654,2\n506#1:656,2\n508#1:658,2\n568#1:660,2\n583#1:662,2\n585#1:664,2\n229#1:666,2\n183#1:603,2\n205#1:605,2\n283#1:607\n286#1:668\n287#1:669\n*E\n"})
public final class ViewXKt {

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.extensions.ViewXKt$loadQRCode$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J;\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJA\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/disney/commerce/hkdlcommercelib/extensions/ViewXKt$loadQRCode$1", "Lcom/bumptech/glide/request/f;", "Landroid/graphics/drawable/Drawable;", "Lwg/q;", "e", C4Constants.LogDomain.DEFAULT, "model", "Lmh/i;", "target", C4Constants.LogDomain.DEFAULT, "isFirstResource", "onLoadFailed", "(Lwg/q;Ljava/lang/Object;Lmh/i;Z)Z", "resource", "Lug/a;", "dataSource", "onResourceReady", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;Lmh/i;Lug/a;Z)Z", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class AnonymousClass1 implements com.bumptech.glide.request.f<Drawable> {
        final /* synthetic */ ImageView $qrCode;
        final /* synthetic */ int $retryCount;
        final /* synthetic */ String $url;

        AnonymousClass1(int i, ImageView imageView, String str) {
            this.$retryCount = i;
            this.$qrCode = imageView;
            this.$url = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onLoadFailed$lambda$0(ImageView imageView, String str, int i) {
            ViewXKt.loadQRCode(imageView, str, i - 1);
        }

        public boolean onLoadFailed(q e, Object model, mh.i<Drawable> target, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(target, "target");
            final int i = this.$retryCount;
            if (i <= 0) {
                return false;
            }
            final ImageView imageView = this.$qrCode;
            final String str = this.$url;
            imageView.postDelayed(new Runnable() { // from class: com.disney.commerce.hkdlcommercelib.extensions.k
                @Override // java.lang.Runnable
                public final void run() {
                    ViewXKt.AnonymousClass1.onLoadFailed$lambda$0(imageView, str, i);
                }
            }, 1000L);
            return false;
        }

        public boolean onResourceReady(Drawable resource, Object model, mh.i<Drawable> target, ug.a dataSource, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            return false;
        }

        public /* bridge */ /* synthetic */ boolean onResourceReady(Object obj, Object obj2, mh.i iVar, ug.a aVar, boolean z) {
            return onResourceReady((Drawable) obj, obj2, (mh.i<Drawable>) iVar, aVar, z);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.extensions.ViewXKt$slideUpWithFadeOut$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.extensions.ViewXKt$slideUpWithFadeOut$1", f = "ViewX.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01831 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $fadeOutDelayMs;
        final /* synthetic */ long $fadeOutDuration;
        final /* synthetic */ long $slideUpDuration;
        final /* synthetic */ View $this_slideUpWithFadeOut;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01831(View view, long j, long j2, long j3, Continuation<? super C01831> continuation) {
            super(2, continuation);
            this.$this_slideUpWithFadeOut = view;
            this.$slideUpDuration = j;
            this.$fadeOutDelayMs = j2;
            this.$fadeOutDuration = j3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01831(this.$this_slideUpWithFadeOut, this.$slideUpDuration, this.$fadeOutDelayMs, this.$fadeOutDuration, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ViewXKt.animateSlidingUp(this.$this_slideUpWithFadeOut, this.$slideUpDuration);
                long j = this.$slideUpDuration + this.$fadeOutDelayMs;
                this.label = 1;
                if (z0.b(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ViewXKt.fadeOut$default(this.$this_slideUpWithFadeOut, this.$fadeOutDuration, null, 2, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void animateSlidingUp(final View view, final long j) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.measure(0, 0);
        view.animate().alpha(BitmapDescriptorFactory.HUE_RED).translationYBy(view.getMeasuredHeight()).setDuration(0L).withEndAction(new Runnable() { // from class: com.disney.commerce.hkdlcommercelib.extensions.e
            @Override // java.lang.Runnable
            public final void run() {
                ViewXKt.animateSlidingUp$lambda$0(view, j);
            }
        });
    }

    public static /* synthetic */ void animateSlidingUp$default(View view, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 100;
        }
        animateSlidingUp(view, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateSlidingUp$lambda$0(View view, long j) {
        ViewKt.visible(view);
        view.animate().translationYBy(-view.getMeasuredHeight()).alpha(1.0f).setDuration(j).start();
    }

    public static final String applyValue(AutomationID automationID, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(automationID, "<this>");
        String value = automationID.getValue();
        if (map == null) {
            return value;
        }
        String strReplace$default = value;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            strReplace$default = StringsKt.replace$default(strReplace$default, String.valueOf(entry.getKey()), String.valueOf(entry.getValue()), false, 4, (Object) null);
        }
        return strReplace$default;
    }

    public static /* synthetic */ String applyValue$default(AutomationID automationID, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = null;
        }
        return applyValue(automationID, map);
    }

    public static final void bind(CommerceDpaBasketItemBinding commerceDpaBasketItemBinding, MyPurchaseResponse myPurchaseResponse, Integer num) {
        List<Item> items;
        Item item;
        ItemDetail itemDetail;
        Facility firstPOIFacility;
        ItemDetail itemDetail2;
        Facility firstPOIFacility2;
        List<Item> items2;
        Item item2;
        ItemDetail itemDetail3;
        Intrinsics.checkNotNullParameter(commerceDpaBasketItemBinding, "<this>");
        Intrinsics.checkNotNullParameter(myPurchaseResponse, "item");
        Context context = commerceDpaBasketItemBinding.getRoot().getContext();
        Intrinsics.checkNotNull(context);
        HKDLProductCatalog productInfo = myPurchaseResponse.getProductInfo(context);
        commerceDpaBasketItemBinding.tvName.setText(productInfo != null ? productInfo.getProductName() : null);
        commerceDpaBasketItemBinding.tvDescription.setText(myPurchaseResponse.getGuests().size() + " " + ViewKt.localize(context, "my_purchases_available_guest"));
        commerceDpaBasketItemBinding.tvQuantity.setText(createDPATitleContentSpannedString(context, ViewKt.localize(context, "added_to_basket_quantity"), myPurchaseResponse.getGuests().size() + " " + ViewKt.localize(context, "my_purchases_available_guest")));
        ProductPackageType packageType = (productInfo == null || (items2 = productInfo.getItems()) == null || (item2 = items2.get(0)) == null || (itemDetail3 = item2.getItemDetail()) == null) ? null : itemDetail3.getPackageType();
        ProductPackageType productPackageType = ProductPackageType.SINGLE;
        String str = C4Constants.LogDomain.DEFAULT;
        if (packageType == productPackageType) {
            Facility firstFacility = myPurchaseResponse.getFirstFacility(true, context);
            if (firstFacility != null) {
                TextView textView = commerceDpaBasketItemBinding.tvLocation;
                String ancestorLand = firstFacility.getAncestorLand();
                textView.setText(ancestorLand != null ? ancestorLand.toString() : null);
            }
            String thumbnailURL = productInfo.getThumbnailURL();
            if (thumbnailURL.length() == 0) {
                Item item3 = productInfo.getItem();
                thumbnailURL = String.valueOf((item3 == null || (itemDetail2 = item3.getItemDetail()) == null || (firstPOIFacility2 = itemDetail2.getFirstPOIFacility(true, context)) == null) ? null : firstPOIFacility2.getListImageUrl());
            }
            ImageView imageView = commerceDpaBasketItemBinding.imageView;
            Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
            v80.k.b(thumbnailURL, imageView, (Integer) null, 4, (Object) null);
        } else {
            Facility firstFacility2 = myPurchaseResponse.getFirstFacility(false, context);
            if (firstFacility2 != null) {
                str = ((Object) C4Constants.LogDomain.DEFAULT) + firstFacility2.getName() + "\n";
            }
            String thumbnailURL2 = productInfo != null ? productInfo.getThumbnailURL() : null;
            String strValueOf = (thumbnailURL2 == null || thumbnailURL2.length() == 0) ? String.valueOf((productInfo == null || (items = productInfo.getItems()) == null || (item = items.get(0)) == null || (itemDetail = item.getItemDetail()) == null || (firstPOIFacility = itemDetail.getFirstPOIFacility(false, context)) == null) ? null : firstPOIFacility.getListImageUrl()) : String.valueOf(productInfo != null ? productInfo.getThumbnailURL() : null);
            ImageView imageView2 = commerceDpaBasketItemBinding.imageView;
            Intrinsics.checkNotNullExpressionValue(imageView2, "imageView");
            v80.k.b(strValueOf, imageView2, (Integer) null, 4, (Object) null);
        }
        Date showtime = myPurchaseResponse.getShowtime();
        if (showtime != null) {
            Context context2 = commerceDpaBasketItemBinding.tvDescriptionHint.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            String strLocalize = ViewKt.localize(context2, "my_purchases_available_showtime");
            DateTimeUtils dateTimeUtils = DateTimeUtils.INSTANCE;
            Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
            Intrinsics.checkNotNullExpressionValue(locale, "get(...)");
            str = ((Object) str) + strLocalize + " " + DateTimeUtils.formatTime$default(dateTimeUtils, showtime, null, null, locale, 6, null);
        }
        commerceDpaBasketItemBinding.tvDescriptionHint.setText(str);
        for (TextView textView2 : CollectionsKt.listOf(new TextView[]{commerceDpaBasketItemBinding.tvLocation, commerceDpaBasketItemBinding.tvName, commerceDpaBasketItemBinding.tvDescription, commerceDpaBasketItemBinding.tvQuantity, commerceDpaBasketItemBinding.tvExpiryDate, commerceDpaBasketItemBinding.tvDescriptionHint})) {
            Intrinsics.checkNotNull(textView2);
            CharSequence text = textView2.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            ViewKt.visibleGone(textView2, text.length() > 0);
        }
        for (View view : CollectionsKt.listOf(new View[]{commerceDpaBasketItemBinding.recyclerViewShowtime, commerceDpaBasketItemBinding.loAdjustment, commerceDpaBasketItemBinding.vShowtimeSeparatorTop, commerceDpaBasketItemBinding.vShowtimeSeparatorBottom, commerceDpaBasketItemBinding.vSeparatorTop, commerceDpaBasketItemBinding.tvExpiryDate, commerceDpaBasketItemBinding.tvQuantity})) {
            Intrinsics.checkNotNull(view);
            ViewKt.gone(view);
        }
        for (TextView textView3 : CollectionsKt.listOf(commerceDpaBasketItemBinding.tvDescriptionHint)) {
            Intrinsics.checkNotNull(textView3);
            ViewKt.visible(textView3);
        }
        ImageView imageView3 = commerceDpaBasketItemBinding.imageView;
        Intrinsics.checkNotNullExpressionValue(imageView3, "imageView");
        setContentDesc(imageView3, AutomationID.DPA_IMAGE_PRODUCT_DETAIL, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(num))));
        TextView textView4 = commerceDpaBasketItemBinding.tvName;
        Intrinsics.checkNotNullExpressionValue(textView4, "tvName");
        setContentDesc(textView4, AutomationID.DPA_LABEL_PRODUCT_DETAIL_NAME, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(num))));
        TextView textView5 = commerceDpaBasketItemBinding.tvQuantity;
        Intrinsics.checkNotNullExpressionValue(textView5, "tvQuantity");
        setContentDesc(textView5, AutomationID.DPA_LABEL_PRODUCT_DETAIL_QUANTITY_DESCRIPTION, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(num))));
        TextView textView6 = commerceDpaBasketItemBinding.tvDescription;
        Intrinsics.checkNotNullExpressionValue(textView6, "tvDescription");
        setContentDesc(textView6, AutomationID.DPA_LABEL_PRODUCT_DETAIL_DESCRIPTION, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(num))));
        TextView textView7 = commerceDpaBasketItemBinding.tvDescriptionHint;
        Intrinsics.checkNotNullExpressionValue(textView7, "tvDescriptionHint");
        setContentDesc(textView7, AutomationID.DPA_LABEL_PRODUCT_DETAIL_SHOW_DESCRIPTION, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(num))));
        TextView textView8 = commerceDpaBasketItemBinding.tvLocation;
        Intrinsics.checkNotNullExpressionValue(textView8, "tvLocation");
        setContentDesc(textView8, AutomationID.DPA_LABEL_PRODUCT_DETAIL_LAND, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(num))));
    }

    public static /* synthetic */ void bind$default(CommerceDpaBasketItemBinding commerceDpaBasketItemBinding, MyPurchaseResponse myPurchaseResponse, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = 0;
        }
        bind(commerceDpaBasketItemBinding, myPurchaseResponse, num);
    }

    public static final SpannedString createDPATitleContentSpannedString(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str2, "content");
        int color = androidx.core.content.a.getColor(context, R.color.hyperion_slate_900);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str != null) {
            StyleSpan styleSpan = new StyleSpan(1);
            int length = spannableStringBuilder.length();
            AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(context.getResources().getDimensionPixelSize(R.dimen.font_size_14));
            int length2 = spannableStringBuilder.length();
            DisneyFont disneyFont = DisneyFont.Heavy;
            g80.b bVar = new g80.b(disneyFont != null ? getFont(disneyFont, context) : null);
            int length3 = spannableStringBuilder.length();
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(color);
            int length4 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) (str + "\n"));
            spannableStringBuilder.setSpan(foregroundColorSpan, length4, spannableStringBuilder.length(), 17);
            spannableStringBuilder.setSpan(bVar, length3, spannableStringBuilder.length(), 17);
            spannableStringBuilder.setSpan(absoluteSizeSpan, length2, spannableStringBuilder.length(), 17);
            spannableStringBuilder.setSpan(styleSpan, length, spannableStringBuilder.length(), 17);
        }
        AbsoluteSizeSpan absoluteSizeSpan2 = new AbsoluteSizeSpan(context.getResources().getDimensionPixelSize(R.dimen.font_size_16));
        int length5 = spannableStringBuilder.length();
        DisneyFont disneyFont2 = DisneyFont.Roman;
        g80.b bVar2 = new g80.b(disneyFont2 != null ? getFont(disneyFont2, context) : null);
        int length6 = spannableStringBuilder.length();
        ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(color);
        int length7 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str2);
        spannableStringBuilder.setSpan(foregroundColorSpan2, length7, spannableStringBuilder.length(), 17);
        spannableStringBuilder.setSpan(bVar2, length6, spannableStringBuilder.length(), 17);
        spannableStringBuilder.setSpan(absoluteSizeSpan2, length5, spannableStringBuilder.length(), 17);
        return new SpannedString(spannableStringBuilder);
    }

    public static final int dp(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static final float dpToPx(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return i * context.getResources().getDisplayMetrics().density;
    }

    public static final void fadeOut(View view, long j, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.animate().alpha(BitmapDescriptorFactory.HUE_RED).setDuration(j);
    }

    public static /* synthetic */ void fadeOut$default(View view, long j, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 500;
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        fadeOut(view, j, function0);
    }

    public static final SpannableStringBuilder font(SpannableStringBuilder spannableStringBuilder, Context context, DisneyFont disneyFont, Function1<? super SpannableStringBuilder, Unit> function1) {
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "builderAction");
        g80.b bVar = new g80.b(disneyFont != null ? getFont(disneyFont, context) : null);
        int length = spannableStringBuilder.length();
        function1.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(bVar, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static /* synthetic */ SpannableStringBuilder font$default(SpannableStringBuilder spannableStringBuilder, Context context, DisneyFont disneyFont, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            disneyFont = null;
        }
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "builderAction");
        g80.b bVar = new g80.b(disneyFont != null ? getFont(disneyFont, context) : null);
        int length = spannableStringBuilder.length();
        function1.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(bVar, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder fontSize(SpannableStringBuilder spannableStringBuilder, int i, Function1<? super SpannableStringBuilder, Unit> function1) {
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "<this>");
        Intrinsics.checkNotNullParameter(function1, "builderAction");
        AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(i);
        int length = spannableStringBuilder.length();
        function1.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(absoluteSizeSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static final Typeface getFont(DisneyFont disneyFont, Context context) {
        Intrinsics.checkNotNullParameter(disneyFont, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return h4.h.h(context, disneyFont.getFontID());
    }

    public static final String getLocaleStringResource(Context context, Locale locale, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(locale);
        return context.createConfigurationContext(configuration).getText(i).toString();
    }

    public static final boolean isEllipsized(TextView textView) {
        int lineCount;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Layout layout = textView.getLayout();
        return layout != null && (lineCount = layout.getLineCount()) > 0 && layout.getEllipsisCount(lineCount - 1) > 0;
    }

    public static final boolean isFragmentInBackStack(n0 n0Var, int i) {
        Intrinsics.checkNotNullParameter(n0Var, "<this>");
        try {
            n0Var.r(i);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final void loadBase64(ImageView imageView, String str) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.DATA);
        byte[] bArrDecode = Base64.decode(str, 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        imageView.setImageBitmap(BitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadQRCode(ImageView imageView, String str, int i) {
        com.bumptech.glide.b.t(imageView.getContext()).n(str).y0(new m[]{new dh.i(), new y(imageView.getContext().getResources().getDimensionPixelSize(j70.d.margin_xxlarge))}).e0(j70.c.white).g(wg.j.a).r0(true).Q0(new AnonymousClass1(i, imageView, str)).O0(imageView);
    }

    static /* synthetic */ void loadQRCode$default(ImageView imageView, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 3;
        }
        loadQRCode(imageView, str, i);
    }

    public static final SpannableString modify(SpannableString spannableString, Pair<String, ? extends List<? extends Object>>... pairArr) {
        Intrinsics.checkNotNullParameter(spannableString, "<this>");
        Intrinsics.checkNotNullParameter(pairArr, "styles");
        for (Pair<String, ? extends List<? extends Object>> pair : pairArr) {
            modifyOne(spannableString, (String) pair.getFirst(), (List) pair.getSecond());
        }
        return spannableString;
    }

    public static final SpannableString modifyOne(SpannableString spannableString, String str, List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(spannableString, "<this>");
        Intrinsics.checkNotNullParameter(list, "spans");
        if (str == null) {
            return spannableString;
        }
        int length = 0;
        while (true) {
            String string = spannableString.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String str2 = str;
            int iIndexOf$default = StringsKt.indexOf$default(string, str2, length, false, 4, (Object) null);
            if (iIndexOf$default < 0) {
                return spannableString;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                spannableString.setSpan(it.next(), iIndexOf$default, str2.length() + iIndexOf$default, 33);
            }
            length = iIndexOf$default + str2.length();
            str = str2;
        }
    }

    public static final void observe(final HKDLToolbar hKDLToolbar, AppBarLayout appBarLayout, final String str) {
        Intrinsics.checkNotNullParameter(hKDLToolbar, "<this>");
        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
        Intrinsics.checkNotNullParameter(str, "title");
        appBarLayout.e(new AppBarLayout.h() { // from class: com.disney.commerce.hkdlcommercelib.extensions.h
            public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                ViewXKt.observe$lambda$1(hKDLToolbar, str, appBarLayout2, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$1(HKDLToolbar hKDLToolbar, String str, AppBarLayout appBarLayout, int i) {
        observe$setToolBarStyle(hKDLToolbar, str, Math.abs(i) >= 20);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void observe$setToolBarStyle(HKDLToolbar hKDLToolbar, String str, boolean z) {
        if (!z) {
            str = C4Constants.LogDomain.DEFAULT;
        }
        hKDLToolbar.setNavbarType(new NavbarType.Back(str, false, null, 6, null));
        hKDLToolbar.setBackgroundColor(z ? -1 : 0);
        int color = z ? androidx.core.content.a.getColor(hKDLToolbar.getContext(), j70.c.hyperion_blue_700) : -1;
        Iterator it = CollectionsKt.listOf(new ImageButton[]{hKDLToolbar.getBinding().toolbarIconLeft, hKDLToolbar.getBinding().toolbarIconRight}).iterator();
        while (it.hasNext()) {
            ((ImageButton) it.next()).setColorFilter(color);
        }
        View view = hKDLToolbar.getBinding().separator;
        Intrinsics.checkNotNullExpressionValue(view, "separator");
        ViewKt.visibleGone(view, z);
        hKDLToolbar.getBinding().toolbarTitle.setTextColor(androidx.core.content.a.getColor(hKDLToolbar.getContext(), j70.c.hyperion_slate_900));
    }

    public static final void replaceViews(ViewGroup viewGroup, View... viewArr) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(viewArr, "views");
        viewGroup.removeAllViews();
        for (View view : viewArr) {
            viewGroup.addView(view);
        }
    }

    public static final void set(final CommerceShowMoreTextBinding commerceShowMoreTextBinding, String str, final String str2, final String str3, final int i) {
        Intrinsics.checkNotNullParameter(commerceShowMoreTextBinding, "<this>");
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(str2, "showMore");
        Intrinsics.checkNotNullParameter(str3, "showLess");
        commerceShowMoreTextBinding.tvShowMore.setText(str2);
        commerceShowMoreTextBinding.tvContent.setText(str);
        commerceShowMoreTextBinding.tvContent.post(new Runnable() { // from class: com.disney.commerce.hkdlcommercelib.extensions.i
            @Override // java.lang.Runnable
            public final void run() {
                ViewXKt.set$lambda$0(commerceShowMoreTextBinding, str2, str3);
            }
        });
        commerceShowMoreTextBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.extensions.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewXKt.set$lambda$1(commerceShowMoreTextBinding, i, str2, str3, view);
            }
        });
    }

    public static /* synthetic */ void set$default(CommerceMessageBarBinding commerceMessageBarBinding, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        set(commerceMessageBarBinding, str, str2, str3, str4, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void set$lambda$0(CommerceShowMoreTextBinding commerceShowMoreTextBinding, String str, String str2) {
        TextView textView = commerceShowMoreTextBinding.tvShowMore;
        Intrinsics.checkNotNullExpressionValue(textView, "tvShowMore");
        TextView textView2 = commerceShowMoreTextBinding.tvContent;
        Intrinsics.checkNotNullExpressionValue(textView2, "tvContent");
        ViewKt.visibleGone(textView, isEllipsized(textView2));
        TextView textView3 = commerceShowMoreTextBinding.tvShowMore;
        TextView textView4 = commerceShowMoreTextBinding.tvContent;
        Intrinsics.checkNotNullExpressionValue(textView4, "tvContent");
        if (!isEllipsized(textView4)) {
            str = str2;
        }
        textView3.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void set$lambda$1(final CommerceShowMoreTextBinding commerceShowMoreTextBinding, int i, final String str, final String str2, View view) {
        if (commerceShowMoreTextBinding.tvContent.getMaxLines() != i) {
            commerceShowMoreTextBinding.tvContent.setMaxLines(i);
        } else {
            commerceShowMoreTextBinding.tvContent.setMaxLines(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS);
        }
        commerceShowMoreTextBinding.tvContent.post(new Runnable() { // from class: com.disney.commerce.hkdlcommercelib.extensions.f
            @Override // java.lang.Runnable
            public final void run() {
                ViewXKt.set$lambda$1$0(commerceShowMoreTextBinding, str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void set$lambda$1$0(CommerceShowMoreTextBinding commerceShowMoreTextBinding, String str, String str2) {
        TextView textView = commerceShowMoreTextBinding.tvShowMore;
        TextView textView2 = commerceShowMoreTextBinding.tvContent;
        Intrinsics.checkNotNullExpressionValue(textView2, "tvContent");
        if (!isEllipsized(textView2)) {
            str = str2;
        }
        textView.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void set$lambda$2(CommerceMessageBarBinding commerceMessageBarBinding, String str, String str2, View view) {
        TextView textView = commerceMessageBarBinding.tvFull;
        Intrinsics.checkNotNullExpressionValue(textView, "tvFull");
        TextView textView2 = commerceMessageBarBinding.tvFull;
        Intrinsics.checkNotNullExpressionValue(textView2, "tvFull");
        ViewKt.visibleGone(textView, !(textView2.getVisibility() == 0));
        TextView textView3 = commerceMessageBarBinding.tvShowMore;
        TextView textView4 = commerceMessageBarBinding.tvFull;
        Intrinsics.checkNotNullExpressionValue(textView4, "tvFull");
        if (textView4.getVisibility() != 0) {
            str = str2;
        }
        textView3.setText(str);
    }

    public static final void setBorder(CardView cardView, int i, int i2) {
        Intrinsics.checkNotNullParameter(cardView, "<this>");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setCornerRadius(cardView.getRadius());
        gradientDrawable.setStroke(i, androidx.core.content.a.getColor(cardView.getContext(), i2));
        cardView.setForeground(gradientDrawable);
    }

    public static final void setContentDesc(View view, AutomationID automationID, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(automationID, "const");
        view.setContentDescription(applyValue(automationID, map));
    }

    public static /* synthetic */ void setContentDesc$default(View view, AutomationID automationID, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        setContentDesc(view, automationID, map);
    }

    public static final void setMargins(View view, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(i, i2, i3, i4);
            view.requestLayout();
        }
    }

    public static final void slideUpWithFadeOut(View view, long j, long j2, long j3, Function0<Unit> function0) {
        x xVarA;
        Intrinsics.checkNotNullParameter(view, "<this>");
        e0 context = view.getContext();
        e0 e0Var = context instanceof e0 ? context : null;
        if (e0Var == null || (xVarA = f0.a(e0Var)) == null || kotlinx.coroutines.i.d(xVarA, (CoroutineContext) null, (r0) null, new C01831(view, j, j2, j3, null), 3, (Object) null) == null) {
            kotlinx.coroutines.i.d(q0.a(g1.c()), (CoroutineContext) null, (r0) null, new ViewXKt$slideUpWithFadeOut$2$1(view, j, j2, j3, function0, null), 3, (Object) null);
        }
    }

    public static final void smoothScrollToTopOfView(NestedScrollView nestedScrollView, View view) {
        Intrinsics.checkNotNullParameter(nestedScrollView, "<this>");
        Intrinsics.checkNotNullParameter(view, "targetView");
        if (nestedScrollView.getWidth() == 0 || nestedScrollView.getHeight() == 0) {
            nestedScrollView.measure(0, 0);
            nestedScrollView.layout(0, 0, nestedScrollView.getMeasuredWidth(), nestedScrollView.getMeasuredHeight());
        }
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        nestedScrollView.offsetDescendantRectToMyCoords(view, rect);
        nestedScrollView.W(0, rect.top - nestedScrollView.getContext().getResources().getDimensionPixelSize(R.dimen.action_bar_height));
    }

    public static final void set(final CommerceMessageBarBinding commerceMessageBarBinding, String str, String str2, final String str3, final String str4, boolean z) {
        Intrinsics.checkNotNullParameter(commerceMessageBarBinding, "<this>");
        Intrinsics.checkNotNullParameter(str, "abstract");
        Intrinsics.checkNotNullParameter(str2, "full");
        Intrinsics.checkNotNullParameter(str3, "showMore");
        Intrinsics.checkNotNullParameter(str4, "showLess");
        ImageView imageView = commerceMessageBarBinding.imgMessageBar;
        Intrinsics.checkNotNullExpressionValue(imageView, "imgMessageBar");
        setContentDesc$default(imageView, AutomationID.DPA_IMAGE_NOTICE, null, 2, null);
        TextView textView = commerceMessageBarBinding.tvAbstract;
        Intrinsics.checkNotNullExpressionValue(textView, "tvAbstract");
        setContentDesc$default(textView, AutomationID.DPA_LABEL_CLOSE_EARLY_TODAY, null, 2, null);
        TextView textView2 = commerceMessageBarBinding.tvShowMore;
        Intrinsics.checkNotNullExpressionValue(textView2, "tvShowMore");
        setContentDesc$default(textView2, AutomationID.DPA_BUTTON_SHOW_MORE, null, 2, null);
        commerceMessageBarBinding.tvAbstract.setText(str);
        commerceMessageBarBinding.tvFull.setText(str2);
        TextView textView3 = commerceMessageBarBinding.tvFull;
        Intrinsics.checkNotNullExpressionValue(textView3, "tvFull");
        ViewKt.visibleGone(textView3, z);
        TextView textView4 = commerceMessageBarBinding.tvShowMore;
        TextView textView5 = commerceMessageBarBinding.tvFull;
        Intrinsics.checkNotNullExpressionValue(textView5, "tvFull");
        textView4.setText(textView5.getVisibility() == 0 ? str4 : str3);
        commerceMessageBarBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.extensions.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewXKt.set$lambda$2(commerceMessageBarBinding, str4, str3, view);
            }
        });
    }

    public static final void bind(CommerceDpaBasketItemBinding commerceDpaBasketItemBinding, MyPurchaseProductPOI myPurchaseProductPOI) {
        FacilityParkLocationDisplay locations;
        Intrinsics.checkNotNullParameter(commerceDpaBasketItemBinding, "<this>");
        Intrinsics.checkNotNullParameter(myPurchaseProductPOI, "item");
        Context context = commerceDpaBasketItemBinding.getRoot().getContext();
        Intrinsics.checkNotNull(context);
        Facility facilityInfo = myPurchaseProductPOI.getFacilityInfo(context);
        commerceDpaBasketItemBinding.tvLocation.setText((facilityInfo == null || (locations = facilityInfo.getLocations()) == null) ? null : locations.getDetailsFromList());
        commerceDpaBasketItemBinding.tvName.setText(facilityInfo != null ? facilityInfo.getName() : null);
        Date timeslot = myPurchaseProductPOI.getTimeslot();
        if (timeslot != null) {
            TextView textView = commerceDpaBasketItemBinding.tvDescriptionHint;
            Context context2 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            String strLocalize = ViewKt.localize(context2, "my_purchases_detail_reserved_showtime");
            DateTimeUtils dateTimeUtils = DateTimeUtils.INSTANCE;
            Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
            Intrinsics.checkNotNullExpressionValue(locale, "get(...)");
            textView.setText(strLocalize + " " + DateTimeUtils.formatTime$default(dateTimeUtils, timeslot, null, null, locale, 6, null));
        }
        if (facilityInfo != null && facilityInfo.getDuration() != null) {
            TextView textView2 = commerceDpaBasketItemBinding.tvDescription;
            String strLocalize2 = ViewKt.localize(context, "dpa_detail_page_duration");
            String duration = facilityInfo.getDuration();
            textView2.setText(StringsKt.replace$default(strLocalize2, "{{mins}}", String.valueOf(duration != null ? CoreXKt.readableDuration(duration) : null), false, 4, (Object) null));
        }
        Iterator it = CollectionsKt.listOf(new TextView[]{commerceDpaBasketItemBinding.tvLocation, commerceDpaBasketItemBinding.tvName, commerceDpaBasketItemBinding.tvDescription, commerceDpaBasketItemBinding.tvQuantity, commerceDpaBasketItemBinding.tvExpiryDate, commerceDpaBasketItemBinding.tvDescriptionHint}).iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            TextView textView3 = (TextView) it.next();
            Intrinsics.checkNotNull(textView3);
            CharSequence text = textView3.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() <= 0) {
                z = false;
            }
            ViewKt.visibleGone(textView3, z);
        }
        String strValueOf = String.valueOf(facilityInfo != null ? facilityInfo.getListImageUrl() : null);
        ImageView imageView = commerceDpaBasketItemBinding.imageView;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        v80.k.b(strValueOf, imageView, (Integer) null, 4, (Object) null);
        for (View view : CollectionsKt.listOf(new View[]{commerceDpaBasketItemBinding.recyclerViewShowtime, commerceDpaBasketItemBinding.loAdjustment, commerceDpaBasketItemBinding.vShowtimeSeparatorTop, commerceDpaBasketItemBinding.vShowtimeSeparatorBottom, commerceDpaBasketItemBinding.vSeparatorTop, commerceDpaBasketItemBinding.tvExpiryDate, commerceDpaBasketItemBinding.tvQuantity})) {
            Intrinsics.checkNotNull(view);
            ViewKt.gone(view);
        }
        for (TextView textView4 : CollectionsKt.listOf(commerceDpaBasketItemBinding.tvDescriptionHint)) {
            Intrinsics.checkNotNull(textView4);
            ViewKt.visible(textView4);
        }
    }
}
