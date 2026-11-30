package com.disney.commerce.hkdlcommercelib.models.ui;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.domain.entity.ProductDiscountPrice;
import com.disney.commerce.hkdlcommercelib.extensions.CommerceXKt;
import com.disney.commerce.hkdlcommercelib.extensions.CoreXKt;
import com.disney.commerce.hkdlcommercelib.extensions.DisneyFont;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.models.responses.ItemOptionGroup;
import com.disney.hkdlcore.data.model.OnePlatformImportantDetail;
import com.disney.hkdlcore.extensions.ViewKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bù\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\t\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\t\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b#\u0010$J\u0006\u0010M\u001a\u00020\"J\u0006\u0010N\u001a\u00020\u0012J\u0006\u0010O\u001a\u00020\"Jg\u0010P\u001a\b\u0012\u0004\u0012\u00020Q0\t2\u0006\u0010R\u001a\u00020S2\b\b\u0002\u0010T\u001a\u00020\"2\u0016\b\u0002\u0010U\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020W\u0018\u00010V2\n\b\u0002\u0010X\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\u00032\b\u0010Z\u001a\u0004\u0018\u00010\u00032\b\u0010[\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\\J\u000e\u0010i\u001a\b\u0012\u0004\u0012\u00020j0\tH\u0002J\u000e\u0010k\u001a\u00020l2\u0006\u0010R\u001a\u00020SJ\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\t\u0010o\u001a\u00020\u0003HÆ\u0003J\t\u0010p\u001a\u00020\u0003HÆ\u0003J\t\u0010q\u001a\u00020\u0003HÆ\u0003J\u0011\u0010r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\t\u0010s\u001a\u00020\u0003HÆ\u0003J\t\u0010t\u001a\u00020\u0003HÆ\u0003J\t\u0010u\u001a\u00020\u0003HÆ\u0003J\t\u0010v\u001a\u00020\u000eHÆ\u0003J\t\u0010w\u001a\u00020\u0003HÆ\u0003J\u0011\u0010x\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\t\u0010y\u001a\u00020\u0012HÆ\u0003J\t\u0010z\u001a\u00020\u0014HÆ\u0003J\t\u0010{\u001a\u00020\u0014HÆ\u0003J\u000f\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00170\tHÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u007f\u001a\u00020\u0003HÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010\u0081\u0001\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\tHÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010 HÆ\u0003J\u0011\u0010\u0084\u0001\u001a\u0004\u0018\u00010\"HÆ\u0003¢\u0006\u0002\u0010HJª\u0002\u0010\u0085\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\t2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"HÆ\u0001¢\u0006\u0003\u0010\u0086\u0001J\u0007\u0010\u0087\u0001\u001a\u00020\u0014J\u0016\u0010\u0088\u0001\u001a\u00020\"2\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u008a\u0001HÖ\u0003J\n\u0010\u008b\u0001\u001a\u00020\u0014HÖ\u0001J\n\u0010\u008c\u0001\u001a\u00020\u0003HÖ\u0001J\u001b\u0010\u008d\u0001\u001a\u00030\u008e\u00012\b\u0010\u008f\u0001\u001a\u00030\u0090\u00012\u0007\u0010\u0091\u0001\u001a\u00020\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010&R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010&R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010&R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010&R\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b5\u0010.R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u0015\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b:\u00109R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\t¢\u0006\b\n\u0000\u001a\u0004\b;\u0010.R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010&R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010&R\u001a\u0010\u001a\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010&\"\u0004\b?\u0010(R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010&R\u0019\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bA\u0010.R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010&R\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0015\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\n\n\u0002\u0010I\u001a\u0004\bG\u0010HR\u0013\u0010J\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0013\u0010]\u001a\u0004\u0018\u00010^8F¢\u0006\u0006\u001a\u0004\b_\u0010`R\u0017\u0010a\u001a\u00020\"¢\u0006\u000e\n\u0000\u0012\u0004\bb\u0010c\u001a\u0004\ba\u0010dR\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020^0\t8F¢\u0006\u0006\u001a\u0004\bf\u0010.R\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020^0\t8F¢\u0006\u0006\u001a\u0004\bh\u0010.¨\u0006\u0092\u0001"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "Landroid/os/Parcelable;", "signature", C4Constants.LogDomain.DEFAULT, "productId", "productCode", "productType", "productSubType", "productTag", C4Constants.LogDomain.DEFAULT, "productName", "productNameEn", "productDescription", "productDetail", "Lcom/disney/commerce/hkdlcommercelib/models/ui/ProductDetail;", "imageURL", "additionalImageURLs", "unitPrice", C4Constants.LogDomain.DEFAULT, "displayOrder", C4Constants.LogDomain.DEFAULT, "maxQtyAllowedPerOrder", "items", "Lcom/disney/commerce/hkdlcommercelib/models/ui/Item;", "tncUrl", "cancelPolicyUrl", "thumbnailURL", "unit", "poiLocationsForSales", "Lcom/disney/commerce/hkdlcommercelib/models/ui/POILocationsForSales;", "analyticsKey", "discountPrice", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/ProductDiscountPrice;", "availableForSale", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/models/ui/ProductDetail;Ljava/lang/String;Ljava/util/List;DIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/domain/entity/ProductDiscountPrice;Ljava/lang/Boolean;)V", "getSignature", "()Ljava/lang/String;", "setSignature", "(Ljava/lang/String;)V", "getProductId", "getProductCode", "getProductType", "getProductSubType", "getProductTag", "()Ljava/util/List;", "getProductName", "getProductNameEn", "getProductDescription", "getProductDetail", "()Lcom/disney/commerce/hkdlcommercelib/models/ui/ProductDetail;", "getImageURL", "getAdditionalImageURLs", "getUnitPrice", "()D", "getDisplayOrder", "()I", "getMaxQtyAllowedPerOrder", "getItems", "getTncUrl", "getCancelPolicyUrl", "getThumbnailURL", "setThumbnailURL", "getUnit", "getPoiLocationsForSales", "getAnalyticsKey", "getDiscountPrice", "()Lcom/disney/commerce/hkdlcommercelib/domain/entity/ProductDiscountPrice;", "setDiscountPrice", "(Lcom/disney/commerce/hkdlcommercelib/domain/entity/ProductDiscountPrice;)V", "getAvailableForSale", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "item", "getItem", "()Lcom/disney/commerce/hkdlcommercelib/models/ui/Item;", "isItemOptionGroupNotEmpty", "getDisplayPrice", "isProductTypeFood", "productDetailSection", "Lcom/disney/commerce/hkdlcommercelib/models/ui/DPADetailSection;", "context", "Landroid/content/Context;", "isPurchase", "importantDetails", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/data/model/OnePlatformImportantDetail;", "poiListCount", "howToUseDeeplink", "cancelPolicy", "tnc", "(Landroid/content/Context;ZLjava/util/Map;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "singlePOIOrNull", "Lcom/disney/commerce/hkdlcommercelib/models/ui/POIInfo;", "getSinglePOIOrNull", "()Lcom/disney/commerce/hkdlcommercelib/models/ui/POIInfo;", "isSinglePOIOrNull", "isSinglePOIOrNull$annotations", "()V", "()Z", "shows", "getShows", "attractions", "getAttractions", "toSectionPackages", "Lcom/disney/commerce/hkdlcommercelib/models/ui/DPADetailSectionItem;", "priceSpan", "Landroid/text/SpannedString;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/models/ui/ProductDetail;Ljava/lang/String;Ljava/util/List;DIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/domain/entity/ProductDiscountPrice;Ljava/lang/Boolean;)Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "describeContents", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nHKDLProductCatalog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLProductCatalog.kt\ncom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SpannableStringBuilder.kt\nandroidx/core/text/SpannableStringBuilderKt\n+ 5 ViewX.kt\ncom/disney/commerce/hkdlcommercelib/extensions/ViewXKt\n*L\n1#1,500:1\n1617#2,9:501\n1869#2:510\n1870#2:512\n1626#2:513\n1563#2:515\n1634#2,3:516\n1617#2,9:519\n1869#2:528\n1870#2:530\n1626#2:531\n1617#2,9:532\n1869#2:541\n1870#2:543\n1626#2:544\n774#2:545\n865#2,2:546\n774#2:548\n865#2,2:549\n774#2:551\n865#2,2:552\n1869#2,2:554\n1#3:511\n1#3:514\n1#3:529\n1#3:542\n41#4,2:556\n115#4:558\n74#4,2:559\n87#4:561\n74#4,2:562\n74#4,2:566\n74#4,4:570\n76#4,2:575\n76#4,2:578\n74#4,2:582\n74#4,4:586\n76#4,2:591\n76#4,2:594\n43#4:596\n153#5,2:564\n161#5,2:568\n164#5:574\n156#5:577\n153#5,2:580\n161#5,2:584\n164#5:590\n156#5:593\n*S KotlinDebug\n*F\n+ 1 HKDLProductCatalog.kt\ncom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog\n*L\n62#1:501,9\n62#1:510\n62#1:512\n62#1:513\n111#1:515\n111#1:516,3\n123#1:519,9\n123#1:528\n123#1:530\n123#1:531\n130#1:532,9\n130#1:541\n130#1:543\n130#1:544\n194#1:545\n194#1:546,2\n197#1:548\n197#1:549,2\n207#1:551\n207#1:552,2\n208#1:554,2\n62#1:511\n123#1:529\n130#1:542\n217#1:556,2\n218#1:558\n218#1:559,2\n219#1:561\n219#1:562,2\n220#1:566,2\n221#1:570,4\n220#1:575,2\n219#1:578,2\n235#1:582,2\n236#1:586,4\n235#1:591,2\n218#1:594,2\n217#1:596\n220#1:564,2\n221#1:568,2\n221#1:574\n220#1:577\n235#1:580,2\n236#1:584,2\n236#1:590\n235#1:593\n*E\n"})
public final /* data */ class HKDLProductCatalog implements Parcelable {
    private final List<String> additionalImageURLs;
    private final String analyticsKey;
    private final Boolean availableForSale;
    private final String cancelPolicyUrl;
    private ProductDiscountPrice discountPrice;
    private final int displayOrder;
    private final String imageURL;
    private final boolean isSinglePOIOrNull;
    private final List<Item> items;
    private final int maxQtyAllowedPerOrder;
    private final List<POILocationsForSales> poiLocationsForSales;
    private final String productCode;
    private final String productDescription;
    private final ProductDetail productDetail;
    private final String productId;
    private final String productName;
    private final String productNameEn;
    private final String productSubType;
    private final List<String> productTag;
    private final String productType;
    private String signature;
    private String thumbnailURL;
    private final String tncUrl;
    private final String unit;
    private final double unitPrice;
    public static final Parcelable.Creator<HKDLProductCatalog> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<HKDLProductCatalog> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HKDLProductCatalog createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            ProductDetail productDetailCreateFromParcel = ProductDetail.CREATOR.createFromParcel(parcel);
            String string9 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            double d = parcel.readDouble();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i3);
            int i4 = 0;
            while (i4 != i3) {
                arrayList3.add(Item.CREATOR.createFromParcel(parcel));
                i4++;
                i3 = i3;
            }
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
                arrayList2 = arrayList3;
            } else {
                int i5 = parcel.readInt();
                arrayList = new ArrayList(i5);
                int i6 = 0;
                while (i6 != i5) {
                    arrayList.add(POILocationsForSales.CREATOR.createFromParcel(parcel));
                    i6++;
                    i5 = i5;
                }
                arrayList2 = arrayList3;
            }
            String string14 = parcel.readString();
            ProductDiscountPrice productDiscountPriceCreateFromParcel = parcel.readInt() == 0 ? null : ProductDiscountPrice.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new HKDLProductCatalog(string, string2, string3, string4, string5, arrayListCreateStringArrayList, string6, string7, string8, productDetailCreateFromParcel, string9, arrayListCreateStringArrayList2, d, i, i2, arrayList2, string10, string11, string12, string13, arrayList, string14, productDiscountPriceCreateFromParcel, boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HKDLProductCatalog[] newArray(int i) {
            return new HKDLProductCatalog[i];
        }
    }

    public HKDLProductCatalog(String str, String str2, String str3, String str4, String str5, List<String> list, String str6, String str7, String str8, ProductDetail productDetail, String str9, List<String> list2, double d, int i, int i2, List<Item> list3, String str10, String str11, String str12, String str13, List<POILocationsForSales> list4, String str14, ProductDiscountPrice productDiscountPrice, Boolean bool) {
        Intrinsics.checkNotNullParameter(str, "signature");
        Intrinsics.checkNotNullParameter(str2, "productId");
        Intrinsics.checkNotNullParameter(str3, "productCode");
        Intrinsics.checkNotNullParameter(str4, "productType");
        Intrinsics.checkNotNullParameter(str5, "productSubType");
        Intrinsics.checkNotNullParameter(str6, "productName");
        Intrinsics.checkNotNullParameter(str7, "productNameEn");
        Intrinsics.checkNotNullParameter(str8, "productDescription");
        Intrinsics.checkNotNullParameter(productDetail, "productDetail");
        Intrinsics.checkNotNullParameter(str9, "imageURL");
        Intrinsics.checkNotNullParameter(list3, "items");
        Intrinsics.checkNotNullParameter(str12, "thumbnailURL");
        this.signature = str;
        this.productId = str2;
        this.productCode = str3;
        this.productType = str4;
        this.productSubType = str5;
        this.productTag = list;
        this.productName = str6;
        this.productNameEn = str7;
        this.productDescription = str8;
        this.productDetail = productDetail;
        this.imageURL = str9;
        this.additionalImageURLs = list2;
        this.unitPrice = d;
        this.displayOrder = i;
        this.maxQtyAllowedPerOrder = i2;
        this.items = list3;
        this.tncUrl = str10;
        this.cancelPolicyUrl = str11;
        this.thumbnailURL = str12;
        this.unit = str13;
        this.poiLocationsForSales = list4;
        this.analyticsKey = str14;
        this.discountPrice = productDiscountPrice;
        this.availableForSale = bool;
        boolean z = true;
        if (getItem() != null) {
            Item item = getItem();
            Intrinsics.checkNotNull(item);
            if (item.getItemDetail().getPoiList().size() > 1) {
                z = false;
            }
        }
        this.isSinglePOIOrNull = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HKDLProductCatalog copy$default(HKDLProductCatalog hKDLProductCatalog, String str, String str2, String str3, String str4, String str5, List list, String str6, String str7, String str8, ProductDetail productDetail, String str9, List list2, double d, int i, int i2, List list3, String str10, String str11, String str12, String str13, List list4, String str14, ProductDiscountPrice productDiscountPrice, Boolean bool, int i3, Object obj) {
        Boolean bool2;
        ProductDiscountPrice productDiscountPrice2;
        String str15 = (i3 & 1) != 0 ? hKDLProductCatalog.signature : str;
        String str16 = (i3 & 2) != 0 ? hKDLProductCatalog.productId : str2;
        String str17 = (i3 & 4) != 0 ? hKDLProductCatalog.productCode : str3;
        String str18 = (i3 & 8) != 0 ? hKDLProductCatalog.productType : str4;
        String str19 = (i3 & 16) != 0 ? hKDLProductCatalog.productSubType : str5;
        List list5 = (i3 & 32) != 0 ? hKDLProductCatalog.productTag : list;
        String str20 = (i3 & 64) != 0 ? hKDLProductCatalog.productName : str6;
        String str21 = (i3 & 128) != 0 ? hKDLProductCatalog.productNameEn : str7;
        String str22 = (i3 & 256) != 0 ? hKDLProductCatalog.productDescription : str8;
        ProductDetail productDetail2 = (i3 & 512) != 0 ? hKDLProductCatalog.productDetail : productDetail;
        String str23 = (i3 & 1024) != 0 ? hKDLProductCatalog.imageURL : str9;
        List list6 = (i3 & 2048) != 0 ? hKDLProductCatalog.additionalImageURLs : list2;
        double d2 = (i3 & C4Constants.DocumentFlags.EXISTS) != 0 ? hKDLProductCatalog.unitPrice : d;
        String str24 = str15;
        int i4 = (i3 & 8192) != 0 ? hKDLProductCatalog.displayOrder : i;
        int i5 = (i3 & 16384) != 0 ? hKDLProductCatalog.maxQtyAllowedPerOrder : i2;
        List list7 = (i3 & 32768) != 0 ? hKDLProductCatalog.items : list3;
        String str25 = (i3 & 65536) != 0 ? hKDLProductCatalog.tncUrl : str10;
        String str26 = (i3 & 131072) != 0 ? hKDLProductCatalog.cancelPolicyUrl : str11;
        String str27 = (i3 & 262144) != 0 ? hKDLProductCatalog.thumbnailURL : str12;
        String str28 = (i3 & 524288) != 0 ? hKDLProductCatalog.unit : str13;
        List list8 = (i3 & 1048576) != 0 ? hKDLProductCatalog.poiLocationsForSales : list4;
        String str29 = (i3 & 2097152) != 0 ? hKDLProductCatalog.analyticsKey : str14;
        ProductDiscountPrice productDiscountPrice3 = (i3 & 4194304) != 0 ? hKDLProductCatalog.discountPrice : productDiscountPrice;
        if ((i3 & 8388608) != 0) {
            productDiscountPrice2 = productDiscountPrice3;
            bool2 = hKDLProductCatalog.availableForSale;
        } else {
            bool2 = bool;
            productDiscountPrice2 = productDiscountPrice3;
        }
        return hKDLProductCatalog.copy(str24, str16, str17, str18, str19, list5, str20, str21, str22, productDetail2, str23, list6, d2, i4, i5, list7, str25, str26, str27, str28, list8, str29, productDiscountPrice2, bool2);
    }

    public static /* synthetic */ void isSinglePOIOrNull$annotations() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List productDetailSection$default(HKDLProductCatalog hKDLProductCatalog, Context context, boolean z, Map map, Integer num, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((i & 8) != 0) {
            num = 0;
        }
        if ((i & 16) != 0) {
            str = null;
        }
        return hKDLProductCatalog.productDetailSection(context, z, map, num, str, str2, str3);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final List<DPADetailSectionItem> toSectionPackages() throws NoWhenBranchMatchedException {
        boolean z = this.isSinglePOIOrNull;
        if (z) {
            return CollectionsKt.emptyList();
        }
        if (z) {
            throw new NoWhenBranchMatchedException();
        }
        ArrayList arrayList = new ArrayList();
        List listListOf = CollectionsKt.listOf(new DPAPackageItem[]{new DPAPackageItem.Attraction(getAttractions()), new DPAPackageItem.Show(getShows())});
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listListOf) {
            if (!((DPAPackageItem) obj).getItems().isEmpty()) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(new DPADetailSectionItem.Package((DPAPackageItem) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ProductDetail getProductDetail() {
        return this.productDetail;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getImageURL() {
        return this.imageURL;
    }

    public final List<String> component12() {
        return this.additionalImageURLs;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final double getUnitPrice() {
        return this.unitPrice;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getMaxQtyAllowedPerOrder() {
        return this.maxQtyAllowedPerOrder;
    }

    public final List<Item> component16() {
        return this.items;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getTncUrl() {
        return this.tncUrl;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getCancelPolicyUrl() {
        return this.cancelPolicyUrl;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getThumbnailURL() {
        return this.thumbnailURL;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getUnit() {
        return this.unit;
    }

    public final List<POILocationsForSales> component21() {
        return this.poiLocationsForSales;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getAnalyticsKey() {
        return this.analyticsKey;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final ProductDiscountPrice getDiscountPrice() {
        return this.discountPrice;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Boolean getAvailableForSale() {
        return this.availableForSale;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductCode() {
        return this.productCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProductSubType() {
        return this.productSubType;
    }

    public final List<String> component6() {
        return this.productTag;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getProductNameEn() {
        return this.productNameEn;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getProductDescription() {
        return this.productDescription;
    }

    public final HKDLProductCatalog copy(String signature, String productId, String productCode, String productType, String productSubType, List<String> productTag, String productName, String productNameEn, String productDescription, ProductDetail productDetail, String imageURL, List<String> additionalImageURLs, double unitPrice, int displayOrder, int maxQtyAllowedPerOrder, List<Item> items, String tncUrl, String cancelPolicyUrl, String thumbnailURL, String unit, List<POILocationsForSales> poiLocationsForSales, String analyticsKey, ProductDiscountPrice discountPrice, Boolean availableForSale) {
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productCode, "productCode");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(productSubType, "productSubType");
        Intrinsics.checkNotNullParameter(productName, "productName");
        Intrinsics.checkNotNullParameter(productNameEn, "productNameEn");
        Intrinsics.checkNotNullParameter(productDescription, "productDescription");
        Intrinsics.checkNotNullParameter(productDetail, "productDetail");
        Intrinsics.checkNotNullParameter(imageURL, "imageURL");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(thumbnailURL, "thumbnailURL");
        return new HKDLProductCatalog(signature, productId, productCode, productType, productSubType, productTag, productName, productNameEn, productDescription, productDetail, imageURL, additionalImageURLs, unitPrice, displayOrder, maxQtyAllowedPerOrder, items, tncUrl, cancelPolicyUrl, thumbnailURL, unit, poiLocationsForSales, analyticsKey, discountPrice, availableForSale);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HKDLProductCatalog)) {
            return false;
        }
        HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) other;
        return Intrinsics.areEqual(this.signature, hKDLProductCatalog.signature) && Intrinsics.areEqual(this.productId, hKDLProductCatalog.productId) && Intrinsics.areEqual(this.productCode, hKDLProductCatalog.productCode) && Intrinsics.areEqual(this.productType, hKDLProductCatalog.productType) && Intrinsics.areEqual(this.productSubType, hKDLProductCatalog.productSubType) && Intrinsics.areEqual(this.productTag, hKDLProductCatalog.productTag) && Intrinsics.areEqual(this.productName, hKDLProductCatalog.productName) && Intrinsics.areEqual(this.productNameEn, hKDLProductCatalog.productNameEn) && Intrinsics.areEqual(this.productDescription, hKDLProductCatalog.productDescription) && Intrinsics.areEqual(this.productDetail, hKDLProductCatalog.productDetail) && Intrinsics.areEqual(this.imageURL, hKDLProductCatalog.imageURL) && Intrinsics.areEqual(this.additionalImageURLs, hKDLProductCatalog.additionalImageURLs) && Double.compare(this.unitPrice, hKDLProductCatalog.unitPrice) == 0 && this.displayOrder == hKDLProductCatalog.displayOrder && this.maxQtyAllowedPerOrder == hKDLProductCatalog.maxQtyAllowedPerOrder && Intrinsics.areEqual(this.items, hKDLProductCatalog.items) && Intrinsics.areEqual(this.tncUrl, hKDLProductCatalog.tncUrl) && Intrinsics.areEqual(this.cancelPolicyUrl, hKDLProductCatalog.cancelPolicyUrl) && Intrinsics.areEqual(this.thumbnailURL, hKDLProductCatalog.thumbnailURL) && Intrinsics.areEqual(this.unit, hKDLProductCatalog.unit) && Intrinsics.areEqual(this.poiLocationsForSales, hKDLProductCatalog.poiLocationsForSales) && Intrinsics.areEqual(this.analyticsKey, hKDLProductCatalog.analyticsKey) && Intrinsics.areEqual(this.discountPrice, hKDLProductCatalog.discountPrice) && Intrinsics.areEqual(this.availableForSale, hKDLProductCatalog.availableForSale);
    }

    public final List<String> getAdditionalImageURLs() {
        return this.additionalImageURLs;
    }

    public final String getAnalyticsKey() {
        return this.analyticsKey;
    }

    public final List<POIInfo> getAttractions() {
        ItemDetail itemDetail;
        List<POIInfo> poiList;
        Item item = getItem();
        if (item == null || (itemDetail = item.getItemDetail()) == null || (poiList = itemDetail.getPoiList()) == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : poiList) {
            if (((POIInfo) obj).getType() == POIType.ATTRACTION) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final Boolean getAvailableForSale() {
        return this.availableForSale;
    }

    public final String getCancelPolicyUrl() {
        return this.cancelPolicyUrl;
    }

    public final ProductDiscountPrice getDiscountPrice() {
        return this.discountPrice;
    }

    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    public final double getDisplayPrice() {
        ProductDiscountPrice productDiscountPrice = this.discountPrice;
        return productDiscountPrice != null ? productDiscountPrice.getOriginalPrice() : this.unitPrice;
    }

    public final String getImageURL() {
        return this.imageURL;
    }

    public final Item getItem() {
        return (Item) CollectionsKt.firstOrNull(this.items);
    }

    public final List<Item> getItems() {
        return this.items;
    }

    public final int getMaxQtyAllowedPerOrder() {
        return this.maxQtyAllowedPerOrder;
    }

    public final List<POILocationsForSales> getPoiLocationsForSales() {
        return this.poiLocationsForSales;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final String getProductDescription() {
        return this.productDescription;
    }

    public final ProductDetail getProductDetail() {
        return this.productDetail;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final String getProductNameEn() {
        return this.productNameEn;
    }

    public final String getProductSubType() {
        return this.productSubType;
    }

    public final List<String> getProductTag() {
        return this.productTag;
    }

    public final String getProductType() {
        return this.productType;
    }

    public final List<POIInfo> getShows() {
        ItemDetail itemDetail;
        List<POIInfo> poiList;
        Item item = getItem();
        if (item == null || (itemDetail = item.getItemDetail()) == null || (poiList = itemDetail.getPoiList()) == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : poiList) {
            if (((POIInfo) obj).getType() == POIType.SHOW) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final POIInfo getSinglePOIOrNull() {
        Item item;
        ItemDetail itemDetail;
        List<POIInfo> poiList;
        if (!this.isSinglePOIOrNull || (item = getItem()) == null || (itemDetail = item.getItemDetail()) == null || (poiList = itemDetail.getPoiList()) == null) {
            return null;
        }
        return (POIInfo) CollectionsKt.firstOrNull(poiList);
    }

    public final String getThumbnailURL() {
        return this.thumbnailURL;
    }

    public final String getTncUrl() {
        return this.tncUrl;
    }

    public final String getUnit() {
        return this.unit;
    }

    public final double getUnitPrice() {
        return this.unitPrice;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.signature.hashCode() * 31) + this.productId.hashCode()) * 31) + this.productCode.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.productSubType.hashCode()) * 31;
        List<String> list = this.productTag;
        int iHashCode2 = (((((((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.productName.hashCode()) * 31) + this.productNameEn.hashCode()) * 31) + this.productDescription.hashCode()) * 31) + this.productDetail.hashCode()) * 31) + this.imageURL.hashCode()) * 31;
        List<String> list2 = this.additionalImageURLs;
        int iHashCode3 = (((((((((iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31) + Double.hashCode(this.unitPrice)) * 31) + Integer.hashCode(this.displayOrder)) * 31) + Integer.hashCode(this.maxQtyAllowedPerOrder)) * 31) + this.items.hashCode()) * 31;
        String str = this.tncUrl;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cancelPolicyUrl;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.thumbnailURL.hashCode()) * 31;
        String str3 = this.unit;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<POILocationsForSales> list3 = this.poiLocationsForSales;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str4 = this.analyticsKey;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ProductDiscountPrice productDiscountPrice = this.discountPrice;
        int iHashCode9 = (iHashCode8 + (productDiscountPrice == null ? 0 : productDiscountPrice.hashCode())) * 31;
        Boolean bool = this.availableForSale;
        return iHashCode9 + (bool != null ? bool.hashCode() : 0);
    }

    public final boolean isItemOptionGroupNotEmpty() {
        List<Item> list = this.items;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<ItemOptionGroup> itemOptionGroups = ((Item) it.next()).getItemOptionGroups();
            if (itemOptionGroups != null) {
                arrayList.add(itemOptionGroups);
            }
        }
        Iterator it2 = arrayList.iterator();
        int size = 0;
        while (it2.hasNext()) {
            size += ((List) it2.next()).size();
        }
        return size > 0;
    }

    public final boolean isProductTypeFood() {
        return Intrinsics.areEqual(this.productType, "FOOD_AND_BEVERAGE");
    }

    /* JADX INFO: renamed from: isSinglePOIOrNull, reason: from getter */
    public final boolean getIsSinglePOIOrNull() {
        return this.isSinglePOIOrNull;
    }

    public final SpannedString priceSpan(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(androidx.core.content.a.getColor(context, R.color.hyperion_slate_900));
        int length = spannableStringBuilder.length();
        StyleSpan styleSpan = new StyleSpan(1);
        int length2 = spannableStringBuilder.length();
        DisneyFont disneyFont = DisneyFont.Heavy;
        g80.b bVar = new g80.b(disneyFont != null ? ViewXKt.getFont(disneyFont, context) : null);
        int length3 = spannableStringBuilder.length();
        AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(context.getResources().getDimensionPixelSize(R.dimen.font_size_16));
        int length4 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) StringsKt.replace$default(ViewKt.localize(context, "price_hkd"), "{{price}}", CoreXKt.toHKD(this.unitPrice, CommerceXKt.asCommerceComponent(context).getCommonResourceManager().getFeatureConfig().getDecimalPlace()), false, 4, (Object) null));
        spannableStringBuilder.setSpan(absoluteSizeSpan, length4, spannableStringBuilder.length(), 17);
        spannableStringBuilder.setSpan(bVar, length3, spannableStringBuilder.length(), 17);
        spannableStringBuilder.setSpan(styleSpan, length2, spannableStringBuilder.length(), 17);
        DisneyFont disneyFont2 = DisneyFont.Roman;
        g80.b bVar2 = new g80.b(disneyFont2 != null ? ViewXKt.getFont(disneyFont2, context) : null);
        int length5 = spannableStringBuilder.length();
        AbsoluteSizeSpan absoluteSizeSpan2 = new AbsoluteSizeSpan(context.getResources().getDimensionPixelSize(R.dimen.font_size_14));
        int length6 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ViewKt.localize(context, "dpa_listing_page_price"));
        spannableStringBuilder.setSpan(absoluteSizeSpan2, length6, spannableStringBuilder.length(), 17);
        spannableStringBuilder.setSpan(bVar2, length5, spannableStringBuilder.length(), 17);
        spannableStringBuilder.setSpan(foregroundColorSpan, length, spannableStringBuilder.length(), 17);
        return new SpannedString(spannableStringBuilder);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final List<DPADetailSection> productDetailSection(Context context, boolean isPurchase, Map<String, OnePlatformImportantDetail> importantDetails, Integer poiListCount, String howToUseDeeplink, String cancelPolicy, String tnc) throws NoWhenBranchMatchedException {
        String productInclude;
        ItemDetail itemDetail;
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        if (!isPurchase) {
            List<DPADetailSectionItem> sectionPackages = toSectionPackages();
            if (!sectionPackages.isEmpty() && poiListCount != null && poiListCount.intValue() > 1) {
                String strLocalize = ViewKt.localize(context, "dpa_detail_page_package_include");
                Item item = getItem();
                if (item == null || (itemDetail = item.getItemDetail()) == null || (productInclude = itemDetail.getProductInclude()) == null) {
                    productInclude = C4Constants.LogDomain.DEFAULT;
                }
                arrayList.add(0, new DPADetailSection(strLocalize, productInclude, ViewKt.localize(context, "dpa_detail_page_required_book"), false, true, false, sectionPackages, DPADetailSectionType.PACKAGE_INCLUDE, 32, null));
            }
            List<POIInfo> shows = getShows();
            if (!shows.isEmpty()) {
                String strLocalize2 = ViewKt.localize(context, "attraction_description_showtime");
                String strLocalize3 = ViewKt.localize(context, "attraction_description_showtime_content");
                String strLocalize4 = ViewKt.localize(context, "attraction_description_showtime_remark");
                List<POIInfo> list = shows;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new DPADetailSectionItem.Showtime((POIInfo) it.next()));
                }
                arrayList.add(new DPADetailSection(strLocalize2, strLocalize3, strLocalize4, false, false, false, arrayList2, DPADetailSectionType.SHOWTIME, 56, null));
            }
        }
        List<String> importantDetails2 = this.productDetail.getImportantDetails();
        if (importantDetails2 != null && !importantDetails2.isEmpty()) {
            List<String> list2 = importantDetails2;
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                DPADetailSectionItem dPADetailSectionItemConvertToSectionItem = HKDLProductCatalogKt.convertToSectionItem((String) it2.next(), context, importantDetails);
                if (dPADetailSectionItemConvertToSectionItem != null) {
                    arrayList3.add(dPADetailSectionItemConvertToSectionItem);
                }
            }
            if (!arrayList3.isEmpty()) {
                String strLocalize5 = ViewKt.localize(context, "dpa_important_details_title");
                String strLocalize6 = ViewKt.localize(context, "dpa_important_details_description");
                ArrayList arrayList4 = new ArrayList();
                Iterator<T> it3 = list2.iterator();
                while (it3.hasNext()) {
                    DPADetailSectionItem dPADetailSectionItemConvertToSectionItem2 = HKDLProductCatalogKt.convertToSectionItem((String) it3.next(), context, importantDetails);
                    if (dPADetailSectionItemConvertToSectionItem2 != null) {
                        arrayList4.add(dPADetailSectionItemConvertToSectionItem2);
                    }
                }
                arrayList.add(new DPADetailSection(strLocalize5, strLocalize6, null, false, false, false, arrayList4, DPADetailSectionType.IMPORTANT_DETAIL, 60, null));
            }
        }
        if (howToUseDeeplink != null && !StringsKt.isBlank(howToUseDeeplink)) {
            arrayList.add(new DPADetailSection(ViewKt.localize(context, "dpa_how_to_use_title"), C4Constants.LogDomain.DEFAULT, null, false, false, false, CollectionsKt.emptyList(), DPADetailSectionType.HOW_TO_USE, 52, null));
        }
        if (cancelPolicy != null) {
            arrayList.add(new DPADetailSection(ViewKt.localize(context, "dpa_detail_page_cancellation"), cancelPolicy, null, true, false, false, null, DPADetailSectionType.ADDITIONAL, 84, null));
        }
        if (tnc != null) {
            arrayList.add(new DPADetailSection(ViewKt.localize(context, "dpa_detail_page_tnc"), tnc, null, false, false, true, null, DPADetailSectionType.ADDITIONAL, 84, null));
        }
        return arrayList;
    }

    public final void setDiscountPrice(ProductDiscountPrice productDiscountPrice) {
        this.discountPrice = productDiscountPrice;
    }

    public final void setSignature(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.signature = str;
    }

    public final void setThumbnailURL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.thumbnailURL = str;
    }

    public String toString() {
        return "HKDLProductCatalog(signature=" + this.signature + ", productId=" + this.productId + ", productCode=" + this.productCode + ", productType=" + this.productType + ", productSubType=" + this.productSubType + ", productTag=" + this.productTag + ", productName=" + this.productName + ", productNameEn=" + this.productNameEn + ", productDescription=" + this.productDescription + ", productDetail=" + this.productDetail + ", imageURL=" + this.imageURL + ", additionalImageURLs=" + this.additionalImageURLs + ", unitPrice=" + this.unitPrice + ", displayOrder=" + this.displayOrder + ", maxQtyAllowedPerOrder=" + this.maxQtyAllowedPerOrder + ", items=" + this.items + ", tncUrl=" + this.tncUrl + ", cancelPolicyUrl=" + this.cancelPolicyUrl + ", thumbnailURL=" + this.thumbnailURL + ", unit=" + this.unit + ", poiLocationsForSales=" + this.poiLocationsForSales + ", analyticsKey=" + this.analyticsKey + ", discountPrice=" + this.discountPrice + ", availableForSale=" + this.availableForSale + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.signature);
        dest.writeString(this.productId);
        dest.writeString(this.productCode);
        dest.writeString(this.productType);
        dest.writeString(this.productSubType);
        dest.writeStringList(this.productTag);
        dest.writeString(this.productName);
        dest.writeString(this.productNameEn);
        dest.writeString(this.productDescription);
        this.productDetail.writeToParcel(dest, flags);
        dest.writeString(this.imageURL);
        dest.writeStringList(this.additionalImageURLs);
        dest.writeDouble(this.unitPrice);
        dest.writeInt(this.displayOrder);
        dest.writeInt(this.maxQtyAllowedPerOrder);
        List<Item> list = this.items;
        dest.writeInt(list.size());
        Iterator<Item> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeString(this.tncUrl);
        dest.writeString(this.cancelPolicyUrl);
        dest.writeString(this.thumbnailURL);
        dest.writeString(this.unit);
        List<POILocationsForSales> list2 = this.poiLocationsForSales;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<POILocationsForSales> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.analyticsKey);
        ProductDiscountPrice productDiscountPrice = this.discountPrice;
        if (productDiscountPrice == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            productDiscountPrice.writeToParcel(dest, flags);
        }
        Boolean bool = this.availableForSale;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public /* synthetic */ HKDLProductCatalog(String str, String str2, String str3, String str4, String str5, List list, String str6, String str7, String str8, ProductDetail productDetail, String str9, List list2, double d, int i, int i2, List list3, String str10, String str11, String str12, String str13, List list4, String str14, ProductDiscountPrice productDiscountPrice, Boolean bool, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, list, str6, str7, str8, productDetail, str9, list2, d, i, i2, list3, (i3 & 65536) != 0 ? null : str10, (i3 & 131072) != 0 ? null : str11, str12, str13, list4, str14, (i3 & 4194304) != 0 ? null : productDiscountPrice, (i3 & 8388608) != 0 ? Boolean.TRUE : bool);
    }
}
