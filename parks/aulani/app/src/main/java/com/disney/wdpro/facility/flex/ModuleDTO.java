package com.disney.wdpro.facility.flex;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.disney.wdpro.commons.deeplink.DeepLinkPhotoPass;
import com.disney.wdpro.facility.flex.deserializer.ColorDeserialize;
import com.disney.wdpro.facility.model.SingleVideoItem;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModuleDTO.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b^\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bë\u0003\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0001\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019\u0012\u0010\b\u0001\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019\u0012\n\b\u0001\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010 \u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010!\u001a\u0004\u0018\u00010\r\u0012\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0001\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010'\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010(\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010)\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010*\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0001\u0010+\u001a\u0004\u0018\u00010\r\u0012\n\b\u0001\u0010,\u001a\u0004\u0018\u00010\r\u0012\n\b\u0001\u0010-\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010.\u001a\u0004\u0018\u00010\r\u0012\n\b\u0001\u0010/\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0001\u00100\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019\u0012\n\b\u0001\u00101\u001a\u0004\u0018\u000102¢\u0006\u0002\u00103J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010m\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019HÆ\u0003J\u0011\u0010n\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019HÆ\u0003J\u0010\u0010o\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0002\u0010JJ\u000b\u0010p\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010~\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0002\u0010JJ\u000b\u0010\u007f\u001a\u0004\u0018\u00010\rHÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0012\u0010\u0084\u0001\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u000102HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jö\u0003\u0010\u008c\u0001\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00072\u0010\b\u0003\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\u0010\b\u0003\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u001a2\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u001a2\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010(\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010*\u001a\u0004\u0018\u00010\u001d2\n\b\u0003\u0010+\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010,\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010-\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010.\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010/\u001a\u0004\u0018\u00010\u00072\u0010\b\u0003\u00100\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\n\b\u0003\u00101\u001a\u0004\u0018\u000102HÆ\u0001¢\u0006\u0003\u0010\u008d\u0001J\u0015\u0010\u008e\u0001\u001a\u00020\u001d2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000b\u0010\u0090\u0001\u001a\u00030\u0091\u0001HÖ\u0001J\n\u0010\u0092\u0001\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u00105R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u00105R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u00105R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u00105R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u00105R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bC\u0010BR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u00105R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\bE\u00109R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u00105R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\bI\u00109R\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\n\n\u0002\u0010K\u001a\u0004\b\u001c\u0010JR\u0019\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0019\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bN\u0010MR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u00105R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bP\u00105R\u0013\u0010 \u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010=R\u0013\u0010!\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bR\u0010?R\u0013\u0010\"\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u0013\u0010#\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\bU\u0010TR\u0013\u0010$\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bV\u00105R\u0013\u0010%\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bW\u00105R\u0013\u0010&\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bX\u00105R\u0013\u0010'\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\bY\u0010=R\u0013\u0010(\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010=R\u0013\u0010)\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b[\u00105R\u0015\u0010*\u001a\u0004\u0018\u00010\u001d¢\u0006\n\n\u0002\u0010K\u001a\u0004\b\\\u0010JR\u0013\u0010+\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b]\u0010?R\u0013\u0010,\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b^\u0010?R\u0013\u0010-\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b_\u00105R\u0013\u0010.\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b`\u0010?R\u0013\u0010/\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\ba\u00109R\u0019\u00100\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bb\u0010MR\u0013\u00101\u001a\u0004\u0018\u000102¢\u0006\b\n\u0000\u001a\u0004\bc\u0010d¨\u0006\u0093\u0001"}, d2 = {"Lcom/disney/wdpro/facility/flex/ModuleDTO;", "", "accessibility", "", "analyticsListValue", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "bottom", "Lcom/disney/wdpro/facility/flex/ImageDTO;", "componentName", "contentType", "cta", "Lcom/disney/wdpro/facility/flex/CtaDTO;", "description", "Lcom/disney/wdpro/facility/flex/TextDTO;", "dividerColor", "entityType", "Lcom/disney/wdpro/facility/flex/TypeDTO;", "entityTypeIcon", "facilityId", "full", "icon", "Lcom/disney/wdpro/facility/flex/IconDTO;", OTUXParamsKeys.OT_UX_ICON_COLOR, "image", "items", "", "Lcom/disney/wdpro/facility/flex/ItemDTO;", OTUXParamsKeys.OT_UX_LINKS, "isLoggedIn", "", "maxAppVersion", "minAppVersion", SingleVideoItem.MODULE_CTA, "note", "optIn", "optOut", "preferenceIdLatest", "preferenceIdProduction", "preferenceIdStage", SingleVideoItem.PRIMARY_CTA, SingleVideoItem.SECONDARY_CTA, "segmentationId", "showPlay", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "subtitle", DeepLinkPhotoPass.PARAM_TEMPLATE_ID, "title", "top", "videos", "waitTime", "Lcom/disney/wdpro/facility/flex/WaitTimeDTO;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/ImageDTO;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/CtaDTO;Lcom/disney/wdpro/facility/flex/TextDTO;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/TypeDTO;Lcom/disney/wdpro/facility/flex/TypeDTO;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/ImageDTO;Lcom/disney/wdpro/facility/flex/IconDTO;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/ImageDTO;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/CtaDTO;Lcom/disney/wdpro/facility/flex/TextDTO;Lcom/disney/wdpro/facility/flex/ItemDTO;Lcom/disney/wdpro/facility/flex/ItemDTO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/CtaDTO;Lcom/disney/wdpro/facility/flex/CtaDTO;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/facility/flex/TextDTO;Lcom/disney/wdpro/facility/flex/TextDTO;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/TextDTO;Lcom/disney/wdpro/facility/flex/ImageDTO;Ljava/util/List;Lcom/disney/wdpro/facility/flex/WaitTimeDTO;)V", "getAccessibility", "()Ljava/lang/String;", "getAnalyticsListValue", "getBackgroundColor", "getBottom", "()Lcom/disney/wdpro/facility/flex/ImageDTO;", "getComponentName", "getContentType", "getCta", "()Lcom/disney/wdpro/facility/flex/CtaDTO;", "getDescription", "()Lcom/disney/wdpro/facility/flex/TextDTO;", "getDividerColor", "getEntityType", "()Lcom/disney/wdpro/facility/flex/TypeDTO;", "getEntityTypeIcon", "getFacilityId", "getFull", "getIcon", "()Lcom/disney/wdpro/facility/flex/IconDTO;", "getIconColor", "getImage", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getItems", "()Ljava/util/List;", "getLinks", "getMaxAppVersion", "getMinAppVersion", "getModuleCta", "getNote", "getOptIn", "()Lcom/disney/wdpro/facility/flex/ItemDTO;", "getOptOut", "getPreferenceIdLatest", "getPreferenceIdProduction", "getPreferenceIdStage", "getPrimaryCta", "getSecondaryCta", "getSegmentationId", "getShowPlay", "getStatus", "getSubtitle", "getTemplateId", "getTitle", "getTop", "getVideos", "getWaitTime", "()Lcom/disney/wdpro/facility/flex/WaitTimeDTO;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/ImageDTO;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/CtaDTO;Lcom/disney/wdpro/facility/flex/TextDTO;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/TypeDTO;Lcom/disney/wdpro/facility/flex/TypeDTO;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/ImageDTO;Lcom/disney/wdpro/facility/flex/IconDTO;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/ImageDTO;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/CtaDTO;Lcom/disney/wdpro/facility/flex/TextDTO;Lcom/disney/wdpro/facility/flex/ItemDTO;Lcom/disney/wdpro/facility/flex/ItemDTO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/CtaDTO;Lcom/disney/wdpro/facility/flex/CtaDTO;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/facility/flex/TextDTO;Lcom/disney/wdpro/facility/flex/TextDTO;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/TextDTO;Lcom/disney/wdpro/facility/flex/ImageDTO;Ljava/util/List;Lcom/disney/wdpro/facility/flex/WaitTimeDTO;)Lcom/disney/wdpro/facility/flex/ModuleDTO;", "equals", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class ModuleDTO {
    private final String accessibility;
    private final String analyticsListValue;
    private final String backgroundColor;
    private final ImageDTO bottom;
    private final String componentName;
    private final String contentType;
    private final CtaDTO cta;
    private final TextDTO description;
    private final String dividerColor;
    private final TypeDTO entityType;
    private final TypeDTO entityTypeIcon;
    private final String facilityId;
    private final ImageDTO full;
    private final IconDTO icon;
    private final String iconColor;
    private final ImageDTO image;
    private final Boolean isLoggedIn;
    private final List<ItemDTO> items;
    private final List<ItemDTO> links;
    private final String maxAppVersion;
    private final String minAppVersion;
    private final CtaDTO moduleCta;
    private final TextDTO note;
    private final ItemDTO optIn;
    private final ItemDTO optOut;
    private final String preferenceIdLatest;
    private final String preferenceIdProduction;
    private final String preferenceIdStage;
    private final CtaDTO primaryCta;
    private final CtaDTO secondaryCta;
    private final String segmentationId;
    private final Boolean showPlay;
    private final TextDTO status;
    private final TextDTO subtitle;
    private final String templateId;
    private final TextDTO title;
    private final ImageDTO top;
    private final List<ItemDTO> videos;
    private final WaitTimeDTO waitTime;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModuleDTO copy$default(ModuleDTO moduleDTO, String str, String str2, String str3, ImageDTO imageDTO, String str4, String str5, CtaDTO ctaDTO, TextDTO textDTO, String str6, TypeDTO typeDTO, TypeDTO typeDTO2, String str7, ImageDTO imageDTO2, IconDTO iconDTO, String str8, ImageDTO imageDTO3, List list, List list2, Boolean bool, String str9, String str10, CtaDTO ctaDTO2, TextDTO textDTO2, ItemDTO itemDTO, ItemDTO itemDTO2, String str11, String str12, String str13, CtaDTO ctaDTO3, CtaDTO ctaDTO4, String str14, Boolean bool2, TextDTO textDTO3, TextDTO textDTO4, String str15, TextDTO textDTO5, ImageDTO imageDTO4, List list3, WaitTimeDTO waitTimeDTO, int i, int i2, Object obj) {
        WaitTimeDTO waitTimeDTO2;
        List list4;
        String str16 = (i & 1) != 0 ? moduleDTO.accessibility : str;
        String str17 = (i & 2) != 0 ? moduleDTO.analyticsListValue : str2;
        String str18 = (i & 4) != 0 ? moduleDTO.backgroundColor : str3;
        ImageDTO imageDTO5 = (i & 8) != 0 ? moduleDTO.bottom : imageDTO;
        String str19 = (i & 16) != 0 ? moduleDTO.componentName : str4;
        String str20 = (i & 32) != 0 ? moduleDTO.contentType : str5;
        CtaDTO ctaDTO5 = (i & 64) != 0 ? moduleDTO.cta : ctaDTO;
        TextDTO textDTO6 = (i & 128) != 0 ? moduleDTO.description : textDTO;
        String str21 = (i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? moduleDTO.dividerColor : str6;
        TypeDTO typeDTO3 = (i & 512) != 0 ? moduleDTO.entityType : typeDTO;
        TypeDTO typeDTO4 = (i & 1024) != 0 ? moduleDTO.entityTypeIcon : typeDTO2;
        String str22 = (i & 2048) != 0 ? moduleDTO.facilityId : str7;
        ImageDTO imageDTO6 = (i & 4096) != 0 ? moduleDTO.full : imageDTO2;
        IconDTO iconDTO2 = (i & 8192) != 0 ? moduleDTO.icon : iconDTO;
        String str23 = str16;
        String str24 = (i & 16384) != 0 ? moduleDTO.iconColor : str8;
        ImageDTO imageDTO7 = (i & 32768) != 0 ? moduleDTO.image : imageDTO3;
        List list5 = (i & ArrayPool.STANDARD_BUFFER_SIZE_BYTES) != 0 ? moduleDTO.items : list;
        List list6 = (i & 131072) != 0 ? moduleDTO.links : list2;
        Boolean bool3 = (i & 262144) != 0 ? moduleDTO.isLoggedIn : bool;
        String str25 = (i & 524288) != 0 ? moduleDTO.maxAppVersion : str9;
        String str26 = (i & 1048576) != 0 ? moduleDTO.minAppVersion : str10;
        CtaDTO ctaDTO6 = (i & 2097152) != 0 ? moduleDTO.moduleCta : ctaDTO2;
        TextDTO textDTO7 = (i & 4194304) != 0 ? moduleDTO.note : textDTO2;
        ItemDTO itemDTO3 = (i & 8388608) != 0 ? moduleDTO.optIn : itemDTO;
        ItemDTO itemDTO4 = (i & 16777216) != 0 ? moduleDTO.optOut : itemDTO2;
        String str27 = (i & 33554432) != 0 ? moduleDTO.preferenceIdLatest : str11;
        String str28 = (i & 67108864) != 0 ? moduleDTO.preferenceIdProduction : str12;
        String str29 = (i & 134217728) != 0 ? moduleDTO.preferenceIdStage : str13;
        CtaDTO ctaDTO7 = (i & 268435456) != 0 ? moduleDTO.primaryCta : ctaDTO3;
        CtaDTO ctaDTO8 = (i & 536870912) != 0 ? moduleDTO.secondaryCta : ctaDTO4;
        String str30 = (i & 1073741824) != 0 ? moduleDTO.segmentationId : str14;
        Boolean bool4 = (i & Integer.MIN_VALUE) != 0 ? moduleDTO.showPlay : bool2;
        TextDTO textDTO8 = (i2 & 1) != 0 ? moduleDTO.status : textDTO3;
        TextDTO textDTO9 = (i2 & 2) != 0 ? moduleDTO.subtitle : textDTO4;
        String str31 = (i2 & 4) != 0 ? moduleDTO.templateId : str15;
        TextDTO textDTO10 = (i2 & 8) != 0 ? moduleDTO.title : textDTO5;
        ImageDTO imageDTO8 = (i2 & 16) != 0 ? moduleDTO.top : imageDTO4;
        List list7 = (i2 & 32) != 0 ? moduleDTO.videos : list3;
        if ((i2 & 64) != 0) {
            list4 = list7;
            waitTimeDTO2 = moduleDTO.waitTime;
        } else {
            waitTimeDTO2 = waitTimeDTO;
            list4 = list7;
        }
        return moduleDTO.copy(str23, str17, str18, imageDTO5, str19, str20, ctaDTO5, textDTO6, str21, typeDTO3, typeDTO4, str22, imageDTO6, iconDTO2, str24, imageDTO7, list5, list6, bool3, str25, str26, ctaDTO6, textDTO7, itemDTO3, itemDTO4, str27, str28, str29, ctaDTO7, ctaDTO8, str30, bool4, textDTO8, textDTO9, str31, textDTO10, imageDTO8, list4, waitTimeDTO2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TypeDTO getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final TypeDTO getEntityTypeIcon() {
        return this.entityTypeIcon;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final ImageDTO getFull() {
        return this.full;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final IconDTO getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getIconColor() {
        return this.iconColor;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final ImageDTO getImage() {
        return this.image;
    }

    public final List<ItemDTO> component17() {
        return this.items;
    }

    public final List<ItemDTO> component18() {
        return this.links;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Boolean getIsLoggedIn() {
        return this.isLoggedIn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getMaxAppVersion() {
        return this.maxAppVersion;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final CtaDTO getModuleCta() {
        return this.moduleCta;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final TextDTO getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final ItemDTO getOptIn() {
        return this.optIn;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final ItemDTO getOptOut() {
        return this.optOut;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getPreferenceIdLatest() {
        return this.preferenceIdLatest;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getPreferenceIdProduction() {
        return this.preferenceIdProduction;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getPreferenceIdStage() {
        return this.preferenceIdStage;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final CtaDTO getPrimaryCta() {
        return this.primaryCta;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final CtaDTO getSecondaryCta() {
        return this.secondaryCta;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getSegmentationId() {
        return this.segmentationId;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final Boolean getShowPlay() {
        return this.showPlay;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final TextDTO getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final TextDTO getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final TextDTO getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final ImageDTO getTop() {
        return this.top;
    }

    public final List<ItemDTO> component38() {
        return this.videos;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final WaitTimeDTO getWaitTime() {
        return this.waitTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ImageDTO getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getComponentName() {
        return this.componentName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CtaDTO getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TextDTO getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDividerColor() {
        return this.dividerColor;
    }

    public final ModuleDTO copy(@JsonProperty("accessibility") String accessibility, @JsonProperty("analyticsListValue") String analyticsListValue, @JsonProperty(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR) @ColorDeserialize String backgroundColor, @JsonProperty("bottom") ImageDTO bottom, @JsonProperty("componentName") String componentName, @JsonProperty("contentType") String contentType, @JsonProperty("cta") CtaDTO cta, @JsonProperty("description") TextDTO description, @JsonProperty("dividerColor") @ColorDeserialize String dividerColor, @JsonProperty("entityType") TypeDTO entityType, @JsonProperty("entityTypeIcon") TypeDTO entityTypeIcon, @JsonProperty("facilityId") String facilityId, @JsonProperty("full") ImageDTO full, @JsonProperty("icon") IconDTO icon, @JsonProperty(OTUXParamsKeys.OT_UX_ICON_COLOR) @ColorDeserialize String iconColor, @JsonProperty("image") ImageDTO image, @JsonProperty("items") List<ItemDTO> items, @JsonProperty(OTUXParamsKeys.OT_UX_LINKS) List<ItemDTO> links, @JsonProperty("loggedIn") Boolean isLoggedIn, @JsonProperty("maxAppVersion") String maxAppVersion, @JsonProperty("minAppVersion") String minAppVersion, @JsonProperty(SingleVideoItem.MODULE_CTA) CtaDTO moduleCta, @JsonProperty("note") TextDTO note, @JsonProperty("optIn") ItemDTO optIn, @JsonProperty("optOut") ItemDTO optOut, @JsonProperty("preferenceIdLatest") String preferenceIdLatest, @JsonProperty("preferenceIdProduction") String preferenceIdProduction, @JsonProperty("preferenceIdStage") String preferenceIdStage, @JsonProperty(SingleVideoItem.PRIMARY_CTA) CtaDTO primaryCta, @JsonProperty(SingleVideoItem.SECONDARY_CTA) CtaDTO secondaryCta, @JsonProperty("segmentationId") String segmentationId, @JsonProperty("showPlay") Boolean showPlay, @JsonProperty(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS) TextDTO status, @JsonProperty("subtitle") TextDTO subtitle, @JsonProperty(DeepLinkPhotoPass.PARAM_TEMPLATE_ID) String templateId, @JsonProperty("title") TextDTO title, @JsonProperty("top") ImageDTO top, @JsonProperty("videos") List<ItemDTO> videos, @JsonProperty("waitTime") WaitTimeDTO waitTime) {
        return new ModuleDTO(accessibility, analyticsListValue, backgroundColor, bottom, componentName, contentType, cta, description, dividerColor, entityType, entityTypeIcon, facilityId, full, icon, iconColor, image, items, links, isLoggedIn, maxAppVersion, minAppVersion, moduleCta, note, optIn, optOut, preferenceIdLatest, preferenceIdProduction, preferenceIdStage, primaryCta, secondaryCta, segmentationId, showPlay, status, subtitle, templateId, title, top, videos, waitTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModuleDTO)) {
            return false;
        }
        ModuleDTO moduleDTO = (ModuleDTO) other;
        return Intrinsics.areEqual(this.accessibility, moduleDTO.accessibility) && Intrinsics.areEqual(this.analyticsListValue, moduleDTO.analyticsListValue) && Intrinsics.areEqual(this.backgroundColor, moduleDTO.backgroundColor) && Intrinsics.areEqual(this.bottom, moduleDTO.bottom) && Intrinsics.areEqual(this.componentName, moduleDTO.componentName) && Intrinsics.areEqual(this.contentType, moduleDTO.contentType) && Intrinsics.areEqual(this.cta, moduleDTO.cta) && Intrinsics.areEqual(this.description, moduleDTO.description) && Intrinsics.areEqual(this.dividerColor, moduleDTO.dividerColor) && Intrinsics.areEqual(this.entityType, moduleDTO.entityType) && Intrinsics.areEqual(this.entityTypeIcon, moduleDTO.entityTypeIcon) && Intrinsics.areEqual(this.facilityId, moduleDTO.facilityId) && Intrinsics.areEqual(this.full, moduleDTO.full) && Intrinsics.areEqual(this.icon, moduleDTO.icon) && Intrinsics.areEqual(this.iconColor, moduleDTO.iconColor) && Intrinsics.areEqual(this.image, moduleDTO.image) && Intrinsics.areEqual(this.items, moduleDTO.items) && Intrinsics.areEqual(this.links, moduleDTO.links) && Intrinsics.areEqual(this.isLoggedIn, moduleDTO.isLoggedIn) && Intrinsics.areEqual(this.maxAppVersion, moduleDTO.maxAppVersion) && Intrinsics.areEqual(this.minAppVersion, moduleDTO.minAppVersion) && Intrinsics.areEqual(this.moduleCta, moduleDTO.moduleCta) && Intrinsics.areEqual(this.note, moduleDTO.note) && Intrinsics.areEqual(this.optIn, moduleDTO.optIn) && Intrinsics.areEqual(this.optOut, moduleDTO.optOut) && Intrinsics.areEqual(this.preferenceIdLatest, moduleDTO.preferenceIdLatest) && Intrinsics.areEqual(this.preferenceIdProduction, moduleDTO.preferenceIdProduction) && Intrinsics.areEqual(this.preferenceIdStage, moduleDTO.preferenceIdStage) && Intrinsics.areEqual(this.primaryCta, moduleDTO.primaryCta) && Intrinsics.areEqual(this.secondaryCta, moduleDTO.secondaryCta) && Intrinsics.areEqual(this.segmentationId, moduleDTO.segmentationId) && Intrinsics.areEqual(this.showPlay, moduleDTO.showPlay) && Intrinsics.areEqual(this.status, moduleDTO.status) && Intrinsics.areEqual(this.subtitle, moduleDTO.subtitle) && Intrinsics.areEqual(this.templateId, moduleDTO.templateId) && Intrinsics.areEqual(this.title, moduleDTO.title) && Intrinsics.areEqual(this.top, moduleDTO.top) && Intrinsics.areEqual(this.videos, moduleDTO.videos) && Intrinsics.areEqual(this.waitTime, moduleDTO.waitTime);
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.analyticsListValue;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ImageDTO imageDTO = this.bottom;
        int iHashCode4 = (iHashCode3 + (imageDTO == null ? 0 : imageDTO.hashCode())) * 31;
        String str4 = this.componentName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.contentType;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        CtaDTO ctaDTO = this.cta;
        int iHashCode7 = (iHashCode6 + (ctaDTO == null ? 0 : ctaDTO.hashCode())) * 31;
        TextDTO textDTO = this.description;
        int iHashCode8 = (iHashCode7 + (textDTO == null ? 0 : textDTO.hashCode())) * 31;
        String str6 = this.dividerColor;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        TypeDTO typeDTO = this.entityType;
        int iHashCode10 = (iHashCode9 + (typeDTO == null ? 0 : typeDTO.hashCode())) * 31;
        TypeDTO typeDTO2 = this.entityTypeIcon;
        int iHashCode11 = (iHashCode10 + (typeDTO2 == null ? 0 : typeDTO2.hashCode())) * 31;
        String str7 = this.facilityId;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        ImageDTO imageDTO2 = this.full;
        int iHashCode13 = (iHashCode12 + (imageDTO2 == null ? 0 : imageDTO2.hashCode())) * 31;
        IconDTO iconDTO = this.icon;
        int iHashCode14 = (iHashCode13 + (iconDTO == null ? 0 : iconDTO.hashCode())) * 31;
        String str8 = this.iconColor;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        ImageDTO imageDTO3 = this.image;
        int iHashCode16 = (iHashCode15 + (imageDTO3 == null ? 0 : imageDTO3.hashCode())) * 31;
        List<ItemDTO> list = this.items;
        int iHashCode17 = (iHashCode16 + (list == null ? 0 : list.hashCode())) * 31;
        List<ItemDTO> list2 = this.links;
        int iHashCode18 = (iHashCode17 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.isLoggedIn;
        int iHashCode19 = (iHashCode18 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str9 = this.maxAppVersion;
        int iHashCode20 = (iHashCode19 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.minAppVersion;
        int iHashCode21 = (iHashCode20 + (str10 == null ? 0 : str10.hashCode())) * 31;
        CtaDTO ctaDTO2 = this.moduleCta;
        int iHashCode22 = (iHashCode21 + (ctaDTO2 == null ? 0 : ctaDTO2.hashCode())) * 31;
        TextDTO textDTO2 = this.note;
        int iHashCode23 = (iHashCode22 + (textDTO2 == null ? 0 : textDTO2.hashCode())) * 31;
        ItemDTO itemDTO = this.optIn;
        int iHashCode24 = (iHashCode23 + (itemDTO == null ? 0 : itemDTO.hashCode())) * 31;
        ItemDTO itemDTO2 = this.optOut;
        int iHashCode25 = (iHashCode24 + (itemDTO2 == null ? 0 : itemDTO2.hashCode())) * 31;
        String str11 = this.preferenceIdLatest;
        int iHashCode26 = (iHashCode25 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.preferenceIdProduction;
        int iHashCode27 = (iHashCode26 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.preferenceIdStage;
        int iHashCode28 = (iHashCode27 + (str13 == null ? 0 : str13.hashCode())) * 31;
        CtaDTO ctaDTO3 = this.primaryCta;
        int iHashCode29 = (iHashCode28 + (ctaDTO3 == null ? 0 : ctaDTO3.hashCode())) * 31;
        CtaDTO ctaDTO4 = this.secondaryCta;
        int iHashCode30 = (iHashCode29 + (ctaDTO4 == null ? 0 : ctaDTO4.hashCode())) * 31;
        String str14 = this.segmentationId;
        int iHashCode31 = (iHashCode30 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Boolean bool2 = this.showPlay;
        int iHashCode32 = (iHashCode31 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        TextDTO textDTO3 = this.status;
        int iHashCode33 = (iHashCode32 + (textDTO3 == null ? 0 : textDTO3.hashCode())) * 31;
        TextDTO textDTO4 = this.subtitle;
        int iHashCode34 = (iHashCode33 + (textDTO4 == null ? 0 : textDTO4.hashCode())) * 31;
        String str15 = this.templateId;
        int iHashCode35 = (iHashCode34 + (str15 == null ? 0 : str15.hashCode())) * 31;
        TextDTO textDTO5 = this.title;
        int iHashCode36 = (iHashCode35 + (textDTO5 == null ? 0 : textDTO5.hashCode())) * 31;
        ImageDTO imageDTO4 = this.top;
        int iHashCode37 = (iHashCode36 + (imageDTO4 == null ? 0 : imageDTO4.hashCode())) * 31;
        List<ItemDTO> list3 = this.videos;
        int iHashCode38 = (iHashCode37 + (list3 == null ? 0 : list3.hashCode())) * 31;
        WaitTimeDTO waitTimeDTO = this.waitTime;
        return iHashCode38 + (waitTimeDTO != null ? waitTimeDTO.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ModuleDTO(accessibility=");
        sb.append(this.accessibility).append(", analyticsListValue=").append(this.analyticsListValue).append(", backgroundColor=").append(this.backgroundColor).append(", bottom=").append(this.bottom).append(", componentName=").append(this.componentName).append(", contentType=").append(this.contentType).append(", cta=").append(this.cta).append(", description=").append(this.description).append(", dividerColor=").append(this.dividerColor).append(", entityType=").append(this.entityType).append(", entityTypeIcon=").append(this.entityTypeIcon).append(", facilityId=");
        sb.append(this.facilityId).append(", full=").append(this.full).append(", icon=").append(this.icon).append(", iconColor=").append(this.iconColor).append(", image=").append(this.image).append(", items=").append(this.items).append(", links=").append(this.links).append(", isLoggedIn=").append(this.isLoggedIn).append(", maxAppVersion=").append(this.maxAppVersion).append(", minAppVersion=").append(this.minAppVersion).append(", moduleCta=").append(this.moduleCta).append(", note=").append(this.note);
        sb.append(", optIn=").append(this.optIn).append(", optOut=").append(this.optOut).append(", preferenceIdLatest=").append(this.preferenceIdLatest).append(", preferenceIdProduction=").append(this.preferenceIdProduction).append(", preferenceIdStage=").append(this.preferenceIdStage).append(", primaryCta=").append(this.primaryCta).append(", secondaryCta=").append(this.secondaryCta).append(", segmentationId=").append(this.segmentationId).append(", showPlay=").append(this.showPlay).append(", status=").append(this.status).append(", subtitle=").append(this.subtitle).append(", templateId=");
        sb.append(this.templateId).append(", title=").append(this.title).append(", top=").append(this.top).append(", videos=").append(this.videos).append(", waitTime=").append(this.waitTime).append(')');
        return sb.toString();
    }

    public ModuleDTO(@JsonProperty("accessibility") String str, @JsonProperty("analyticsListValue") String str2, @JsonProperty(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR) @ColorDeserialize String str3, @JsonProperty("bottom") ImageDTO imageDTO, @JsonProperty("componentName") String str4, @JsonProperty("contentType") String str5, @JsonProperty("cta") CtaDTO ctaDTO, @JsonProperty("description") TextDTO textDTO, @JsonProperty("dividerColor") @ColorDeserialize String str6, @JsonProperty("entityType") TypeDTO typeDTO, @JsonProperty("entityTypeIcon") TypeDTO typeDTO2, @JsonProperty("facilityId") String str7, @JsonProperty("full") ImageDTO imageDTO2, @JsonProperty("icon") IconDTO iconDTO, @JsonProperty(OTUXParamsKeys.OT_UX_ICON_COLOR) @ColorDeserialize String str8, @JsonProperty("image") ImageDTO imageDTO3, @JsonProperty("items") List<ItemDTO> list, @JsonProperty(OTUXParamsKeys.OT_UX_LINKS) List<ItemDTO> list2, @JsonProperty("loggedIn") Boolean bool, @JsonProperty("maxAppVersion") String str9, @JsonProperty("minAppVersion") String str10, @JsonProperty(SingleVideoItem.MODULE_CTA) CtaDTO ctaDTO2, @JsonProperty("note") TextDTO textDTO2, @JsonProperty("optIn") ItemDTO itemDTO, @JsonProperty("optOut") ItemDTO itemDTO2, @JsonProperty("preferenceIdLatest") String str11, @JsonProperty("preferenceIdProduction") String str12, @JsonProperty("preferenceIdStage") String str13, @JsonProperty(SingleVideoItem.PRIMARY_CTA) CtaDTO ctaDTO3, @JsonProperty(SingleVideoItem.SECONDARY_CTA) CtaDTO ctaDTO4, @JsonProperty("segmentationId") String str14, @JsonProperty("showPlay") Boolean bool2, @JsonProperty(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS) TextDTO textDTO3, @JsonProperty("subtitle") TextDTO textDTO4, @JsonProperty(DeepLinkPhotoPass.PARAM_TEMPLATE_ID) String str15, @JsonProperty("title") TextDTO textDTO5, @JsonProperty("top") ImageDTO imageDTO4, @JsonProperty("videos") List<ItemDTO> list3, @JsonProperty("waitTime") WaitTimeDTO waitTimeDTO) {
        this.accessibility = str;
        this.analyticsListValue = str2;
        this.backgroundColor = str3;
        this.bottom = imageDTO;
        this.componentName = str4;
        this.contentType = str5;
        this.cta = ctaDTO;
        this.description = textDTO;
        this.dividerColor = str6;
        this.entityType = typeDTO;
        this.entityTypeIcon = typeDTO2;
        this.facilityId = str7;
        this.full = imageDTO2;
        this.icon = iconDTO;
        this.iconColor = str8;
        this.image = imageDTO3;
        this.items = list;
        this.links = list2;
        this.isLoggedIn = bool;
        this.maxAppVersion = str9;
        this.minAppVersion = str10;
        this.moduleCta = ctaDTO2;
        this.note = textDTO2;
        this.optIn = itemDTO;
        this.optOut = itemDTO2;
        this.preferenceIdLatest = str11;
        this.preferenceIdProduction = str12;
        this.preferenceIdStage = str13;
        this.primaryCta = ctaDTO3;
        this.secondaryCta = ctaDTO4;
        this.segmentationId = str14;
        this.showPlay = bool2;
        this.status = textDTO3;
        this.subtitle = textDTO4;
        this.templateId = str15;
        this.title = textDTO5;
        this.top = imageDTO4;
        this.videos = list3;
        this.waitTime = waitTimeDTO;
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final ImageDTO getBottom() {
        return this.bottom;
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final CtaDTO getCta() {
        return this.cta;
    }

    public final TextDTO getDescription() {
        return this.description;
    }

    public final String getDividerColor() {
        return this.dividerColor;
    }

    public final TypeDTO getEntityType() {
        return this.entityType;
    }

    public final TypeDTO getEntityTypeIcon() {
        return this.entityTypeIcon;
    }

    public final String getFacilityId() {
        return this.facilityId;
    }

    public final ImageDTO getFull() {
        return this.full;
    }

    public final IconDTO getIcon() {
        return this.icon;
    }

    public final String getIconColor() {
        return this.iconColor;
    }

    public final ImageDTO getImage() {
        return this.image;
    }

    public final List<ItemDTO> getItems() {
        return this.items;
    }

    public final List<ItemDTO> getLinks() {
        return this.links;
    }

    public final Boolean isLoggedIn() {
        return this.isLoggedIn;
    }

    public final String getMaxAppVersion() {
        return this.maxAppVersion;
    }

    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    public final CtaDTO getModuleCta() {
        return this.moduleCta;
    }

    public final TextDTO getNote() {
        return this.note;
    }

    public final ItemDTO getOptIn() {
        return this.optIn;
    }

    public final ItemDTO getOptOut() {
        return this.optOut;
    }

    public final String getPreferenceIdLatest() {
        return this.preferenceIdLatest;
    }

    public final String getPreferenceIdProduction() {
        return this.preferenceIdProduction;
    }

    public final String getPreferenceIdStage() {
        return this.preferenceIdStage;
    }

    public final CtaDTO getPrimaryCta() {
        return this.primaryCta;
    }

    public final CtaDTO getSecondaryCta() {
        return this.secondaryCta;
    }

    public final String getSegmentationId() {
        return this.segmentationId;
    }

    public final Boolean getShowPlay() {
        return this.showPlay;
    }

    public final TextDTO getStatus() {
        return this.status;
    }

    public final TextDTO getSubtitle() {
        return this.subtitle;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final TextDTO getTitle() {
        return this.title;
    }

    public final ImageDTO getTop() {
        return this.top;
    }

    public final List<ItemDTO> getVideos() {
        return this.videos;
    }

    public final WaitTimeDTO getWaitTime() {
        return this.waitTime;
    }
}
