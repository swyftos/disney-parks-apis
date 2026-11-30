package com.disney.wdpro.bookingservices.dto.response;

import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.bookingservices.dto.AnnualPassDto;
import com.disney.wdpro.bookingservices.dto.DownPaymentAmountDto;
import com.disney.wdpro.bookingservices.dto.EntitlementAssignmentDto;
import com.disney.wdpro.bookingservices.dto.LinkDto;
import com.disney.wdpro.bookingservices.dto.MonthlyPaymentAmountDto;
import com.disney.wdpro.bookingservices.dto.PricingDto;
import com.disney.wdpro.bookingservices.model.Currency;
import com.disney.wdpro.bookingservices.model.VisitDayName;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import com.google.ar.core.ImageMetadata;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000Ë\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0003\b\u008b\u0001\b\u0086\b\u0018\u00002\u00020\u0001:&Æ\u0001Ç\u0001È\u0001É\u0001Ê\u0001Ë\u0001Ì\u0001Í\u0001Î\u0001Ï\u0001Ð\u0001Ñ\u0001Ò\u0001Ó\u0001Ô\u0001Õ\u0001Ö\u0001×\u0001Ø\u0001BÓ\u0003\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0004\u0012\u0006\u0010\u0017\u001a\u00020\u0004\u0012\u0006\u0010\u0018\u001a\u00020\u0004\u0012\u0006\u0010\u0019\u001a\u00020\u0004\u0012\u0006\u0010\u001a\u001a\u00020\u0004\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0012\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u001f\u001a\u00020\u0004\u0012\u0006\u0010 \u001a\u00020\u0004\u0012\u0006\u0010!\u001a\u00020\u0004\u0012\u0006\u0010\"\u001a\u00020#\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010%\u001a\u00020&\u0012\u0006\u0010'\u001a\u00020(\u0012\u0006\u0010)\u001a\u00020*\u0012\u0006\u0010+\u001a\u00020\u0004\u0012\u0006\u0010,\u001a\u00020-\u0012\u0006\u0010.\u001a\u00020#\u0012\u0006\u0010/\u001a\u00020#\u0012\u0006\u00100\u001a\u00020#\u0012\f\u00101\u001a\b\u0012\u0004\u0012\u0002020\u0012\u0012\u0006\u00103\u001a\u000204\u0012\b\u00105\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u00106\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\u0012\u0012\u0006\u00108\u001a\u000209\u0012\u0006\u0010:\u001a\u00020;\u0012\u0014\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020>\u0018\u00010=\u0012\u0014\u0010?\u001a\u0010\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020A\u0018\u00010=\u0012\u0006\u0010B\u001a\u00020#\u0012\u0006\u0010C\u001a\u00020D\u0012\u0006\u0010E\u001a\u00020#\u0012\u0006\u0010F\u001a\u00020\u0004\u0012\u0006\u0010G\u001a\u00020#\u0012\u0006\u0010H\u001a\u00020#\u0012\u0006\u0010I\u001a\u00020#\u0012\u0006\u0010J\u001a\u00020#\u0012\b\u0010K\u001a\u0004\u0018\u00010L\u0012\b\u0010M\u001a\u0004\u0018\u00010N¢\u0006\u0004\bO\u0010PJ&\u0010\u0093\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\n\u0010\u0094\u0001\u001a\u00020\bHÆ\u0003J\n\u0010\u0095\u0001\u001a\u00020\nHÆ\u0003J\n\u0010\u0096\u0001\u001a\u00020\fHÆ\u0003J\f\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\n\u0010\u0098\u0001\u001a\u00020\u0010HÆ\u0003J\u0012\u0010\u0099\u0001\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012HÆ\u0003J\n\u0010\u009a\u0001\u001a\u00020\u0015HÆ\u0003J\n\u0010\u009b\u0001\u001a\u00020\u0004HÆ\u0003J\n\u0010\u009c\u0001\u001a\u00020\u0004HÆ\u0003J\n\u0010\u009d\u0001\u001a\u00020\u0004HÆ\u0003J\n\u0010\u009e\u0001\u001a\u00020\u0004HÆ\u0003J\n\u0010\u009f\u0001\u001a\u00020\u0004HÆ\u0003J\u0010\u0010 \u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0012HÆ\u0003J\n\u0010¡\u0001\u001a\u00020\u001eHÆ\u0003J\n\u0010¢\u0001\u001a\u00020\u0004HÆ\u0003J\n\u0010£\u0001\u001a\u00020\u0004HÆ\u0003J\n\u0010¤\u0001\u001a\u00020\u0004HÆ\u0003J\n\u0010¥\u0001\u001a\u00020#HÆ\u0003J\n\u0010¦\u0001\u001a\u00020#HÆ\u0003J\n\u0010§\u0001\u001a\u00020&HÆ\u0003J\n\u0010¨\u0001\u001a\u00020(HÆ\u0003J\n\u0010©\u0001\u001a\u00020*HÆ\u0003J\n\u0010ª\u0001\u001a\u00020\u0004HÆ\u0003J\n\u0010«\u0001\u001a\u00020-HÆ\u0003J\n\u0010¬\u0001\u001a\u00020#HÆ\u0003J\n\u0010\u00ad\u0001\u001a\u00020#HÆ\u0003J\n\u0010®\u0001\u001a\u00020#HÆ\u0003J\u0010\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u0002020\u0012HÆ\u0003J\n\u0010°\u0001\u001a\u000204HÆ\u0003J\f\u0010±\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0012\u0010²\u0001\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\u0012HÆ\u0003J\n\u0010³\u0001\u001a\u000209HÆ\u0003J\n\u0010´\u0001\u001a\u00020;HÆ\u0003J\u0018\u0010µ\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020>\u0018\u00010=HÆ\u0003J\u0018\u0010¶\u0001\u001a\u0010\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020A\u0018\u00010=HÆ\u0003J\n\u0010·\u0001\u001a\u00020#HÆ\u0003J\n\u0010¸\u0001\u001a\u00020DHÆ\u0003J\n\u0010¹\u0001\u001a\u00020#HÆ\u0003J\n\u0010º\u0001\u001a\u00020\u0004HÆ\u0003J\n\u0010»\u0001\u001a\u00020#HÆ\u0003J\n\u0010¼\u0001\u001a\u00020#HÆ\u0003J\n\u0010½\u0001\u001a\u00020#HÆ\u0003J\n\u0010¾\u0001\u001a\u00020#HÆ\u0003J\f\u0010¿\u0001\u001a\u0004\u0018\u00010LHÆ\u0003J\f\u0010À\u0001\u001a\u0004\u0018\u00010NHÆ\u0003J²\u0004\u0010Á\u0001\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00042\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00122\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u00042\b\b\u0002\u0010 \u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020\u00042\b\b\u0002\u0010,\u001a\u00020-2\b\b\u0002\u0010.\u001a\u00020#2\b\b\u0002\u0010/\u001a\u00020#2\b\b\u0002\u00100\u001a\u00020#2\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u0002020\u00122\b\b\u0002\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\u00122\b\b\u0002\u00108\u001a\u0002092\b\b\u0002\u0010:\u001a\u00020;2\u0016\b\u0002\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020>\u0018\u00010=2\u0016\b\u0002\u0010?\u001a\u0010\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020A\u0018\u00010=2\b\b\u0002\u0010B\u001a\u00020#2\b\b\u0002\u0010C\u001a\u00020D2\b\b\u0002\u0010E\u001a\u00020#2\b\b\u0002\u0010F\u001a\u00020\u00042\b\b\u0002\u0010G\u001a\u00020#2\b\b\u0002\u0010H\u001a\u00020#2\b\b\u0002\u0010I\u001a\u00020#2\b\b\u0002\u0010J\u001a\u00020#2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010L2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010NHÆ\u0001J\u0015\u0010Â\u0001\u001a\u00020#2\t\u0010Ã\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010Ä\u0001\u001a\u00020DHÖ\u0001J\n\u0010Å\u0001\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\bU\u0010VR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\bW\u0010XR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\bY\u0010ZR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\\R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b_\u0010`R\u0011\u0010\u0016\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\ba\u0010bR\u0011\u0010\u0017\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bc\u0010bR\u0011\u0010\u0018\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bd\u0010bR\u0011\u0010\u0019\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\be\u0010bR\u0011\u0010\u001a\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bf\u0010bR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0012¢\u0006\b\n\u0000\u001a\u0004\bg\u0010^R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\bh\u0010iR\u0011\u0010\u001f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bj\u0010bR\u0011\u0010 \u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bk\u0010bR\u0011\u0010!\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bl\u0010bR\u0011\u0010\"\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\bm\u0010nR\u0011\u0010$\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\bo\u0010nR\u0011\u0010%\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\bp\u0010qR\u0011\u0010'\u001a\u00020(¢\u0006\b\n\u0000\u001a\u0004\br\u0010sR\u0011\u0010)\u001a\u00020*¢\u0006\b\n\u0000\u001a\u0004\bt\u0010uR\u0011\u0010+\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bv\u0010bR\u0011\u0010,\u001a\u00020-¢\u0006\b\n\u0000\u001a\u0004\bw\u0010xR\u0011\u0010.\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\by\u0010nR\u0011\u0010/\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\bz\u0010nR\u0011\u00100\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b{\u0010nR\u0017\u00101\u001a\b\u0012\u0004\u0012\u0002020\u0012¢\u0006\b\n\u0000\u001a\u0004\b|\u0010^R\u0011\u00103\u001a\u000204¢\u0006\b\n\u0000\u001a\u0004\b}\u0010~R\u0013\u00105\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010bR\u001a\u00106\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\u0012¢\u0006\t\n\u0000\u001a\u0005\b\u0080\u0001\u0010^R\u0013\u00108\u001a\u000209¢\u0006\n\n\u0000\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0013\u0010:\u001a\u00020;¢\u0006\n\n\u0000\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R!\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020>\u0018\u00010=¢\u0006\n\n\u0000\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R!\u0010?\u001a\u0010\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020A\u0018\u00010=¢\u0006\n\n\u0000\u001a\u0006\b\u0087\u0001\u0010\u0086\u0001R\u0012\u0010B\u001a\u00020#¢\u0006\t\n\u0000\u001a\u0005\b\u0088\u0001\u0010nR\u0013\u0010C\u001a\u00020D¢\u0006\n\n\u0000\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0012\u0010E\u001a\u00020#¢\u0006\t\n\u0000\u001a\u0005\b\u008b\u0001\u0010nR\u0012\u0010F\u001a\u00020\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u008c\u0001\u0010bR\u0012\u0010G\u001a\u00020#¢\u0006\t\n\u0000\u001a\u0005\b\u008d\u0001\u0010nR\u0012\u0010H\u001a\u00020#¢\u0006\t\n\u0000\u001a\u0005\b\u008e\u0001\u0010nR\u0011\u0010I\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\bI\u0010nR\u0011\u0010J\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010nR\u0015\u0010K\u001a\u0004\u0018\u00010L¢\u0006\n\n\u0000\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0015\u0010M\u001a\u0004\u0018\u00010N¢\u0006\n\n\u0000\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001¨\u0006Ù\u0001"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", "shippingAddress", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$ShippingAddressDto;", "shippingPhone", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$ShippingPhoneDto;", "shipToName", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$ShipToNameDto;", "shippingCost", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$ShippingCostDto;", "pricing", "Lcom/disney/wdpro/bookingservices/dto/PricingDto;", "payments", "", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$PaymentDto;", "remainingBalance", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$RemainingBalanceDto;", "selectedDeliveryOption", "totalNumberOfItems", "status", DineCrashHelper.DINE_RESERVATION_TYPE, "bookingTermsAndConditions", "confirmationEmails", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$ConfirmationEmailDto;", "totalDepositDue", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TotalDepositDue;", "balanceDueDate", "depositDueDate", CheckoutConstants.SWID, "prepayAnyway", "", "diningPlanEligible", "diningPlanInformation", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$DiningPlanInformationDto;", "termsAndConditions", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TermsAndConditionsDto;", "deliveryOption", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$DeliveryOptionDto;", PhotoPassConstants.STORE_ID_KEY, "nextSteps", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto;", "supportsInsurance", "insuranceSellable", "supportsDeliverySkip", "guests", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$GuestDto;", "submissionContext", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$SubmissionContextDto;", "bookingDate", "bookingErrors", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$BookingError;", "guestProfile", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$GuestProfileDto;", "orderItems", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto;", "calendars", "", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$CalendarDto;", "calendarNames", "Lcom/disney/wdpro/bookingservices/model/VisitDayName;", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$CalendarNameDto;", "holdEligible", "maxHoldDays", "", "soCalAffiliation", "orderType", "taxExemptOrganization", "dtg", "isGift", "isGiftable", "monthlyPaymentAmount", "Lcom/disney/wdpro/bookingservices/dto/MonthlyPaymentAmountDto;", "downPaymentAmount", "Lcom/disney/wdpro/bookingservices/dto/DownPaymentAmountDto;", "<init>", "(Ljava/util/HashMap;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$ShippingAddressDto;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$ShippingPhoneDto;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$ShipToNameDto;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$ShippingCostDto;Lcom/disney/wdpro/bookingservices/dto/PricingDto;Ljava/util/List;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$RemainingBalanceDto;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TotalDepositDue;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$DiningPlanInformationDto;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TermsAndConditionsDto;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$DeliveryOptionDto;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto;ZZZLjava/util/List;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$SubmissionContextDto;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$GuestProfileDto;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto;Ljava/util/Map;Ljava/util/Map;ZIZLjava/lang/String;ZZZZLcom/disney/wdpro/bookingservices/dto/MonthlyPaymentAmountDto;Lcom/disney/wdpro/bookingservices/dto/DownPaymentAmountDto;)V", "getLinks", "()Ljava/util/HashMap;", "getShippingAddress", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$ShippingAddressDto;", "getShippingPhone", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$ShippingPhoneDto;", "getShipToName", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$ShipToNameDto;", "getShippingCost", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$ShippingCostDto;", "getPricing", "()Lcom/disney/wdpro/bookingservices/dto/PricingDto;", "getPayments", "()Ljava/util/List;", "getRemainingBalance", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$RemainingBalanceDto;", "getSelectedDeliveryOption", "()Ljava/lang/String;", "getTotalNumberOfItems", "getStatus", "getType", "getBookingTermsAndConditions", "getConfirmationEmails", "getTotalDepositDue", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TotalDepositDue;", "getBalanceDueDate", "getDepositDueDate", "getSwid", "getPrepayAnyway", "()Z", "getDiningPlanEligible", "getDiningPlanInformation", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$DiningPlanInformationDto;", "getTermsAndConditions", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TermsAndConditionsDto;", "getDeliveryOption", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$DeliveryOptionDto;", "getStoreId", "getNextSteps", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto;", "getSupportsInsurance", "getInsuranceSellable", "getSupportsDeliverySkip", "getGuests", "getSubmissionContext", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$SubmissionContextDto;", "getBookingDate", "getBookingErrors", "getGuestProfile", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$GuestProfileDto;", "getOrderItems", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto;", "getCalendars", "()Ljava/util/Map;", "getCalendarNames", "getHoldEligible", "getMaxHoldDays", "()I", "getSoCalAffiliation", "getOrderType", "getTaxExemptOrganization", "getDtg", "getMonthlyPaymentAmount", "()Lcom/disney/wdpro/bookingservices/dto/MonthlyPaymentAmountDto;", "getDownPaymentAmount", "()Lcom/disney/wdpro/bookingservices/dto/DownPaymentAmountDto;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "copy", "equals", "other", "hashCode", "toString", "ShippingPhoneDto", "TotalDepositDue", "ShippingAddressDto", "PaymentDto", "GuestProfileDto", "TermsAndConditionsDto", "GuestDto", "NextStepsDto", "RemainingBalanceDto", "ShippingCostDto", "ShipToNameDto", "SubmissionContextDto", "ConfirmationEmailDto", "DeliveryOptionDto", "DiningPlanInformationDto", "OrderItemsDto", "CalendarDto", "CalendarNameDto", "BookingError", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExpressCheckoutResponseDto {

    @NotNull
    private final String balanceDueDate;

    @Nullable
    private final String bookingDate;

    @Nullable
    private final List<BookingError> bookingErrors;

    @NotNull
    private final String bookingTermsAndConditions;

    @Nullable
    private final Map<VisitDayName, CalendarNameDto> calendarNames;

    @Nullable
    private final Map<String, CalendarDto> calendars;

    @NotNull
    private final List<ConfirmationEmailDto> confirmationEmails;

    @NotNull
    private final DeliveryOptionDto deliveryOption;

    @NotNull
    private final String depositDueDate;
    private final boolean diningPlanEligible;

    @NotNull
    private final DiningPlanInformationDto diningPlanInformation;

    @Nullable
    private final DownPaymentAmountDto downPaymentAmount;
    private final boolean dtg;

    @NotNull
    private final GuestProfileDto guestProfile;

    @NotNull
    private final List<GuestDto> guests;
    private final boolean holdEligible;
    private final boolean insuranceSellable;
    private final boolean isGift;
    private final boolean isGiftable;

    @NotNull
    private final HashMap<String, LinkDto> links;
    private final int maxHoldDays;

    @Nullable
    private final MonthlyPaymentAmountDto monthlyPaymentAmount;

    @NotNull
    private final NextStepsDto nextSteps;

    @NotNull
    private final OrderItemsDto orderItems;

    @NotNull
    private final String orderType;

    @Nullable
    private final List<PaymentDto> payments;
    private final boolean prepayAnyway;

    @NotNull
    private final PricingDto pricing;

    @NotNull
    private final RemainingBalanceDto remainingBalance;

    @NotNull
    private final String selectedDeliveryOption;

    @NotNull
    private final ShipToNameDto shipToName;

    @NotNull
    private final ShippingAddressDto shippingAddress;

    @Nullable
    private final ShippingCostDto shippingCost;

    @NotNull
    private final ShippingPhoneDto shippingPhone;
    private final boolean soCalAffiliation;

    @NotNull
    private final String status;

    @NotNull
    private final String storeId;

    @NotNull
    private final SubmissionContextDto submissionContext;
    private final boolean supportsDeliverySkip;
    private final boolean supportsInsurance;

    @NotNull
    private final String swid;
    private final boolean taxExemptOrganization;

    @NotNull
    private final TermsAndConditionsDto termsAndConditions;

    @NotNull
    private final TotalDepositDue totalDepositDue;

    @NotNull
    private final String totalNumberOfItems;

    @NotNull
    private final String type;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$BookingError;", "", "code", "", "description", DineCrashHelper.DINE_RESERVATION_TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getDescription", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BookingError {

        @NotNull
        private final String code;

        @NotNull
        private final String description;

        @NotNull
        private final String type;

        public BookingError(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "code");
            Intrinsics.checkNotNullParameter(str2, "description");
            Intrinsics.checkNotNullParameter(str3, DineCrashHelper.DINE_RESERVATION_TYPE);
            this.code = str;
            this.description = str2;
            this.type = str3;
        }

        public static /* synthetic */ BookingError copy$default(BookingError bookingError, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bookingError.code;
            }
            if ((i & 2) != 0) {
                str2 = bookingError.description;
            }
            if ((i & 4) != 0) {
                str3 = bookingError.type;
            }
            return bookingError.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        public final BookingError copy(@NotNull String code, @NotNull String description, @NotNull String type) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
            return new BookingError(code, description, type);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BookingError)) {
                return false;
            }
            BookingError bookingError = (BookingError) other;
            return Intrinsics.areEqual(this.code, bookingError.code) && Intrinsics.areEqual(this.description, bookingError.description) && Intrinsics.areEqual(this.type, bookingError.type);
        }

        @NotNull
        public final String getCode() {
            return this.code;
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            return (((this.code.hashCode() * 31) + this.description.hashCode()) * 31) + this.type.hashCode();
        }

        @NotNull
        public String toString() {
            return "BookingError(code=" + this.code + ", description=" + this.description + ", type=" + this.type + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$CalendarDto;", "", "dates", "", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$CalendarDto$DateDto;", "timeZone", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getDates", "()Ljava/util/List;", "getTimeZone", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "DateDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CalendarDto {

        @NotNull
        private final List<DateDto> dates;

        @NotNull
        private final String timeZone;

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$CalendarDto$DateDto;", "", "calendarName", "Lcom/disney/wdpro/bookingservices/model/VisitDayName;", DineCrashHelper.DINE_RESERVATION_DATE, "", "tier", "<init>", "(Lcom/disney/wdpro/bookingservices/model/VisitDayName;Ljava/lang/String;Ljava/lang/String;)V", "getCalendarName", "()Lcom/disney/wdpro/bookingservices/model/VisitDayName;", "getDate", "()Ljava/lang/String;", "getTier", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DateDto {

            @NotNull
            private final VisitDayName calendarName;

            @NotNull
            private final String date;

            @NotNull
            private final String tier;

            public DateDto(@NotNull VisitDayName visitDayName, @NotNull String str, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(visitDayName, "calendarName");
                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_DATE);
                Intrinsics.checkNotNullParameter(str2, "tier");
                this.calendarName = visitDayName;
                this.date = str;
                this.tier = str2;
            }

            public static /* synthetic */ DateDto copy$default(DateDto dateDto, VisitDayName visitDayName, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    visitDayName = dateDto.calendarName;
                }
                if ((i & 2) != 0) {
                    str = dateDto.date;
                }
                if ((i & 4) != 0) {
                    str2 = dateDto.tier;
                }
                return dateDto.copy(visitDayName, str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final VisitDayName getCalendarName() {
                return this.calendarName;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getDate() {
                return this.date;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getTier() {
                return this.tier;
            }

            @NotNull
            public final DateDto copy(@NotNull VisitDayName calendarName, @NotNull String date, @NotNull String tier) {
                Intrinsics.checkNotNullParameter(calendarName, "calendarName");
                Intrinsics.checkNotNullParameter(date, DineCrashHelper.DINE_RESERVATION_DATE);
                Intrinsics.checkNotNullParameter(tier, "tier");
                return new DateDto(calendarName, date, tier);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DateDto)) {
                    return false;
                }
                DateDto dateDto = (DateDto) other;
                return this.calendarName == dateDto.calendarName && Intrinsics.areEqual(this.date, dateDto.date) && Intrinsics.areEqual(this.tier, dateDto.tier);
            }

            @NotNull
            public final VisitDayName getCalendarName() {
                return this.calendarName;
            }

            @NotNull
            public final String getDate() {
                return this.date;
            }

            @NotNull
            public final String getTier() {
                return this.tier;
            }

            public int hashCode() {
                return (((this.calendarName.hashCode() * 31) + this.date.hashCode()) * 31) + this.tier.hashCode();
            }

            @NotNull
            public String toString() {
                return "DateDto(calendarName=" + this.calendarName + ", date=" + this.date + ", tier=" + this.tier + ")";
            }
        }

        public CalendarDto(@NotNull List<DateDto> list, @NotNull String str) {
            Intrinsics.checkNotNullParameter(list, "dates");
            Intrinsics.checkNotNullParameter(str, "timeZone");
            this.dates = list;
            this.timeZone = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CalendarDto copy$default(CalendarDto calendarDto, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = calendarDto.dates;
            }
            if ((i & 2) != 0) {
                str = calendarDto.timeZone;
            }
            return calendarDto.copy(list, str);
        }

        @NotNull
        public final List<DateDto> component1() {
            return this.dates;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTimeZone() {
            return this.timeZone;
        }

        @NotNull
        public final CalendarDto copy(@NotNull List<DateDto> dates, @NotNull String timeZone) {
            Intrinsics.checkNotNullParameter(dates, "dates");
            Intrinsics.checkNotNullParameter(timeZone, "timeZone");
            return new CalendarDto(dates, timeZone);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CalendarDto)) {
                return false;
            }
            CalendarDto calendarDto = (CalendarDto) other;
            return Intrinsics.areEqual(this.dates, calendarDto.dates) && Intrinsics.areEqual(this.timeZone, calendarDto.timeZone);
        }

        @NotNull
        public final List<DateDto> getDates() {
            return this.dates;
        }

        @NotNull
        public final String getTimeZone() {
            return this.timeZone;
        }

        public int hashCode() {
            return (this.dates.hashCode() * 31) + this.timeZone.hashCode();
        }

        @NotNull
        public String toString() {
            return "CalendarDto(dates=" + this.dates + ", timeZone=" + this.timeZone + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$CalendarNameDto;", "", "text", "", "html", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getHtml", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CalendarNameDto {

        @Nullable
        private final String html;

        @NotNull
        private final String text;

        public CalendarNameDto(@NotNull String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(str, "text");
            this.text = str;
            this.html = str2;
        }

        public static /* synthetic */ CalendarNameDto copy$default(CalendarNameDto calendarNameDto, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = calendarNameDto.text;
            }
            if ((i & 2) != 0) {
                str2 = calendarNameDto.html;
            }
            return calendarNameDto.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHtml() {
            return this.html;
        }

        @NotNull
        public final CalendarNameDto copy(@NotNull String text, @Nullable String html) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new CalendarNameDto(text, html);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CalendarNameDto)) {
                return false;
            }
            CalendarNameDto calendarNameDto = (CalendarNameDto) other;
            return Intrinsics.areEqual(this.text, calendarNameDto.text) && Intrinsics.areEqual(this.html, calendarNameDto.html);
        }

        @Nullable
        public final String getHtml() {
            return this.html;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            String str = this.html;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "CalendarNameDto(text=" + this.text + ", html=" + this.html + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$ConfirmationEmailDto;", "", "emailAddress", "", "<init>", "(Ljava/lang/String;)V", "getEmailAddress", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ConfirmationEmailDto {

        @NotNull
        private final String emailAddress;

        public ConfirmationEmailDto(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "emailAddress");
            this.emailAddress = str;
        }

        public static /* synthetic */ ConfirmationEmailDto copy$default(ConfirmationEmailDto confirmationEmailDto, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = confirmationEmailDto.emailAddress;
            }
            return confirmationEmailDto.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEmailAddress() {
            return this.emailAddress;
        }

        @NotNull
        public final ConfirmationEmailDto copy(@NotNull String emailAddress) {
            Intrinsics.checkNotNullParameter(emailAddress, "emailAddress");
            return new ConfirmationEmailDto(emailAddress);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ConfirmationEmailDto) && Intrinsics.areEqual(this.emailAddress, ((ConfirmationEmailDto) other).emailAddress);
        }

        @NotNull
        public final String getEmailAddress() {
            return this.emailAddress;
        }

        public int hashCode() {
            return this.emailAddress.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConfirmationEmailDto(emailAddress=" + this.emailAddress + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b;\b\u0086\b\u0018\u00002\u00020\u0001:\u0001WBå\u0001\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0015\u001a\u00020\u0004\u0012\u0006\u0010\u0016\u001a\u00020\u0004\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001f\u0010 J%\u0010<\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010=\u001a\u00020\u0004HÆ\u0003J\t\u0010>\u001a\u00020\u0004HÆ\u0003J\t\u0010?\u001a\u00020\u0004HÆ\u0003J\t\u0010@\u001a\u00020\u000bHÆ\u0003J\t\u0010A\u001a\u00020\rHÆ\u0003J\t\u0010B\u001a\u00020\u0004HÆ\u0003J\t\u0010C\u001a\u00020\u0004HÆ\u0003J\t\u0010D\u001a\u00020\u0004HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010F\u001a\u00020\u0004HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010I\u001a\u00020\u0004HÆ\u0003J\t\u0010J\u001a\u00020\u0004HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010P\u001a\u00020\u001dHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0093\u0002\u0010R\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010S\u001a\u00020\u001d2\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010U\u001a\u00020\u000bHÖ\u0001J\t\u0010V\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u000e\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010$R\u0011\u0010\u000f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010$R\u0011\u0010\u0010\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010$R\u0011\u0010\u0012\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010$R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010$R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010$R\u0011\u0010\u0015\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010$R\u0011\u0010\u0016\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010$R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010$R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010$R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010$R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010$R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010$R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010$¨\u0006X"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$DeliveryOptionDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", DineConstants.DEEP_LINK_PARAMETER_ID, "pickupArea", "salesType", "leadTime", "", "pricing", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$DeliveryOptionDto$PricingDto;", "deliveryMethodDescription", "name", "deliveryItemDescription", "deliveryItemDescriptionBOLT", "deliveryShippingDescription", "deliveryShippingDescriptionBOLT", "deliveryMethodDescriptionMobile", "deliveryMethodDescriptionMobileHeader", "deliveryMethodDescriptionMobileBody", "deliveryMethodDescriptionMobileHeaderAP", "deliveryMethodDescriptionMobileBodyAP", "deliveryMethodDescriptionBOLT", "mobileDisclaimer", "mobileDisclaimerFinePrint", "dtg", "", "eTicketDescriptionMobile", "<init>", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$DeliveryOptionDto$PricingDto;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getLinks", "()Ljava/util/HashMap;", "getId", "()Ljava/lang/String;", "getPickupArea", "getSalesType", "getLeadTime", "()I", "getPricing", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$DeliveryOptionDto$PricingDto;", "getDeliveryMethodDescription", "getName", "getDeliveryItemDescription", "getDeliveryItemDescriptionBOLT", "getDeliveryShippingDescription", "getDeliveryShippingDescriptionBOLT", "getDeliveryMethodDescriptionMobile", "getDeliveryMethodDescriptionMobileHeader", "getDeliveryMethodDescriptionMobileBody", "getDeliveryMethodDescriptionMobileHeaderAP", "getDeliveryMethodDescriptionMobileBodyAP", "getDeliveryMethodDescriptionBOLT", "getMobileDisclaimer", "getMobileDisclaimerFinePrint", "getDtg", "()Z", "getETicketDescriptionMobile", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "equals", "other", "hashCode", "toString", "PricingDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DeliveryOptionDto {

        @NotNull
        private final String deliveryItemDescription;

        @Nullable
        private final String deliveryItemDescriptionBOLT;

        @NotNull
        private final String deliveryMethodDescription;

        @Nullable
        private final String deliveryMethodDescriptionBOLT;

        @Nullable
        private final String deliveryMethodDescriptionMobile;

        @NotNull
        private final String deliveryMethodDescriptionMobileBody;

        @SerializedName("deliveryMethodDescriptionMobileBody.AP")
        @Nullable
        private final String deliveryMethodDescriptionMobileBodyAP;

        @NotNull
        private final String deliveryMethodDescriptionMobileHeader;

        @SerializedName("deliveryMethodDescriptionMobileHeader.AP")
        @Nullable
        private final String deliveryMethodDescriptionMobileHeaderAP;

        @NotNull
        private final String deliveryShippingDescription;

        @Nullable
        private final String deliveryShippingDescriptionBOLT;
        private final boolean dtg;

        @Nullable
        private final String eTicketDescriptionMobile;

        @NotNull
        private final String id;
        private final int leadTime;

        @NotNull
        private final HashMap<String, LinkDto> links;

        @Nullable
        private final String mobileDisclaimer;

        @Nullable
        private final String mobileDisclaimerFinePrint;

        @NotNull
        private final String name;

        @NotNull
        private final String pickupArea;

        @NotNull
        private final PricingDto pricing;

        @NotNull
        private final String salesType;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$DeliveryOptionDto$PricingDto;", "", "subtotal", "", "tax", "gratuity", "total", "currency", "Lcom/disney/wdpro/bookingservices/model/Currency;", "commission", "taxIncluded", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/Currency;Ljava/lang/String;Z)V", "getSubtotal", "()Ljava/lang/String;", "getTax", "getGratuity", "getTotal", "getCurrency", "()Lcom/disney/wdpro/bookingservices/model/Currency;", "getCommission", "getTaxIncluded", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PricingDto {

            @NotNull
            private final String commission;

            @NotNull
            private final Currency currency;

            @NotNull
            private final String gratuity;

            @NotNull
            private final String subtotal;

            @NotNull
            private final String tax;
            private final boolean taxIncluded;

            @NotNull
            private final String total;

            public PricingDto(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Currency currency, @NotNull String str5, boolean z) {
                Intrinsics.checkNotNullParameter(str, "subtotal");
                Intrinsics.checkNotNullParameter(str2, "tax");
                Intrinsics.checkNotNullParameter(str3, "gratuity");
                Intrinsics.checkNotNullParameter(str4, "total");
                Intrinsics.checkNotNullParameter(currency, "currency");
                Intrinsics.checkNotNullParameter(str5, "commission");
                this.subtotal = str;
                this.tax = str2;
                this.gratuity = str3;
                this.total = str4;
                this.currency = currency;
                this.commission = str5;
                this.taxIncluded = z;
            }

            public static /* synthetic */ PricingDto copy$default(PricingDto pricingDto, String str, String str2, String str3, String str4, Currency currency, String str5, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = pricingDto.subtotal;
                }
                if ((i & 2) != 0) {
                    str2 = pricingDto.tax;
                }
                if ((i & 4) != 0) {
                    str3 = pricingDto.gratuity;
                }
                if ((i & 8) != 0) {
                    str4 = pricingDto.total;
                }
                if ((i & 16) != 0) {
                    currency = pricingDto.currency;
                }
                if ((i & 32) != 0) {
                    str5 = pricingDto.commission;
                }
                if ((i & 64) != 0) {
                    z = pricingDto.taxIncluded;
                }
                String str6 = str5;
                boolean z2 = z;
                Currency currency2 = currency;
                String str7 = str3;
                return pricingDto.copy(str, str2, str7, str4, currency2, str6, z2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSubtotal() {
                return this.subtotal;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getTax() {
                return this.tax;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getGratuity() {
                return this.gratuity;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getTotal() {
                return this.total;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final Currency getCurrency() {
                return this.currency;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getCommission() {
                return this.commission;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final boolean getTaxIncluded() {
                return this.taxIncluded;
            }

            @NotNull
            public final PricingDto copy(@NotNull String subtotal, @NotNull String tax, @NotNull String gratuity, @NotNull String total, @NotNull Currency currency, @NotNull String commission, boolean taxIncluded) {
                Intrinsics.checkNotNullParameter(subtotal, "subtotal");
                Intrinsics.checkNotNullParameter(tax, "tax");
                Intrinsics.checkNotNullParameter(gratuity, "gratuity");
                Intrinsics.checkNotNullParameter(total, "total");
                Intrinsics.checkNotNullParameter(currency, "currency");
                Intrinsics.checkNotNullParameter(commission, "commission");
                return new PricingDto(subtotal, tax, gratuity, total, currency, commission, taxIncluded);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PricingDto)) {
                    return false;
                }
                PricingDto pricingDto = (PricingDto) other;
                return Intrinsics.areEqual(this.subtotal, pricingDto.subtotal) && Intrinsics.areEqual(this.tax, pricingDto.tax) && Intrinsics.areEqual(this.gratuity, pricingDto.gratuity) && Intrinsics.areEqual(this.total, pricingDto.total) && this.currency == pricingDto.currency && Intrinsics.areEqual(this.commission, pricingDto.commission) && this.taxIncluded == pricingDto.taxIncluded;
            }

            @NotNull
            public final String getCommission() {
                return this.commission;
            }

            @NotNull
            public final Currency getCurrency() {
                return this.currency;
            }

            @NotNull
            public final String getGratuity() {
                return this.gratuity;
            }

            @NotNull
            public final String getSubtotal() {
                return this.subtotal;
            }

            @NotNull
            public final String getTax() {
                return this.tax;
            }

            public final boolean getTaxIncluded() {
                return this.taxIncluded;
            }

            @NotNull
            public final String getTotal() {
                return this.total;
            }

            public int hashCode() {
                return (((((((((((this.subtotal.hashCode() * 31) + this.tax.hashCode()) * 31) + this.gratuity.hashCode()) * 31) + this.total.hashCode()) * 31) + this.currency.hashCode()) * 31) + this.commission.hashCode()) * 31) + Boolean.hashCode(this.taxIncluded);
            }

            @NotNull
            public String toString() {
                return "PricingDto(subtotal=" + this.subtotal + ", tax=" + this.tax + ", gratuity=" + this.gratuity + ", total=" + this.total + ", currency=" + this.currency + ", commission=" + this.commission + ", taxIncluded=" + this.taxIncluded + ")";
            }
        }

        public DeliveryOptionDto(@NotNull HashMap<String, LinkDto> map, @NotNull String str, @NotNull String str2, @NotNull String str3, int i, @NotNull PricingDto pricingDto, @NotNull String str4, @NotNull String str5, @NotNull String str6, @Nullable String str7, @NotNull String str8, @Nullable String str9, @Nullable String str10, @NotNull String str11, @NotNull String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, boolean z, @Nullable String str18) {
            Intrinsics.checkNotNullParameter(map, "links");
            Intrinsics.checkNotNullParameter(str, DineConstants.DEEP_LINK_PARAMETER_ID);
            Intrinsics.checkNotNullParameter(str2, "pickupArea");
            Intrinsics.checkNotNullParameter(str3, "salesType");
            Intrinsics.checkNotNullParameter(pricingDto, "pricing");
            Intrinsics.checkNotNullParameter(str4, "deliveryMethodDescription");
            Intrinsics.checkNotNullParameter(str5, "name");
            Intrinsics.checkNotNullParameter(str6, "deliveryItemDescription");
            Intrinsics.checkNotNullParameter(str8, "deliveryShippingDescription");
            Intrinsics.checkNotNullParameter(str11, "deliveryMethodDescriptionMobileHeader");
            Intrinsics.checkNotNullParameter(str12, "deliveryMethodDescriptionMobileBody");
            this.links = map;
            this.id = str;
            this.pickupArea = str2;
            this.salesType = str3;
            this.leadTime = i;
            this.pricing = pricingDto;
            this.deliveryMethodDescription = str4;
            this.name = str5;
            this.deliveryItemDescription = str6;
            this.deliveryItemDescriptionBOLT = str7;
            this.deliveryShippingDescription = str8;
            this.deliveryShippingDescriptionBOLT = str9;
            this.deliveryMethodDescriptionMobile = str10;
            this.deliveryMethodDescriptionMobileHeader = str11;
            this.deliveryMethodDescriptionMobileBody = str12;
            this.deliveryMethodDescriptionMobileHeaderAP = str13;
            this.deliveryMethodDescriptionMobileBodyAP = str14;
            this.deliveryMethodDescriptionBOLT = str15;
            this.mobileDisclaimer = str16;
            this.mobileDisclaimerFinePrint = str17;
            this.dtg = z;
            this.eTicketDescriptionMobile = str18;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DeliveryOptionDto copy$default(DeliveryOptionDto deliveryOptionDto, HashMap map, String str, String str2, String str3, int i, PricingDto pricingDto, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, boolean z, String str18, int i2, Object obj) {
            String str19;
            boolean z2;
            HashMap map2 = (i2 & 1) != 0 ? deliveryOptionDto.links : map;
            String str20 = (i2 & 2) != 0 ? deliveryOptionDto.id : str;
            String str21 = (i2 & 4) != 0 ? deliveryOptionDto.pickupArea : str2;
            String str22 = (i2 & 8) != 0 ? deliveryOptionDto.salesType : str3;
            int i3 = (i2 & 16) != 0 ? deliveryOptionDto.leadTime : i;
            PricingDto pricingDto2 = (i2 & 32) != 0 ? deliveryOptionDto.pricing : pricingDto;
            String str23 = (i2 & 64) != 0 ? deliveryOptionDto.deliveryMethodDescription : str4;
            String str24 = (i2 & 128) != 0 ? deliveryOptionDto.name : str5;
            String str25 = (i2 & 256) != 0 ? deliveryOptionDto.deliveryItemDescription : str6;
            String str26 = (i2 & 512) != 0 ? deliveryOptionDto.deliveryItemDescriptionBOLT : str7;
            String str27 = (i2 & 1024) != 0 ? deliveryOptionDto.deliveryShippingDescription : str8;
            String str28 = (i2 & 2048) != 0 ? deliveryOptionDto.deliveryShippingDescriptionBOLT : str9;
            String str29 = (i2 & 4096) != 0 ? deliveryOptionDto.deliveryMethodDescriptionMobile : str10;
            String str30 = (i2 & 8192) != 0 ? deliveryOptionDto.deliveryMethodDescriptionMobileHeader : str11;
            HashMap map3 = map2;
            String str31 = (i2 & 16384) != 0 ? deliveryOptionDto.deliveryMethodDescriptionMobileBody : str12;
            String str32 = (i2 & 32768) != 0 ? deliveryOptionDto.deliveryMethodDescriptionMobileHeaderAP : str13;
            String str33 = (i2 & ImageMetadata.CONTROL_AE_ANTIBANDING_MODE) != 0 ? deliveryOptionDto.deliveryMethodDescriptionMobileBodyAP : str14;
            String str34 = (i2 & 131072) != 0 ? deliveryOptionDto.deliveryMethodDescriptionBOLT : str15;
            String str35 = (i2 & 262144) != 0 ? deliveryOptionDto.mobileDisclaimer : str16;
            String str36 = (i2 & ImageMetadata.LENS_APERTURE) != 0 ? deliveryOptionDto.mobileDisclaimerFinePrint : str17;
            boolean z3 = (i2 & ImageMetadata.SHADING_MODE) != 0 ? deliveryOptionDto.dtg : z;
            if ((i2 & 2097152) != 0) {
                z2 = z3;
                str19 = deliveryOptionDto.eTicketDescriptionMobile;
            } else {
                str19 = str18;
                z2 = z3;
            }
            return deliveryOptionDto.copy(map3, str20, str21, str22, i3, pricingDto2, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, z2, str19);
        }

        @NotNull
        public final HashMap<String, LinkDto> component1() {
            return this.links;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getDeliveryItemDescriptionBOLT() {
            return this.deliveryItemDescriptionBOLT;
        }

        @NotNull
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getDeliveryShippingDescription() {
            return this.deliveryShippingDescription;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getDeliveryShippingDescriptionBOLT() {
            return this.deliveryShippingDescriptionBOLT;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getDeliveryMethodDescriptionMobile() {
            return this.deliveryMethodDescriptionMobile;
        }

        @NotNull
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getDeliveryMethodDescriptionMobileHeader() {
            return this.deliveryMethodDescriptionMobileHeader;
        }

        @NotNull
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getDeliveryMethodDescriptionMobileBody() {
            return this.deliveryMethodDescriptionMobileBody;
        }

        @Nullable
        /* JADX INFO: renamed from: component16, reason: from getter */
        public final String getDeliveryMethodDescriptionMobileHeaderAP() {
            return this.deliveryMethodDescriptionMobileHeaderAP;
        }

        @Nullable
        /* JADX INFO: renamed from: component17, reason: from getter */
        public final String getDeliveryMethodDescriptionMobileBodyAP() {
            return this.deliveryMethodDescriptionMobileBodyAP;
        }

        @Nullable
        /* JADX INFO: renamed from: component18, reason: from getter */
        public final String getDeliveryMethodDescriptionBOLT() {
            return this.deliveryMethodDescriptionBOLT;
        }

        @Nullable
        /* JADX INFO: renamed from: component19, reason: from getter */
        public final String getMobileDisclaimer() {
            return this.mobileDisclaimer;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: component20, reason: from getter */
        public final String getMobileDisclaimerFinePrint() {
            return this.mobileDisclaimerFinePrint;
        }

        /* JADX INFO: renamed from: component21, reason: from getter */
        public final boolean getDtg() {
            return this.dtg;
        }

        @Nullable
        /* JADX INFO: renamed from: component22, reason: from getter */
        public final String getETicketDescriptionMobile() {
            return this.eTicketDescriptionMobile;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPickupArea() {
            return this.pickupArea;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSalesType() {
            return this.salesType;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getLeadTime() {
            return this.leadTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final PricingDto getPricing() {
            return this.pricing;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getDeliveryMethodDescription() {
            return this.deliveryMethodDescription;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getDeliveryItemDescription() {
            return this.deliveryItemDescription;
        }

        @NotNull
        public final DeliveryOptionDto copy(@NotNull HashMap<String, LinkDto> links, @NotNull String id, @NotNull String pickupArea, @NotNull String salesType, int leadTime, @NotNull PricingDto pricing, @NotNull String deliveryMethodDescription, @NotNull String name, @NotNull String deliveryItemDescription, @Nullable String deliveryItemDescriptionBOLT, @NotNull String deliveryShippingDescription, @Nullable String deliveryShippingDescriptionBOLT, @Nullable String deliveryMethodDescriptionMobile, @NotNull String deliveryMethodDescriptionMobileHeader, @NotNull String deliveryMethodDescriptionMobileBody, @Nullable String deliveryMethodDescriptionMobileHeaderAP, @Nullable String deliveryMethodDescriptionMobileBodyAP, @Nullable String deliveryMethodDescriptionBOLT, @Nullable String mobileDisclaimer, @Nullable String mobileDisclaimerFinePrint, boolean dtg, @Nullable String eTicketDescriptionMobile) {
            Intrinsics.checkNotNullParameter(links, "links");
            Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
            Intrinsics.checkNotNullParameter(pickupArea, "pickupArea");
            Intrinsics.checkNotNullParameter(salesType, "salesType");
            Intrinsics.checkNotNullParameter(pricing, "pricing");
            Intrinsics.checkNotNullParameter(deliveryMethodDescription, "deliveryMethodDescription");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(deliveryItemDescription, "deliveryItemDescription");
            Intrinsics.checkNotNullParameter(deliveryShippingDescription, "deliveryShippingDescription");
            Intrinsics.checkNotNullParameter(deliveryMethodDescriptionMobileHeader, "deliveryMethodDescriptionMobileHeader");
            Intrinsics.checkNotNullParameter(deliveryMethodDescriptionMobileBody, "deliveryMethodDescriptionMobileBody");
            return new DeliveryOptionDto(links, id, pickupArea, salesType, leadTime, pricing, deliveryMethodDescription, name, deliveryItemDescription, deliveryItemDescriptionBOLT, deliveryShippingDescription, deliveryShippingDescriptionBOLT, deliveryMethodDescriptionMobile, deliveryMethodDescriptionMobileHeader, deliveryMethodDescriptionMobileBody, deliveryMethodDescriptionMobileHeaderAP, deliveryMethodDescriptionMobileBodyAP, deliveryMethodDescriptionBOLT, mobileDisclaimer, mobileDisclaimerFinePrint, dtg, eTicketDescriptionMobile);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeliveryOptionDto)) {
                return false;
            }
            DeliveryOptionDto deliveryOptionDto = (DeliveryOptionDto) other;
            return Intrinsics.areEqual(this.links, deliveryOptionDto.links) && Intrinsics.areEqual(this.id, deliveryOptionDto.id) && Intrinsics.areEqual(this.pickupArea, deliveryOptionDto.pickupArea) && Intrinsics.areEqual(this.salesType, deliveryOptionDto.salesType) && this.leadTime == deliveryOptionDto.leadTime && Intrinsics.areEqual(this.pricing, deliveryOptionDto.pricing) && Intrinsics.areEqual(this.deliveryMethodDescription, deliveryOptionDto.deliveryMethodDescription) && Intrinsics.areEqual(this.name, deliveryOptionDto.name) && Intrinsics.areEqual(this.deliveryItemDescription, deliveryOptionDto.deliveryItemDescription) && Intrinsics.areEqual(this.deliveryItemDescriptionBOLT, deliveryOptionDto.deliveryItemDescriptionBOLT) && Intrinsics.areEqual(this.deliveryShippingDescription, deliveryOptionDto.deliveryShippingDescription) && Intrinsics.areEqual(this.deliveryShippingDescriptionBOLT, deliveryOptionDto.deliveryShippingDescriptionBOLT) && Intrinsics.areEqual(this.deliveryMethodDescriptionMobile, deliveryOptionDto.deliveryMethodDescriptionMobile) && Intrinsics.areEqual(this.deliveryMethodDescriptionMobileHeader, deliveryOptionDto.deliveryMethodDescriptionMobileHeader) && Intrinsics.areEqual(this.deliveryMethodDescriptionMobileBody, deliveryOptionDto.deliveryMethodDescriptionMobileBody) && Intrinsics.areEqual(this.deliveryMethodDescriptionMobileHeaderAP, deliveryOptionDto.deliveryMethodDescriptionMobileHeaderAP) && Intrinsics.areEqual(this.deliveryMethodDescriptionMobileBodyAP, deliveryOptionDto.deliveryMethodDescriptionMobileBodyAP) && Intrinsics.areEqual(this.deliveryMethodDescriptionBOLT, deliveryOptionDto.deliveryMethodDescriptionBOLT) && Intrinsics.areEqual(this.mobileDisclaimer, deliveryOptionDto.mobileDisclaimer) && Intrinsics.areEqual(this.mobileDisclaimerFinePrint, deliveryOptionDto.mobileDisclaimerFinePrint) && this.dtg == deliveryOptionDto.dtg && Intrinsics.areEqual(this.eTicketDescriptionMobile, deliveryOptionDto.eTicketDescriptionMobile);
        }

        @NotNull
        public final String getDeliveryItemDescription() {
            return this.deliveryItemDescription;
        }

        @Nullable
        public final String getDeliveryItemDescriptionBOLT() {
            return this.deliveryItemDescriptionBOLT;
        }

        @NotNull
        public final String getDeliveryMethodDescription() {
            return this.deliveryMethodDescription;
        }

        @Nullable
        public final String getDeliveryMethodDescriptionBOLT() {
            return this.deliveryMethodDescriptionBOLT;
        }

        @Nullable
        public final String getDeliveryMethodDescriptionMobile() {
            return this.deliveryMethodDescriptionMobile;
        }

        @NotNull
        public final String getDeliveryMethodDescriptionMobileBody() {
            return this.deliveryMethodDescriptionMobileBody;
        }

        @Nullable
        public final String getDeliveryMethodDescriptionMobileBodyAP() {
            return this.deliveryMethodDescriptionMobileBodyAP;
        }

        @NotNull
        public final String getDeliveryMethodDescriptionMobileHeader() {
            return this.deliveryMethodDescriptionMobileHeader;
        }

        @Nullable
        public final String getDeliveryMethodDescriptionMobileHeaderAP() {
            return this.deliveryMethodDescriptionMobileHeaderAP;
        }

        @NotNull
        public final String getDeliveryShippingDescription() {
            return this.deliveryShippingDescription;
        }

        @Nullable
        public final String getDeliveryShippingDescriptionBOLT() {
            return this.deliveryShippingDescriptionBOLT;
        }

        public final boolean getDtg() {
            return this.dtg;
        }

        @Nullable
        public final String getETicketDescriptionMobile() {
            return this.eTicketDescriptionMobile;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public final int getLeadTime() {
            return this.leadTime;
        }

        @NotNull
        public final HashMap<String, LinkDto> getLinks() {
            return this.links;
        }

        @Nullable
        public final String getMobileDisclaimer() {
            return this.mobileDisclaimer;
        }

        @Nullable
        public final String getMobileDisclaimerFinePrint() {
            return this.mobileDisclaimerFinePrint;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getPickupArea() {
            return this.pickupArea;
        }

        @NotNull
        public final PricingDto getPricing() {
            return this.pricing;
        }

        @NotNull
        public final String getSalesType() {
            return this.salesType;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.links.hashCode() * 31) + this.id.hashCode()) * 31) + this.pickupArea.hashCode()) * 31) + this.salesType.hashCode()) * 31) + Integer.hashCode(this.leadTime)) * 31) + this.pricing.hashCode()) * 31) + this.deliveryMethodDescription.hashCode()) * 31) + this.name.hashCode()) * 31) + this.deliveryItemDescription.hashCode()) * 31;
            String str = this.deliveryItemDescriptionBOLT;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.deliveryShippingDescription.hashCode()) * 31;
            String str2 = this.deliveryShippingDescriptionBOLT;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.deliveryMethodDescriptionMobile;
            int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.deliveryMethodDescriptionMobileHeader.hashCode()) * 31) + this.deliveryMethodDescriptionMobileBody.hashCode()) * 31;
            String str4 = this.deliveryMethodDescriptionMobileHeaderAP;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.deliveryMethodDescriptionMobileBodyAP;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.deliveryMethodDescriptionBOLT;
            int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.mobileDisclaimer;
            int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.mobileDisclaimerFinePrint;
            int iHashCode9 = (((iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31) + Boolean.hashCode(this.dtg)) * 31;
            String str9 = this.eTicketDescriptionMobile;
            return iHashCode9 + (str9 != null ? str9.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DeliveryOptionDto(links=" + this.links + ", id=" + this.id + ", pickupArea=" + this.pickupArea + ", salesType=" + this.salesType + ", leadTime=" + this.leadTime + ", pricing=" + this.pricing + ", deliveryMethodDescription=" + this.deliveryMethodDescription + ", name=" + this.name + ", deliveryItemDescription=" + this.deliveryItemDescription + ", deliveryItemDescriptionBOLT=" + this.deliveryItemDescriptionBOLT + ", deliveryShippingDescription=" + this.deliveryShippingDescription + ", deliveryShippingDescriptionBOLT=" + this.deliveryShippingDescriptionBOLT + ", deliveryMethodDescriptionMobile=" + this.deliveryMethodDescriptionMobile + ", deliveryMethodDescriptionMobileHeader=" + this.deliveryMethodDescriptionMobileHeader + ", deliveryMethodDescriptionMobileBody=" + this.deliveryMethodDescriptionMobileBody + ", deliveryMethodDescriptionMobileHeaderAP=" + this.deliveryMethodDescriptionMobileHeaderAP + ", deliveryMethodDescriptionMobileBodyAP=" + this.deliveryMethodDescriptionMobileBodyAP + ", deliveryMethodDescriptionBOLT=" + this.deliveryMethodDescriptionBOLT + ", mobileDisclaimer=" + this.mobileDisclaimer + ", mobileDisclaimerFinePrint=" + this.mobileDisclaimerFinePrint + ", dtg=" + this.dtg + ", eTicketDescriptionMobile=" + this.eTicketDescriptionMobile + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$DiningPlanInformationDto;", "", "diningPlanEligible", "", "includeFullInfo", "usingDiningPlan", "<init>", "(ZZZ)V", "getDiningPlanEligible", "()Z", "getIncludeFullInfo", "getUsingDiningPlan", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DiningPlanInformationDto {
        private final boolean diningPlanEligible;
        private final boolean includeFullInfo;
        private final boolean usingDiningPlan;

        public DiningPlanInformationDto(boolean z, boolean z2, boolean z3) {
            this.diningPlanEligible = z;
            this.includeFullInfo = z2;
            this.usingDiningPlan = z3;
        }

        public static /* synthetic */ DiningPlanInformationDto copy$default(DiningPlanInformationDto diningPlanInformationDto, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = diningPlanInformationDto.diningPlanEligible;
            }
            if ((i & 2) != 0) {
                z2 = diningPlanInformationDto.includeFullInfo;
            }
            if ((i & 4) != 0) {
                z3 = diningPlanInformationDto.usingDiningPlan;
            }
            return diningPlanInformationDto.copy(z, z2, z3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getDiningPlanEligible() {
            return this.diningPlanEligible;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIncludeFullInfo() {
            return this.includeFullInfo;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getUsingDiningPlan() {
            return this.usingDiningPlan;
        }

        @NotNull
        public final DiningPlanInformationDto copy(boolean diningPlanEligible, boolean includeFullInfo, boolean usingDiningPlan) {
            return new DiningPlanInformationDto(diningPlanEligible, includeFullInfo, usingDiningPlan);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DiningPlanInformationDto)) {
                return false;
            }
            DiningPlanInformationDto diningPlanInformationDto = (DiningPlanInformationDto) other;
            return this.diningPlanEligible == diningPlanInformationDto.diningPlanEligible && this.includeFullInfo == diningPlanInformationDto.includeFullInfo && this.usingDiningPlan == diningPlanInformationDto.usingDiningPlan;
        }

        public final boolean getDiningPlanEligible() {
            return this.diningPlanEligible;
        }

        public final boolean getIncludeFullInfo() {
            return this.includeFullInfo;
        }

        public final boolean getUsingDiningPlan() {
            return this.usingDiningPlan;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.diningPlanEligible) * 31) + Boolean.hashCode(this.includeFullInfo)) * 31) + Boolean.hashCode(this.usingDiningPlan);
        }

        @NotNull
        public String toString() {
            return "DiningPlanInformationDto(diningPlanEligible=" + this.diningPlanEligible + ", includeFullInfo=" + this.includeFullInfo + ", usingDiningPlan=" + this.usingDiningPlan + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001:\u0001*B_\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0004HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003Jo\u0010%\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\rHÖ\u0001J\t\u0010)\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015¨\u0006+"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$GuestDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", "participantId", "primary", "", "name", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$GuestDto$NameDto;", "age", "", "guid", CheckoutConstants.SWID, "<init>", "(Ljava/util/HashMap;Ljava/lang/String;ZLcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$GuestDto$NameDto;ILjava/lang/String;Ljava/lang/String;)V", "getLinks", "()Ljava/util/HashMap;", "getParticipantId", "()Ljava/lang/String;", "getPrimary", "()Z", "getName", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$GuestDto$NameDto;", "getAge", "()I", "getGuid", "getSwid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "NameDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GuestDto {
        private final int age;

        @Nullable
        private final String guid;

        @NotNull
        private final HashMap<String, LinkDto> links;

        @NotNull
        private final NameDto name;

        @NotNull
        private final String participantId;
        private final boolean primary;

        @Nullable
        private final String swid;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$GuestDto$NameDto;", "", "prefix", "", "firstName", "lastName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPrefix", "()Ljava/lang/String;", "getFirstName", "getLastName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NameDto {

            @Nullable
            private final String firstName;

            @Nullable
            private final String lastName;

            @Nullable
            private final String prefix;

            public NameDto(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                this.prefix = str;
                this.firstName = str2;
                this.lastName = str3;
            }

            public static /* synthetic */ NameDto copy$default(NameDto nameDto, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = nameDto.prefix;
                }
                if ((i & 2) != 0) {
                    str2 = nameDto.firstName;
                }
                if ((i & 4) != 0) {
                    str3 = nameDto.lastName;
                }
                return nameDto.copy(str, str2, str3);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPrefix() {
                return this.prefix;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getFirstName() {
                return this.firstName;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getLastName() {
                return this.lastName;
            }

            @NotNull
            public final NameDto copy(@Nullable String prefix, @Nullable String firstName, @Nullable String lastName) {
                return new NameDto(prefix, firstName, lastName);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NameDto)) {
                    return false;
                }
                NameDto nameDto = (NameDto) other;
                return Intrinsics.areEqual(this.prefix, nameDto.prefix) && Intrinsics.areEqual(this.firstName, nameDto.firstName) && Intrinsics.areEqual(this.lastName, nameDto.lastName);
            }

            @Nullable
            public final String getFirstName() {
                return this.firstName;
            }

            @Nullable
            public final String getLastName() {
                return this.lastName;
            }

            @Nullable
            public final String getPrefix() {
                return this.prefix;
            }

            public int hashCode() {
                String str = this.prefix;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.firstName;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.lastName;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "NameDto(prefix=" + this.prefix + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ")";
            }
        }

        public GuestDto(@NotNull HashMap<String, LinkDto> map, @NotNull String str, boolean z, @NotNull NameDto nameDto, int i, @Nullable String str2, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(map, "links");
            Intrinsics.checkNotNullParameter(str, "participantId");
            Intrinsics.checkNotNullParameter(nameDto, "name");
            this.links = map;
            this.participantId = str;
            this.primary = z;
            this.name = nameDto;
            this.age = i;
            this.guid = str2;
            this.swid = str3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GuestDto copy$default(GuestDto guestDto, HashMap map, String str, boolean z, NameDto nameDto, int i, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                map = guestDto.links;
            }
            if ((i2 & 2) != 0) {
                str = guestDto.participantId;
            }
            if ((i2 & 4) != 0) {
                z = guestDto.primary;
            }
            if ((i2 & 8) != 0) {
                nameDto = guestDto.name;
            }
            if ((i2 & 16) != 0) {
                i = guestDto.age;
            }
            if ((i2 & 32) != 0) {
                str2 = guestDto.guid;
            }
            if ((i2 & 64) != 0) {
                str3 = guestDto.swid;
            }
            String str4 = str2;
            String str5 = str3;
            int i3 = i;
            boolean z2 = z;
            return guestDto.copy(map, str, z2, nameDto, i3, str4, str5);
        }

        @NotNull
        public final HashMap<String, LinkDto> component1() {
            return this.links;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getParticipantId() {
            return this.participantId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getPrimary() {
            return this.primary;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final NameDto getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getAge() {
            return this.age;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getGuid() {
            return this.guid;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getSwid() {
            return this.swid;
        }

        @NotNull
        public final GuestDto copy(@NotNull HashMap<String, LinkDto> links, @NotNull String participantId, boolean primary, @NotNull NameDto name, int age, @Nullable String guid, @Nullable String swid) {
            Intrinsics.checkNotNullParameter(links, "links");
            Intrinsics.checkNotNullParameter(participantId, "participantId");
            Intrinsics.checkNotNullParameter(name, "name");
            return new GuestDto(links, participantId, primary, name, age, guid, swid);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GuestDto)) {
                return false;
            }
            GuestDto guestDto = (GuestDto) other;
            return Intrinsics.areEqual(this.links, guestDto.links) && Intrinsics.areEqual(this.participantId, guestDto.participantId) && this.primary == guestDto.primary && Intrinsics.areEqual(this.name, guestDto.name) && this.age == guestDto.age && Intrinsics.areEqual(this.guid, guestDto.guid) && Intrinsics.areEqual(this.swid, guestDto.swid);
        }

        public final int getAge() {
            return this.age;
        }

        @Nullable
        public final String getGuid() {
            return this.guid;
        }

        @NotNull
        public final HashMap<String, LinkDto> getLinks() {
            return this.links;
        }

        @NotNull
        public final NameDto getName() {
            return this.name;
        }

        @NotNull
        public final String getParticipantId() {
            return this.participantId;
        }

        public final boolean getPrimary() {
            return this.primary;
        }

        @Nullable
        public final String getSwid() {
            return this.swid;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.links.hashCode() * 31) + this.participantId.hashCode()) * 31) + Boolean.hashCode(this.primary)) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.age)) * 31;
            String str = this.guid;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.swid;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GuestDto(links=" + this.links + ", participantId=" + this.participantId + ", primary=" + this.primary + ", name=" + this.name + ", age=" + this.age + ", guid=" + this.guid + ", swid=" + this.swid + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u000201BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u000fHÆ\u0003Jm\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010+\u001a\u00020\u000f2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00062"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$GuestProfileDto;", "", CheckoutConstants.SWID, "", "atsLinkId", "xid", "dateOfBirth", "name", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$GuestProfileDto$NameDto;", "sfProfileLink", "accountCreationDate", "shippingAddress", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$GuestProfileDto$ShippingAddressDto;", "shippingPhone", "ngeeligible", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$GuestProfileDto$NameDto;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$GuestProfileDto$ShippingAddressDto;Ljava/lang/String;Z)V", "getSwid", "()Ljava/lang/String;", "getAtsLinkId", "getXid", "getDateOfBirth", "getName", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$GuestProfileDto$NameDto;", "getSfProfileLink", "getAccountCreationDate", "getShippingAddress", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$GuestProfileDto$ShippingAddressDto;", "getShippingPhone", "getNgeeligible", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "NameDto", "ShippingAddressDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GuestProfileDto {

        @NotNull
        private final String accountCreationDate;

        @NotNull
        private final String atsLinkId;

        @NotNull
        private final String dateOfBirth;

        @NotNull
        private final NameDto name;
        private final boolean ngeeligible;

        @NotNull
        private final String sfProfileLink;

        @NotNull
        private final ShippingAddressDto shippingAddress;

        @NotNull
        private final String shippingPhone;

        @NotNull
        private final String swid;

        @NotNull
        private final String xid;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$GuestProfileDto$NameDto;", "", "prefix", "", "firstName", "lastName", "fullName", "nullOrEmpty", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getPrefix", "()Ljava/lang/String;", "getFirstName", "getLastName", "getFullName", "getNullOrEmpty", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NameDto {

            @NotNull
            private final String firstName;

            @NotNull
            private final String fullName;

            @NotNull
            private final String lastName;
            private final boolean nullOrEmpty;

            @NotNull
            private final String prefix;

            public NameDto(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z) {
                Intrinsics.checkNotNullParameter(str, "prefix");
                Intrinsics.checkNotNullParameter(str2, "firstName");
                Intrinsics.checkNotNullParameter(str3, "lastName");
                Intrinsics.checkNotNullParameter(str4, "fullName");
                this.prefix = str;
                this.firstName = str2;
                this.lastName = str3;
                this.fullName = str4;
                this.nullOrEmpty = z;
            }

            public static /* synthetic */ NameDto copy$default(NameDto nameDto, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = nameDto.prefix;
                }
                if ((i & 2) != 0) {
                    str2 = nameDto.firstName;
                }
                if ((i & 4) != 0) {
                    str3 = nameDto.lastName;
                }
                if ((i & 8) != 0) {
                    str4 = nameDto.fullName;
                }
                if ((i & 16) != 0) {
                    z = nameDto.nullOrEmpty;
                }
                boolean z2 = z;
                String str5 = str3;
                return nameDto.copy(str, str2, str5, str4, z2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPrefix() {
                return this.prefix;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getFirstName() {
                return this.firstName;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getLastName() {
                return this.lastName;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getFullName() {
                return this.fullName;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final boolean getNullOrEmpty() {
                return this.nullOrEmpty;
            }

            @NotNull
            public final NameDto copy(@NotNull String prefix, @NotNull String firstName, @NotNull String lastName, @NotNull String fullName, boolean nullOrEmpty) {
                Intrinsics.checkNotNullParameter(prefix, "prefix");
                Intrinsics.checkNotNullParameter(firstName, "firstName");
                Intrinsics.checkNotNullParameter(lastName, "lastName");
                Intrinsics.checkNotNullParameter(fullName, "fullName");
                return new NameDto(prefix, firstName, lastName, fullName, nullOrEmpty);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NameDto)) {
                    return false;
                }
                NameDto nameDto = (NameDto) other;
                return Intrinsics.areEqual(this.prefix, nameDto.prefix) && Intrinsics.areEqual(this.firstName, nameDto.firstName) && Intrinsics.areEqual(this.lastName, nameDto.lastName) && Intrinsics.areEqual(this.fullName, nameDto.fullName) && this.nullOrEmpty == nameDto.nullOrEmpty;
            }

            @NotNull
            public final String getFirstName() {
                return this.firstName;
            }

            @NotNull
            public final String getFullName() {
                return this.fullName;
            }

            @NotNull
            public final String getLastName() {
                return this.lastName;
            }

            public final boolean getNullOrEmpty() {
                return this.nullOrEmpty;
            }

            @NotNull
            public final String getPrefix() {
                return this.prefix;
            }

            public int hashCode() {
                return (((((((this.prefix.hashCode() * 31) + this.firstName.hashCode()) * 31) + this.lastName.hashCode()) * 31) + this.fullName.hashCode()) * 31) + Boolean.hashCode(this.nullOrEmpty);
            }

            @NotNull
            public String toString() {
                return "NameDto(prefix=" + this.prefix + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", fullName=" + this.fullName + ", nullOrEmpty=" + this.nullOrEmpty + ")";
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003JY\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006&"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$GuestProfileDto$ShippingAddressDto;", "", "readOnly", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "line1", "city", "stateOrProvince", "postalCode", "country", "nullOrEmpty", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getReadOnly", "()Z", "getType", "()Ljava/lang/String;", "getLine1", "getCity", "getStateOrProvince", "getPostalCode", "getCountry", "getNullOrEmpty", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ShippingAddressDto {

            @NotNull
            private final String city;

            @NotNull
            private final String country;

            @NotNull
            private final String line1;
            private final boolean nullOrEmpty;

            @NotNull
            private final String postalCode;
            private final boolean readOnly;

            @NotNull
            private final String stateOrProvince;

            @NotNull
            private final String type;

            public ShippingAddressDto(boolean z, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, boolean z2) {
                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                Intrinsics.checkNotNullParameter(str2, "line1");
                Intrinsics.checkNotNullParameter(str3, "city");
                Intrinsics.checkNotNullParameter(str4, "stateOrProvince");
                Intrinsics.checkNotNullParameter(str5, "postalCode");
                Intrinsics.checkNotNullParameter(str6, "country");
                this.readOnly = z;
                this.type = str;
                this.line1 = str2;
                this.city = str3;
                this.stateOrProvince = str4;
                this.postalCode = str5;
                this.country = str6;
                this.nullOrEmpty = z2;
            }

            public static /* synthetic */ ShippingAddressDto copy$default(ShippingAddressDto shippingAddressDto, boolean z, String str, String str2, String str3, String str4, String str5, String str6, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = shippingAddressDto.readOnly;
                }
                if ((i & 2) != 0) {
                    str = shippingAddressDto.type;
                }
                if ((i & 4) != 0) {
                    str2 = shippingAddressDto.line1;
                }
                if ((i & 8) != 0) {
                    str3 = shippingAddressDto.city;
                }
                if ((i & 16) != 0) {
                    str4 = shippingAddressDto.stateOrProvince;
                }
                if ((i & 32) != 0) {
                    str5 = shippingAddressDto.postalCode;
                }
                if ((i & 64) != 0) {
                    str6 = shippingAddressDto.country;
                }
                if ((i & 128) != 0) {
                    z2 = shippingAddressDto.nullOrEmpty;
                }
                String str7 = str6;
                boolean z3 = z2;
                String str8 = str4;
                String str9 = str5;
                return shippingAddressDto.copy(z, str, str2, str3, str8, str9, str7, z3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getReadOnly() {
                return this.readOnly;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getType() {
                return this.type;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getLine1() {
                return this.line1;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getCity() {
                return this.city;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getStateOrProvince() {
                return this.stateOrProvince;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getPostalCode() {
                return this.postalCode;
            }

            @NotNull
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final String getCountry() {
                return this.country;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final boolean getNullOrEmpty() {
                return this.nullOrEmpty;
            }

            @NotNull
            public final ShippingAddressDto copy(boolean readOnly, @NotNull String type, @NotNull String line1, @NotNull String city, @NotNull String stateOrProvince, @NotNull String postalCode, @NotNull String country, boolean nullOrEmpty) {
                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                Intrinsics.checkNotNullParameter(line1, "line1");
                Intrinsics.checkNotNullParameter(city, "city");
                Intrinsics.checkNotNullParameter(stateOrProvince, "stateOrProvince");
                Intrinsics.checkNotNullParameter(postalCode, "postalCode");
                Intrinsics.checkNotNullParameter(country, "country");
                return new ShippingAddressDto(readOnly, type, line1, city, stateOrProvince, postalCode, country, nullOrEmpty);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ShippingAddressDto)) {
                    return false;
                }
                ShippingAddressDto shippingAddressDto = (ShippingAddressDto) other;
                return this.readOnly == shippingAddressDto.readOnly && Intrinsics.areEqual(this.type, shippingAddressDto.type) && Intrinsics.areEqual(this.line1, shippingAddressDto.line1) && Intrinsics.areEqual(this.city, shippingAddressDto.city) && Intrinsics.areEqual(this.stateOrProvince, shippingAddressDto.stateOrProvince) && Intrinsics.areEqual(this.postalCode, shippingAddressDto.postalCode) && Intrinsics.areEqual(this.country, shippingAddressDto.country) && this.nullOrEmpty == shippingAddressDto.nullOrEmpty;
            }

            @NotNull
            public final String getCity() {
                return this.city;
            }

            @NotNull
            public final String getCountry() {
                return this.country;
            }

            @NotNull
            public final String getLine1() {
                return this.line1;
            }

            public final boolean getNullOrEmpty() {
                return this.nullOrEmpty;
            }

            @NotNull
            public final String getPostalCode() {
                return this.postalCode;
            }

            public final boolean getReadOnly() {
                return this.readOnly;
            }

            @NotNull
            public final String getStateOrProvince() {
                return this.stateOrProvince;
            }

            @NotNull
            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                return (((((((((((((Boolean.hashCode(this.readOnly) * 31) + this.type.hashCode()) * 31) + this.line1.hashCode()) * 31) + this.city.hashCode()) * 31) + this.stateOrProvince.hashCode()) * 31) + this.postalCode.hashCode()) * 31) + this.country.hashCode()) * 31) + Boolean.hashCode(this.nullOrEmpty);
            }

            @NotNull
            public String toString() {
                return "ShippingAddressDto(readOnly=" + this.readOnly + ", type=" + this.type + ", line1=" + this.line1 + ", city=" + this.city + ", stateOrProvince=" + this.stateOrProvince + ", postalCode=" + this.postalCode + ", country=" + this.country + ", nullOrEmpty=" + this.nullOrEmpty + ")";
            }
        }

        public GuestProfileDto(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull NameDto nameDto, @NotNull String str5, @NotNull String str6, @NotNull ShippingAddressDto shippingAddressDto, @NotNull String str7, boolean z) {
            Intrinsics.checkNotNullParameter(str, CheckoutConstants.SWID);
            Intrinsics.checkNotNullParameter(str2, "atsLinkId");
            Intrinsics.checkNotNullParameter(str3, "xid");
            Intrinsics.checkNotNullParameter(str4, "dateOfBirth");
            Intrinsics.checkNotNullParameter(nameDto, "name");
            Intrinsics.checkNotNullParameter(str5, "sfProfileLink");
            Intrinsics.checkNotNullParameter(str6, "accountCreationDate");
            Intrinsics.checkNotNullParameter(shippingAddressDto, "shippingAddress");
            Intrinsics.checkNotNullParameter(str7, "shippingPhone");
            this.swid = str;
            this.atsLinkId = str2;
            this.xid = str3;
            this.dateOfBirth = str4;
            this.name = nameDto;
            this.sfProfileLink = str5;
            this.accountCreationDate = str6;
            this.shippingAddress = shippingAddressDto;
            this.shippingPhone = str7;
            this.ngeeligible = z;
        }

        public static /* synthetic */ GuestProfileDto copy$default(GuestProfileDto guestProfileDto, String str, String str2, String str3, String str4, NameDto nameDto, String str5, String str6, ShippingAddressDto shippingAddressDto, String str7, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = guestProfileDto.swid;
            }
            if ((i & 2) != 0) {
                str2 = guestProfileDto.atsLinkId;
            }
            if ((i & 4) != 0) {
                str3 = guestProfileDto.xid;
            }
            if ((i & 8) != 0) {
                str4 = guestProfileDto.dateOfBirth;
            }
            if ((i & 16) != 0) {
                nameDto = guestProfileDto.name;
            }
            if ((i & 32) != 0) {
                str5 = guestProfileDto.sfProfileLink;
            }
            if ((i & 64) != 0) {
                str6 = guestProfileDto.accountCreationDate;
            }
            if ((i & 128) != 0) {
                shippingAddressDto = guestProfileDto.shippingAddress;
            }
            if ((i & 256) != 0) {
                str7 = guestProfileDto.shippingPhone;
            }
            if ((i & 512) != 0) {
                z = guestProfileDto.ngeeligible;
            }
            String str8 = str7;
            boolean z2 = z;
            String str9 = str6;
            ShippingAddressDto shippingAddressDto2 = shippingAddressDto;
            NameDto nameDto2 = nameDto;
            String str10 = str5;
            return guestProfileDto.copy(str, str2, str3, str4, nameDto2, str10, str9, shippingAddressDto2, str8, z2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSwid() {
            return this.swid;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getNgeeligible() {
            return this.ngeeligible;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAtsLinkId() {
            return this.atsLinkId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getXid() {
            return this.xid;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDateOfBirth() {
            return this.dateOfBirth;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final NameDto getName() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getSfProfileLink() {
            return this.sfProfileLink;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getAccountCreationDate() {
            return this.accountCreationDate;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final ShippingAddressDto getShippingAddress() {
            return this.shippingAddress;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getShippingPhone() {
            return this.shippingPhone;
        }

        @NotNull
        public final GuestProfileDto copy(@NotNull String swid, @NotNull String atsLinkId, @NotNull String xid, @NotNull String dateOfBirth, @NotNull NameDto name, @NotNull String sfProfileLink, @NotNull String accountCreationDate, @NotNull ShippingAddressDto shippingAddress, @NotNull String shippingPhone, boolean ngeeligible) {
            Intrinsics.checkNotNullParameter(swid, CheckoutConstants.SWID);
            Intrinsics.checkNotNullParameter(atsLinkId, "atsLinkId");
            Intrinsics.checkNotNullParameter(xid, "xid");
            Intrinsics.checkNotNullParameter(dateOfBirth, "dateOfBirth");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(sfProfileLink, "sfProfileLink");
            Intrinsics.checkNotNullParameter(accountCreationDate, "accountCreationDate");
            Intrinsics.checkNotNullParameter(shippingAddress, "shippingAddress");
            Intrinsics.checkNotNullParameter(shippingPhone, "shippingPhone");
            return new GuestProfileDto(swid, atsLinkId, xid, dateOfBirth, name, sfProfileLink, accountCreationDate, shippingAddress, shippingPhone, ngeeligible);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GuestProfileDto)) {
                return false;
            }
            GuestProfileDto guestProfileDto = (GuestProfileDto) other;
            return Intrinsics.areEqual(this.swid, guestProfileDto.swid) && Intrinsics.areEqual(this.atsLinkId, guestProfileDto.atsLinkId) && Intrinsics.areEqual(this.xid, guestProfileDto.xid) && Intrinsics.areEqual(this.dateOfBirth, guestProfileDto.dateOfBirth) && Intrinsics.areEqual(this.name, guestProfileDto.name) && Intrinsics.areEqual(this.sfProfileLink, guestProfileDto.sfProfileLink) && Intrinsics.areEqual(this.accountCreationDate, guestProfileDto.accountCreationDate) && Intrinsics.areEqual(this.shippingAddress, guestProfileDto.shippingAddress) && Intrinsics.areEqual(this.shippingPhone, guestProfileDto.shippingPhone) && this.ngeeligible == guestProfileDto.ngeeligible;
        }

        @NotNull
        public final String getAccountCreationDate() {
            return this.accountCreationDate;
        }

        @NotNull
        public final String getAtsLinkId() {
            return this.atsLinkId;
        }

        @NotNull
        public final String getDateOfBirth() {
            return this.dateOfBirth;
        }

        @NotNull
        public final NameDto getName() {
            return this.name;
        }

        public final boolean getNgeeligible() {
            return this.ngeeligible;
        }

        @NotNull
        public final String getSfProfileLink() {
            return this.sfProfileLink;
        }

        @NotNull
        public final ShippingAddressDto getShippingAddress() {
            return this.shippingAddress;
        }

        @NotNull
        public final String getShippingPhone() {
            return this.shippingPhone;
        }

        @NotNull
        public final String getSwid() {
            return this.swid;
        }

        @NotNull
        public final String getXid() {
            return this.xid;
        }

        public int hashCode() {
            return (((((((((((((((((this.swid.hashCode() * 31) + this.atsLinkId.hashCode()) * 31) + this.xid.hashCode()) * 31) + this.dateOfBirth.hashCode()) * 31) + this.name.hashCode()) * 31) + this.sfProfileLink.hashCode()) * 31) + this.accountCreationDate.hashCode()) * 31) + this.shippingAddress.hashCode()) * 31) + this.shippingPhone.hashCode()) * 31) + Boolean.hashCode(this.ngeeligible);
        }

        @NotNull
        public String toString() {
            return "GuestProfileDto(swid=" + this.swid + ", atsLinkId=" + this.atsLinkId + ", xid=" + this.xid + ", dateOfBirth=" + this.dateOfBirth + ", name=" + this.name + ", sfProfileLink=" + this.sfProfileLink + ", accountCreationDate=" + this.accountCreationDate + ", shippingAddress=" + this.shippingAddress + ", shippingPhone=" + this.shippingPhone + ", ngeeligible=" + this.ngeeligible + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto;", "", "title", "", "titleDescription", "actions", "", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getTitleDescription", "getActions", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ActionDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NextStepsDto {

        @NotNull
        private final List<ActionDto> actions;

        @NotNull
        private final String title;

        @NotNull
        private final String titleDescription;

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003()*B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010#\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto;", "", DineConstants.DEEP_LINK_PARAMETER_ID, "", "media", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$MediaDto;", "webLinks", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$WebLinksDto;", "descriptions", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$DescriptionsDto;", "showInEmail", "", DineCrashHelper.DINE_ERROR_LINK, "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$MediaDto;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$WebLinksDto;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$DescriptionsDto;ZLcom/disney/wdpro/bookingservices/dto/LinkDto;)V", "getId", "()Ljava/lang/String;", "getMedia", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$MediaDto;", "getWebLinks", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$WebLinksDto;", "getDescriptions", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$DescriptionsDto;", "getShowInEmail", "()Z", "getLink", "()Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "WebLinksDto", "MediaDto", "DescriptionsDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ActionDto {

            @NotNull
            private final DescriptionsDto descriptions;

            @NotNull
            private final String id;

            @NotNull
            private final LinkDto link;

            @NotNull
            private final MediaDto media;
            private final boolean showInEmail;

            @NotNull
            private final WebLinksDto webLinks;

            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$DescriptionsDto;", "", "shortDescription", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$DescriptionsDto$ShortDescriptionDto;", "<init>", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$DescriptionsDto$ShortDescriptionDto;)V", "getShortDescription", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$DescriptionsDto$ShortDescriptionDto;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ShortDescriptionDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class DescriptionsDto {

                @NotNull
                private final ShortDescriptionDto shortDescription;

                @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$DescriptionsDto$ShortDescriptionDto;", "", DineConstants.DEEP_LINK_PARAMETER_ID, "", "text", DineCrashHelper.DINE_RESERVATION_TYPE, "usageType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getText", "getType", "getUsageType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final /* data */ class ShortDescriptionDto {

                    @NotNull
                    private final String id;

                    @NotNull
                    private final String text;

                    @NotNull
                    private final String type;

                    @NotNull
                    private final String usageType;

                    public ShortDescriptionDto(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
                        Intrinsics.checkNotNullParameter(str, DineConstants.DEEP_LINK_PARAMETER_ID);
                        Intrinsics.checkNotNullParameter(str2, "text");
                        Intrinsics.checkNotNullParameter(str3, DineCrashHelper.DINE_RESERVATION_TYPE);
                        Intrinsics.checkNotNullParameter(str4, "usageType");
                        this.id = str;
                        this.text = str2;
                        this.type = str3;
                        this.usageType = str4;
                    }

                    public static /* synthetic */ ShortDescriptionDto copy$default(ShortDescriptionDto shortDescriptionDto, String str, String str2, String str3, String str4, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = shortDescriptionDto.id;
                        }
                        if ((i & 2) != 0) {
                            str2 = shortDescriptionDto.text;
                        }
                        if ((i & 4) != 0) {
                            str3 = shortDescriptionDto.type;
                        }
                        if ((i & 8) != 0) {
                            str4 = shortDescriptionDto.usageType;
                        }
                        return shortDescriptionDto.copy(str, str2, str3, str4);
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final String getId() {
                        return this.id;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component2, reason: from getter */
                    public final String getText() {
                        return this.text;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component3, reason: from getter */
                    public final String getType() {
                        return this.type;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component4, reason: from getter */
                    public final String getUsageType() {
                        return this.usageType;
                    }

                    @NotNull
                    public final ShortDescriptionDto copy(@NotNull String id, @NotNull String text, @NotNull String type, @NotNull String usageType) {
                        Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
                        Intrinsics.checkNotNullParameter(text, "text");
                        Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                        Intrinsics.checkNotNullParameter(usageType, "usageType");
                        return new ShortDescriptionDto(id, text, type, usageType);
                    }

                    public boolean equals(@Nullable Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof ShortDescriptionDto)) {
                            return false;
                        }
                        ShortDescriptionDto shortDescriptionDto = (ShortDescriptionDto) other;
                        return Intrinsics.areEqual(this.id, shortDescriptionDto.id) && Intrinsics.areEqual(this.text, shortDescriptionDto.text) && Intrinsics.areEqual(this.type, shortDescriptionDto.type) && Intrinsics.areEqual(this.usageType, shortDescriptionDto.usageType);
                    }

                    @NotNull
                    public final String getId() {
                        return this.id;
                    }

                    @NotNull
                    public final String getText() {
                        return this.text;
                    }

                    @NotNull
                    public final String getType() {
                        return this.type;
                    }

                    @NotNull
                    public final String getUsageType() {
                        return this.usageType;
                    }

                    public int hashCode() {
                        return (((((this.id.hashCode() * 31) + this.text.hashCode()) * 31) + this.type.hashCode()) * 31) + this.usageType.hashCode();
                    }

                    @NotNull
                    public String toString() {
                        return "ShortDescriptionDto(id=" + this.id + ", text=" + this.text + ", type=" + this.type + ", usageType=" + this.usageType + ")";
                    }
                }

                public DescriptionsDto(@NotNull ShortDescriptionDto shortDescriptionDto) {
                    Intrinsics.checkNotNullParameter(shortDescriptionDto, "shortDescription");
                    this.shortDescription = shortDescriptionDto;
                }

                public static /* synthetic */ DescriptionsDto copy$default(DescriptionsDto descriptionsDto, ShortDescriptionDto shortDescriptionDto, int i, Object obj) {
                    if ((i & 1) != 0) {
                        shortDescriptionDto = descriptionsDto.shortDescription;
                    }
                    return descriptionsDto.copy(shortDescriptionDto);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final ShortDescriptionDto getShortDescription() {
                    return this.shortDescription;
                }

                @NotNull
                public final DescriptionsDto copy(@NotNull ShortDescriptionDto shortDescription) {
                    Intrinsics.checkNotNullParameter(shortDescription, "shortDescription");
                    return new DescriptionsDto(shortDescription);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof DescriptionsDto) && Intrinsics.areEqual(this.shortDescription, ((DescriptionsDto) other).shortDescription);
                }

                @NotNull
                public final ShortDescriptionDto getShortDescription() {
                    return this.shortDescription;
                }

                public int hashCode() {
                    return this.shortDescription.hashCode();
                }

                @NotNull
                public String toString() {
                    return "DescriptionsDto(shortDescription=" + this.shortDescription + ")";
                }
            }

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$MediaDto;", "", "url", "", DineCrashHelper.DINE_RESERVATION_TYPE, "title", "transcodeTemplate", "alt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getType", "getTitle", "getTranscodeTemplate", "getAlt", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class MediaDto {

                @NotNull
                private final String alt;

                @NotNull
                private final String title;

                @NotNull
                private final String transcodeTemplate;

                @NotNull
                private final String type;

                @NotNull
                private final String url;

                public MediaDto(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
                    Intrinsics.checkNotNullParameter(str, "url");
                    Intrinsics.checkNotNullParameter(str2, DineCrashHelper.DINE_RESERVATION_TYPE);
                    Intrinsics.checkNotNullParameter(str3, "title");
                    Intrinsics.checkNotNullParameter(str4, "transcodeTemplate");
                    Intrinsics.checkNotNullParameter(str5, "alt");
                    this.url = str;
                    this.type = str2;
                    this.title = str3;
                    this.transcodeTemplate = str4;
                    this.alt = str5;
                }

                public static /* synthetic */ MediaDto copy$default(MediaDto mediaDto, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = mediaDto.url;
                    }
                    if ((i & 2) != 0) {
                        str2 = mediaDto.type;
                    }
                    if ((i & 4) != 0) {
                        str3 = mediaDto.title;
                    }
                    if ((i & 8) != 0) {
                        str4 = mediaDto.transcodeTemplate;
                    }
                    if ((i & 16) != 0) {
                        str5 = mediaDto.alt;
                    }
                    String str6 = str5;
                    String str7 = str3;
                    return mediaDto.copy(str, str2, str7, str4, str6);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getUrl() {
                    return this.url;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getType() {
                    return this.type;
                }

                @NotNull
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                @NotNull
                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getTranscodeTemplate() {
                    return this.transcodeTemplate;
                }

                @NotNull
                /* JADX INFO: renamed from: component5, reason: from getter */
                public final String getAlt() {
                    return this.alt;
                }

                @NotNull
                public final MediaDto copy(@NotNull String url, @NotNull String type, @NotNull String title, @NotNull String transcodeTemplate, @NotNull String alt) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(transcodeTemplate, "transcodeTemplate");
                    Intrinsics.checkNotNullParameter(alt, "alt");
                    return new MediaDto(url, type, title, transcodeTemplate, alt);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof MediaDto)) {
                        return false;
                    }
                    MediaDto mediaDto = (MediaDto) other;
                    return Intrinsics.areEqual(this.url, mediaDto.url) && Intrinsics.areEqual(this.type, mediaDto.type) && Intrinsics.areEqual(this.title, mediaDto.title) && Intrinsics.areEqual(this.transcodeTemplate, mediaDto.transcodeTemplate) && Intrinsics.areEqual(this.alt, mediaDto.alt);
                }

                @NotNull
                public final String getAlt() {
                    return this.alt;
                }

                @NotNull
                public final String getTitle() {
                    return this.title;
                }

                @NotNull
                public final String getTranscodeTemplate() {
                    return this.transcodeTemplate;
                }

                @NotNull
                public final String getType() {
                    return this.type;
                }

                @NotNull
                public final String getUrl() {
                    return this.url;
                }

                public int hashCode() {
                    return (((((((this.url.hashCode() * 31) + this.type.hashCode()) * 31) + this.title.hashCode()) * 31) + this.transcodeTemplate.hashCode()) * 31) + this.alt.hashCode();
                }

                @NotNull
                public String toString() {
                    return "MediaDto(url=" + this.url + ", type=" + this.type + ", title=" + this.title + ", transcodeTemplate=" + this.transcodeTemplate + ", alt=" + this.alt + ")";
                }
            }

            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$WebLinksDto;", "", "wdwDetail", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$WebLinksDto$WdwDetailDto;", "<init>", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$WebLinksDto$WdwDetailDto;)V", "getWdwDetail", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$WebLinksDto$WdwDetailDto;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "WdwDetailDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class WebLinksDto {

                @NotNull
                private final WdwDetailDto wdwDetail;

                @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$NextStepsDto$ActionDto$WebLinksDto$WdwDetailDto;", "", "href", "", "<init>", "(Ljava/lang/String;)V", "getHref", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final /* data */ class WdwDetailDto {

                    @NotNull
                    private final String href;

                    public WdwDetailDto(@NotNull String str) {
                        Intrinsics.checkNotNullParameter(str, "href");
                        this.href = str;
                    }

                    public static /* synthetic */ WdwDetailDto copy$default(WdwDetailDto wdwDetailDto, String str, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = wdwDetailDto.href;
                        }
                        return wdwDetailDto.copy(str);
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final String getHref() {
                        return this.href;
                    }

                    @NotNull
                    public final WdwDetailDto copy(@NotNull String href) {
                        Intrinsics.checkNotNullParameter(href, "href");
                        return new WdwDetailDto(href);
                    }

                    public boolean equals(@Nullable Object other) {
                        if (this == other) {
                            return true;
                        }
                        return (other instanceof WdwDetailDto) && Intrinsics.areEqual(this.href, ((WdwDetailDto) other).href);
                    }

                    @NotNull
                    public final String getHref() {
                        return this.href;
                    }

                    public int hashCode() {
                        return this.href.hashCode();
                    }

                    @NotNull
                    public String toString() {
                        return "WdwDetailDto(href=" + this.href + ")";
                    }
                }

                public WebLinksDto(@NotNull WdwDetailDto wdwDetailDto) {
                    Intrinsics.checkNotNullParameter(wdwDetailDto, "wdwDetail");
                    this.wdwDetail = wdwDetailDto;
                }

                public static /* synthetic */ WebLinksDto copy$default(WebLinksDto webLinksDto, WdwDetailDto wdwDetailDto, int i, Object obj) {
                    if ((i & 1) != 0) {
                        wdwDetailDto = webLinksDto.wdwDetail;
                    }
                    return webLinksDto.copy(wdwDetailDto);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final WdwDetailDto getWdwDetail() {
                    return this.wdwDetail;
                }

                @NotNull
                public final WebLinksDto copy(@NotNull WdwDetailDto wdwDetail) {
                    Intrinsics.checkNotNullParameter(wdwDetail, "wdwDetail");
                    return new WebLinksDto(wdwDetail);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof WebLinksDto) && Intrinsics.areEqual(this.wdwDetail, ((WebLinksDto) other).wdwDetail);
                }

                @NotNull
                public final WdwDetailDto getWdwDetail() {
                    return this.wdwDetail;
                }

                public int hashCode() {
                    return this.wdwDetail.hashCode();
                }

                @NotNull
                public String toString() {
                    return "WebLinksDto(wdwDetail=" + this.wdwDetail + ")";
                }
            }

            public ActionDto(@NotNull String str, @NotNull MediaDto mediaDto, @NotNull WebLinksDto webLinksDto, @NotNull DescriptionsDto descriptionsDto, boolean z, @NotNull LinkDto linkDto) {
                Intrinsics.checkNotNullParameter(str, DineConstants.DEEP_LINK_PARAMETER_ID);
                Intrinsics.checkNotNullParameter(mediaDto, "media");
                Intrinsics.checkNotNullParameter(webLinksDto, "webLinks");
                Intrinsics.checkNotNullParameter(descriptionsDto, "descriptions");
                Intrinsics.checkNotNullParameter(linkDto, DineCrashHelper.DINE_ERROR_LINK);
                this.id = str;
                this.media = mediaDto;
                this.webLinks = webLinksDto;
                this.descriptions = descriptionsDto;
                this.showInEmail = z;
                this.link = linkDto;
            }

            public static /* synthetic */ ActionDto copy$default(ActionDto actionDto, String str, MediaDto mediaDto, WebLinksDto webLinksDto, DescriptionsDto descriptionsDto, boolean z, LinkDto linkDto, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = actionDto.id;
                }
                if ((i & 2) != 0) {
                    mediaDto = actionDto.media;
                }
                if ((i & 4) != 0) {
                    webLinksDto = actionDto.webLinks;
                }
                if ((i & 8) != 0) {
                    descriptionsDto = actionDto.descriptions;
                }
                if ((i & 16) != 0) {
                    z = actionDto.showInEmail;
                }
                if ((i & 32) != 0) {
                    linkDto = actionDto.link;
                }
                boolean z2 = z;
                LinkDto linkDto2 = linkDto;
                return actionDto.copy(str, mediaDto, webLinksDto, descriptionsDto, z2, linkDto2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MediaDto getMedia() {
                return this.media;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final WebLinksDto getWebLinks() {
                return this.webLinks;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final DescriptionsDto getDescriptions() {
                return this.descriptions;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final boolean getShowInEmail() {
                return this.showInEmail;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final LinkDto getLink() {
                return this.link;
            }

            @NotNull
            public final ActionDto copy(@NotNull String id, @NotNull MediaDto media, @NotNull WebLinksDto webLinks, @NotNull DescriptionsDto descriptions, boolean showInEmail, @NotNull LinkDto link) {
                Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
                Intrinsics.checkNotNullParameter(media, "media");
                Intrinsics.checkNotNullParameter(webLinks, "webLinks");
                Intrinsics.checkNotNullParameter(descriptions, "descriptions");
                Intrinsics.checkNotNullParameter(link, DineCrashHelper.DINE_ERROR_LINK);
                return new ActionDto(id, media, webLinks, descriptions, showInEmail, link);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ActionDto)) {
                    return false;
                }
                ActionDto actionDto = (ActionDto) other;
                return Intrinsics.areEqual(this.id, actionDto.id) && Intrinsics.areEqual(this.media, actionDto.media) && Intrinsics.areEqual(this.webLinks, actionDto.webLinks) && Intrinsics.areEqual(this.descriptions, actionDto.descriptions) && this.showInEmail == actionDto.showInEmail && Intrinsics.areEqual(this.link, actionDto.link);
            }

            @NotNull
            public final DescriptionsDto getDescriptions() {
                return this.descriptions;
            }

            @NotNull
            public final String getId() {
                return this.id;
            }

            @NotNull
            public final LinkDto getLink() {
                return this.link;
            }

            @NotNull
            public final MediaDto getMedia() {
                return this.media;
            }

            public final boolean getShowInEmail() {
                return this.showInEmail;
            }

            @NotNull
            public final WebLinksDto getWebLinks() {
                return this.webLinks;
            }

            public int hashCode() {
                return (((((((((this.id.hashCode() * 31) + this.media.hashCode()) * 31) + this.webLinks.hashCode()) * 31) + this.descriptions.hashCode()) * 31) + Boolean.hashCode(this.showInEmail)) * 31) + this.link.hashCode();
            }

            @NotNull
            public String toString() {
                return "ActionDto(id=" + this.id + ", media=" + this.media + ", webLinks=" + this.webLinks + ", descriptions=" + this.descriptions + ", showInEmail=" + this.showInEmail + ", link=" + this.link + ")";
            }
        }

        public NextStepsDto(@NotNull String str, @NotNull String str2, @NotNull List<ActionDto> list) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "titleDescription");
            Intrinsics.checkNotNullParameter(list, "actions");
            this.title = str;
            this.titleDescription = str2;
            this.actions = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NextStepsDto copy$default(NextStepsDto nextStepsDto, String str, String str2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = nextStepsDto.title;
            }
            if ((i & 2) != 0) {
                str2 = nextStepsDto.titleDescription;
            }
            if ((i & 4) != 0) {
                list = nextStepsDto.actions;
            }
            return nextStepsDto.copy(str, str2, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitleDescription() {
            return this.titleDescription;
        }

        @NotNull
        public final List<ActionDto> component3() {
            return this.actions;
        }

        @NotNull
        public final NextStepsDto copy(@NotNull String title, @NotNull String titleDescription, @NotNull List<ActionDto> actions) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(titleDescription, "titleDescription");
            Intrinsics.checkNotNullParameter(actions, "actions");
            return new NextStepsDto(title, titleDescription, actions);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NextStepsDto)) {
                return false;
            }
            NextStepsDto nextStepsDto = (NextStepsDto) other;
            return Intrinsics.areEqual(this.title, nextStepsDto.title) && Intrinsics.areEqual(this.titleDescription, nextStepsDto.titleDescription) && Intrinsics.areEqual(this.actions, nextStepsDto.actions);
        }

        @NotNull
        public final List<ActionDto> getActions() {
            return this.actions;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getTitleDescription() {
            return this.titleDescription;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.titleDescription.hashCode()) * 31) + this.actions.hashCode();
        }

        @NotNull
        public String toString() {
            return "NextStepsDto(title=" + this.title + ", titleDescription=" + this.titleDescription + ", actions=" + this.actions + ")";
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#BQ\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J]\u0010\u001d\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\bHÖ\u0001J\t\u0010\"\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", "offset", "", "limit", "total", "entries", "", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto;", "<init>", "(Ljava/util/HashMap;IIILjava/util/List;)V", "getLinks", "()Ljava/util/HashMap;", "getOffset", "()I", "getLimit", "getTotal", "getEntries", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "EntryDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderItemsDto {

        @NotNull
        private final List<EntryDto> entries;
        private final int limit;

        @NotNull
        private final HashMap<String, LinkDto> links;
        private final int offset;
        private final int total;

        @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b3\b\u0086\b\u0018\u00002\u00020\u0001:\u0004IJKLB¥\u0001\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001a\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ%\u00106\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u00107\u001a\u00020\u0004HÆ\u0003J\t\u00108\u001a\u00020\tHÆ\u0003J\t\u00109\u001a\u00020\u0004HÆ\u0003J\t\u0010:\u001a\u00020\fHÆ\u0003J\t\u0010;\u001a\u00020\u0004HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010=\u001a\u00020\u0010HÆ\u0003J\t\u0010>\u001a\u00020\u0012HÆ\u0003J\t\u0010?\u001a\u00020\u0014HÆ\u0003J\t\u0010@\u001a\u00020\u0016HÆ\u0003J\t\u0010A\u001a\u00020\u0018HÆ\u0003J\u0011\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001aHÆ\u0003J\u0011\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001aHÆ\u0003JÃ\u0001\u0010D\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001aHÆ\u0001J\u0013\u0010E\u001a\u00020\u00162\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010G\u001a\u00020\u0018HÖ\u0001J\t\u0010H\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\n\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0019\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0019\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b5\u00104¨\u0006M"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", DineCrashHelper.DINE_RESERVATION_TYPE, "components", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ComponentsDto;", "confirmationNumber", "pricing", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$PricingDto;", "status", "discountGroup", "guestInfoForm", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto;", DineConstants.PARTICIPANTS, "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ParticipantsDto;", "entitlementAssignment", "Lcom/disney/wdpro/bookingservices/dto/EntitlementAssignmentDto;", "guestsEditable", "", "timeToThaw", "", "newEntitlementIds", "", "entitlementIds", "<init>", "(Ljava/util/HashMap;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ComponentsDto;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$PricingDto;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ParticipantsDto;Lcom/disney/wdpro/bookingservices/dto/EntitlementAssignmentDto;ZILjava/util/List;Ljava/util/List;)V", "getLinks", "()Ljava/util/HashMap;", "getType", "()Ljava/lang/String;", "getComponents", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ComponentsDto;", "getConfirmationNumber", "getPricing", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$PricingDto;", "getStatus", "getDiscountGroup", "getGuestInfoForm", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto;", "getParticipants", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ParticipantsDto;", "getEntitlementAssignment", "()Lcom/disney/wdpro/bookingservices/dto/EntitlementAssignmentDto;", "getGuestsEditable", "()Z", "getTimeToThaw", "()I", "getNewEntitlementIds", "()Ljava/util/List;", "getEntitlementIds", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "toString", "GuestInfoFormDto", "ParticipantsDto", "PricingDto", "ComponentsDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class EntryDto {

            @NotNull
            private final ComponentsDto components;

            @NotNull
            private final String confirmationNumber;

            @Nullable
            private final String discountGroup;

            @NotNull
            private final EntitlementAssignmentDto entitlementAssignment;

            @Nullable
            private final List<String> entitlementIds;

            @NotNull
            private final GuestInfoFormDto guestInfoForm;
            private final boolean guestsEditable;

            @NotNull
            private final HashMap<String, LinkDto> links;

            @Nullable
            private final List<String> newEntitlementIds;

            @NotNull
            private final ParticipantsDto participants;

            @NotNull
            private final PricingDto pricing;

            @NotNull
            private final String status;
            private final int timeToThaw;

            @NotNull
            private final String type;

            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ComponentsDto;", "", CheckoutConstants.COMPONENT_TICKET, "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ComponentsDto$TicketDto;", "annualpass", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto;", "<init>", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ComponentsDto$TicketDto;Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto;)V", "getTicket", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ComponentsDto$TicketDto;", "getAnnualpass", "()Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "TicketDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class ComponentsDto {

                @Nullable
                private final AnnualPassDto annualpass;

                @Nullable
                private final TicketDto ticket;

                @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ComponentsDto$TicketDto;", "", "products", "", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ComponentsDto$TicketDto$ProductDto;", "<init>", "(Ljava/util/List;)V", "getProducts", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ProductDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final /* data */ class TicketDto {

                    @NotNull
                    private final List<ProductDto> products;

                    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\u0004HÆ\u0003J\t\u0010!\u001a\u00020\u0004HÆ\u0003J\t\u0010\"\u001a\u00020\u0004HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0004HÆ\u0003Jw\u0010$\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\nHÖ\u0001J\t\u0010)\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014¨\u0006*"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ComponentsDto$TicketDto$ProductDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", DineConstants.DEEP_LINK_PARAMETER_ID, "contextId", "quantity", "", "pahsku", "validityStartDate", "validityEndDate", "calendarId", "<init>", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLinks", "()Ljava/util/HashMap;", "getId", "()Ljava/lang/String;", "getContextId", "getQuantity", "()I", "getPahsku", "getValidityStartDate", "getValidityEndDate", "getCalendarId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                    public static final /* data */ class ProductDto {

                        @Nullable
                        private final String calendarId;

                        @NotNull
                        private final String contextId;

                        @NotNull
                        private final String id;

                        @NotNull
                        private final HashMap<String, LinkDto> links;

                        @NotNull
                        private final String pahsku;
                        private final int quantity;

                        @NotNull
                        private final String validityEndDate;

                        @NotNull
                        private final String validityStartDate;

                        public ProductDto(@NotNull HashMap<String, LinkDto> map, @NotNull String str, @NotNull String str2, int i, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable String str6) {
                            Intrinsics.checkNotNullParameter(map, "links");
                            Intrinsics.checkNotNullParameter(str, DineConstants.DEEP_LINK_PARAMETER_ID);
                            Intrinsics.checkNotNullParameter(str2, "contextId");
                            Intrinsics.checkNotNullParameter(str3, "pahsku");
                            Intrinsics.checkNotNullParameter(str4, "validityStartDate");
                            Intrinsics.checkNotNullParameter(str5, "validityEndDate");
                            this.links = map;
                            this.id = str;
                            this.contextId = str2;
                            this.quantity = i;
                            this.pahsku = str3;
                            this.validityStartDate = str4;
                            this.validityEndDate = str5;
                            this.calendarId = str6;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public static /* synthetic */ ProductDto copy$default(ProductDto productDto, HashMap map, String str, String str2, int i, String str3, String str4, String str5, String str6, int i2, Object obj) {
                            if ((i2 & 1) != 0) {
                                map = productDto.links;
                            }
                            if ((i2 & 2) != 0) {
                                str = productDto.id;
                            }
                            if ((i2 & 4) != 0) {
                                str2 = productDto.contextId;
                            }
                            if ((i2 & 8) != 0) {
                                i = productDto.quantity;
                            }
                            if ((i2 & 16) != 0) {
                                str3 = productDto.pahsku;
                            }
                            if ((i2 & 32) != 0) {
                                str4 = productDto.validityStartDate;
                            }
                            if ((i2 & 64) != 0) {
                                str5 = productDto.validityEndDate;
                            }
                            if ((i2 & 128) != 0) {
                                str6 = productDto.calendarId;
                            }
                            String str7 = str5;
                            String str8 = str6;
                            String str9 = str3;
                            String str10 = str4;
                            return productDto.copy(map, str, str2, i, str9, str10, str7, str8);
                        }

                        @NotNull
                        public final HashMap<String, LinkDto> component1() {
                            return this.links;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component2, reason: from getter */
                        public final String getId() {
                            return this.id;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component3, reason: from getter */
                        public final String getContextId() {
                            return this.contextId;
                        }

                        /* JADX INFO: renamed from: component4, reason: from getter */
                        public final int getQuantity() {
                            return this.quantity;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component5, reason: from getter */
                        public final String getPahsku() {
                            return this.pahsku;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component6, reason: from getter */
                        public final String getValidityStartDate() {
                            return this.validityStartDate;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component7, reason: from getter */
                        public final String getValidityEndDate() {
                            return this.validityEndDate;
                        }

                        @Nullable
                        /* JADX INFO: renamed from: component8, reason: from getter */
                        public final String getCalendarId() {
                            return this.calendarId;
                        }

                        @NotNull
                        public final ProductDto copy(@NotNull HashMap<String, LinkDto> links, @NotNull String id, @NotNull String contextId, int quantity, @NotNull String pahsku, @NotNull String validityStartDate, @NotNull String validityEndDate, @Nullable String calendarId) {
                            Intrinsics.checkNotNullParameter(links, "links");
                            Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
                            Intrinsics.checkNotNullParameter(contextId, "contextId");
                            Intrinsics.checkNotNullParameter(pahsku, "pahsku");
                            Intrinsics.checkNotNullParameter(validityStartDate, "validityStartDate");
                            Intrinsics.checkNotNullParameter(validityEndDate, "validityEndDate");
                            return new ProductDto(links, id, contextId, quantity, pahsku, validityStartDate, validityEndDate, calendarId);
                        }

                        public boolean equals(@Nullable Object other) {
                            if (this == other) {
                                return true;
                            }
                            if (!(other instanceof ProductDto)) {
                                return false;
                            }
                            ProductDto productDto = (ProductDto) other;
                            return Intrinsics.areEqual(this.links, productDto.links) && Intrinsics.areEqual(this.id, productDto.id) && Intrinsics.areEqual(this.contextId, productDto.contextId) && this.quantity == productDto.quantity && Intrinsics.areEqual(this.pahsku, productDto.pahsku) && Intrinsics.areEqual(this.validityStartDate, productDto.validityStartDate) && Intrinsics.areEqual(this.validityEndDate, productDto.validityEndDate) && Intrinsics.areEqual(this.calendarId, productDto.calendarId);
                        }

                        @Nullable
                        public final String getCalendarId() {
                            return this.calendarId;
                        }

                        @NotNull
                        public final String getContextId() {
                            return this.contextId;
                        }

                        @NotNull
                        public final String getId() {
                            return this.id;
                        }

                        @NotNull
                        public final HashMap<String, LinkDto> getLinks() {
                            return this.links;
                        }

                        @NotNull
                        public final String getPahsku() {
                            return this.pahsku;
                        }

                        public final int getQuantity() {
                            return this.quantity;
                        }

                        @NotNull
                        public final String getValidityEndDate() {
                            return this.validityEndDate;
                        }

                        @NotNull
                        public final String getValidityStartDate() {
                            return this.validityStartDate;
                        }

                        public int hashCode() {
                            int iHashCode = ((((((((((((this.links.hashCode() * 31) + this.id.hashCode()) * 31) + this.contextId.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31) + this.pahsku.hashCode()) * 31) + this.validityStartDate.hashCode()) * 31) + this.validityEndDate.hashCode()) * 31;
                            String str = this.calendarId;
                            return iHashCode + (str == null ? 0 : str.hashCode());
                        }

                        @NotNull
                        public String toString() {
                            return "ProductDto(links=" + this.links + ", id=" + this.id + ", contextId=" + this.contextId + ", quantity=" + this.quantity + ", pahsku=" + this.pahsku + ", validityStartDate=" + this.validityStartDate + ", validityEndDate=" + this.validityEndDate + ", calendarId=" + this.calendarId + ")";
                        }
                    }

                    public TicketDto(@NotNull List<ProductDto> list) {
                        Intrinsics.checkNotNullParameter(list, "products");
                        this.products = list;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static /* synthetic */ TicketDto copy$default(TicketDto ticketDto, List list, int i, Object obj) {
                        if ((i & 1) != 0) {
                            list = ticketDto.products;
                        }
                        return ticketDto.copy(list);
                    }

                    @NotNull
                    public final List<ProductDto> component1() {
                        return this.products;
                    }

                    @NotNull
                    public final TicketDto copy(@NotNull List<ProductDto> products) {
                        Intrinsics.checkNotNullParameter(products, "products");
                        return new TicketDto(products);
                    }

                    public boolean equals(@Nullable Object other) {
                        if (this == other) {
                            return true;
                        }
                        return (other instanceof TicketDto) && Intrinsics.areEqual(this.products, ((TicketDto) other).products);
                    }

                    @NotNull
                    public final List<ProductDto> getProducts() {
                        return this.products;
                    }

                    public int hashCode() {
                        return this.products.hashCode();
                    }

                    @NotNull
                    public String toString() {
                        return "TicketDto(products=" + this.products + ")";
                    }
                }

                public ComponentsDto(@Nullable TicketDto ticketDto, @Nullable AnnualPassDto annualPassDto) {
                    this.ticket = ticketDto;
                    this.annualpass = annualPassDto;
                }

                public static /* synthetic */ ComponentsDto copy$default(ComponentsDto componentsDto, TicketDto ticketDto, AnnualPassDto annualPassDto, int i, Object obj) {
                    if ((i & 1) != 0) {
                        ticketDto = componentsDto.ticket;
                    }
                    if ((i & 2) != 0) {
                        annualPassDto = componentsDto.annualpass;
                    }
                    return componentsDto.copy(ticketDto, annualPassDto);
                }

                @Nullable
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final TicketDto getTicket() {
                    return this.ticket;
                }

                @Nullable
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final AnnualPassDto getAnnualpass() {
                    return this.annualpass;
                }

                @NotNull
                public final ComponentsDto copy(@Nullable TicketDto ticket, @Nullable AnnualPassDto annualpass) {
                    return new ComponentsDto(ticket, annualpass);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ComponentsDto)) {
                        return false;
                    }
                    ComponentsDto componentsDto = (ComponentsDto) other;
                    return Intrinsics.areEqual(this.ticket, componentsDto.ticket) && Intrinsics.areEqual(this.annualpass, componentsDto.annualpass);
                }

                @Nullable
                public final AnnualPassDto getAnnualpass() {
                    return this.annualpass;
                }

                @Nullable
                public final TicketDto getTicket() {
                    return this.ticket;
                }

                public int hashCode() {
                    TicketDto ticketDto = this.ticket;
                    int iHashCode = (ticketDto == null ? 0 : ticketDto.hashCode()) * 31;
                    AnnualPassDto annualPassDto = this.annualpass;
                    return iHashCode + (annualPassDto != null ? annualPassDto.hashCode() : 0);
                }

                @NotNull
                public String toString() {
                    return "ComponentsDto(ticket=" + this.ticket + ", annualpass=" + this.annualpass + ")";
                }
            }

            @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B3\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010\u0010\u001a\u00020\bHÆ\u0003J9\u0010\u0011\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", "form", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto;", "<init>", "(Ljava/util/HashMap;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto;)V", "getLinks", "()Ljava/util/HashMap;", "getForm", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FormDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class GuestInfoFormDto {

                @NotNull
                private final FormDto form;

                @NotNull
                private final HashMap<String, LinkDto> links;

                @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto;", "", "guestInfo1", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1;", "<init>", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1;)V", "getGuestInfo1", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GuestInfo1", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final /* data */ class FormDto {

                    @NotNull
                    private final GuestInfo1 guestInfo1;

                    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u000bCDEFGHIJKLMB_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\tHÆ\u0003J\t\u00104\u001a\u00020\u000bHÆ\u0003J\t\u00105\u001a\u00020\rHÆ\u0003J\t\u00106\u001a\u00020\u000fHÆ\u0003J\t\u00107\u001a\u00020\u0011HÆ\u0003J\t\u00108\u001a\u00020\u0013HÆ\u0003J\t\u00109\u001a\u00020\u0015HÆ\u0003J\t\u0010:\u001a\u00020\u0017HÆ\u0003Jw\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017HÆ\u0001J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020@HÖ\u0001J\t\u0010A\u001a\u00020BHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u0006N"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1;", "", "guid", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$GuidDto;", "lastName", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$LastNameDto;", "age", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$AgeDto;", "prefix", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$PrefixDto;", "participantId", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$ParticipantIdDto;", "middleInitial", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$MiddleInitialDto;", "firstName", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$FirstNameDto;", "profileLink", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$ProfileLinkDto;", "suffix", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$SuffixDto;", CheckoutConstants.SWID, "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$SwidDto;", "ageGroup", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$AgeGroupDto;", "<init>", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$GuidDto;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$LastNameDto;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$AgeDto;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$PrefixDto;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$ParticipantIdDto;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$MiddleInitialDto;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$FirstNameDto;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$ProfileLinkDto;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$SuffixDto;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$SwidDto;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$AgeGroupDto;)V", "getGuid", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$GuidDto;", "getLastName", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$LastNameDto;", "getAge", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$AgeDto;", "getPrefix", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$PrefixDto;", "getParticipantId", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$ParticipantIdDto;", "getMiddleInitial", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$MiddleInitialDto;", "getFirstName", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$FirstNameDto;", "getProfileLink", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$ProfileLinkDto;", "getSuffix", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$SuffixDto;", "getSwid", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$SwidDto;", "getAgeGroup", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$AgeGroupDto;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "", "PrefixDto", "AgeGroupDto", "GuidDto", "ProfileLinkDto", "AgeDto", "SwidDto", "FirstNameDto", "ParticipantIdDto", "MiddleInitialDto", "LastNameDto", "SuffixDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                    public static final /* data */ class GuestInfo1 {

                        @NotNull
                        private final AgeDto age;

                        @NotNull
                        private final AgeGroupDto ageGroup;

                        @NotNull
                        private final FirstNameDto firstName;

                        @NotNull
                        private final GuidDto guid;

                        @NotNull
                        private final LastNameDto lastName;

                        @NotNull
                        private final MiddleInitialDto middleInitial;

                        @NotNull
                        private final ParticipantIdDto participantId;

                        @NotNull
                        private final PrefixDto prefix;

                        @NotNull
                        private final ProfileLinkDto profileLink;

                        @NotNull
                        private final SuffixDto suffix;

                        @NotNull
                        private final SwidDto swid;

                        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$AgeDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "value", "required", "", "readOnly", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "getType", "()Ljava/lang/String;", "getValue", "getRequired", "()Z", "getReadOnly", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class AgeDto {
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            @NotNull
                            private final String value;

                            public AgeDto(@NotNull String str, @NotNull String str2, boolean z, boolean z2) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                Intrinsics.checkNotNullParameter(str2, "value");
                                this.type = str;
                                this.value = str2;
                                this.required = z;
                                this.readOnly = z2;
                            }

                            public static /* synthetic */ AgeDto copy$default(AgeDto ageDto, String str, String str2, boolean z, boolean z2, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = ageDto.type;
                                }
                                if ((i & 2) != 0) {
                                    str2 = ageDto.value;
                                }
                                if ((i & 4) != 0) {
                                    z = ageDto.required;
                                }
                                if ((i & 8) != 0) {
                                    z2 = ageDto.readOnly;
                                }
                                return ageDto.copy(str, str2, z, z2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final String getValue() {
                                return this.value;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component4, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            @NotNull
                            public final AgeDto copy(@NotNull String type, @NotNull String value, boolean required, boolean readOnly) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                Intrinsics.checkNotNullParameter(value, "value");
                                return new AgeDto(type, value, required, readOnly);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof AgeDto)) {
                                    return false;
                                }
                                AgeDto ageDto = (AgeDto) other;
                                return Intrinsics.areEqual(this.type, ageDto.type) && Intrinsics.areEqual(this.value, ageDto.value) && this.required == ageDto.required && this.readOnly == ageDto.readOnly;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            @NotNull
                            public final String getValue() {
                                return this.value;
                            }

                            public int hashCode() {
                                return (((((this.type.hashCode() * 31) + this.value.hashCode()) * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly);
                            }

                            @NotNull
                            public String toString() {
                                return "AgeDto(type=" + this.type + ", value=" + this.value + ", required=" + this.required + ", readOnly=" + this.readOnly + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$AgeGroupDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "value", "required", "", "readOnly", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "getType", "()Ljava/lang/String;", "getValue", "getRequired", "()Z", "getReadOnly", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class AgeGroupDto {
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            @NotNull
                            private final String value;

                            public AgeGroupDto(@NotNull String str, @NotNull String str2, boolean z, boolean z2) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                Intrinsics.checkNotNullParameter(str2, "value");
                                this.type = str;
                                this.value = str2;
                                this.required = z;
                                this.readOnly = z2;
                            }

                            public static /* synthetic */ AgeGroupDto copy$default(AgeGroupDto ageGroupDto, String str, String str2, boolean z, boolean z2, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = ageGroupDto.type;
                                }
                                if ((i & 2) != 0) {
                                    str2 = ageGroupDto.value;
                                }
                                if ((i & 4) != 0) {
                                    z = ageGroupDto.required;
                                }
                                if ((i & 8) != 0) {
                                    z2 = ageGroupDto.readOnly;
                                }
                                return ageGroupDto.copy(str, str2, z, z2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final String getValue() {
                                return this.value;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component4, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            @NotNull
                            public final AgeGroupDto copy(@NotNull String type, @NotNull String value, boolean required, boolean readOnly) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                Intrinsics.checkNotNullParameter(value, "value");
                                return new AgeGroupDto(type, value, required, readOnly);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof AgeGroupDto)) {
                                    return false;
                                }
                                AgeGroupDto ageGroupDto = (AgeGroupDto) other;
                                return Intrinsics.areEqual(this.type, ageGroupDto.type) && Intrinsics.areEqual(this.value, ageGroupDto.value) && this.required == ageGroupDto.required && this.readOnly == ageGroupDto.readOnly;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            @NotNull
                            public final String getValue() {
                                return this.value;
                            }

                            public int hashCode() {
                                return (((((this.type.hashCode() * 31) + this.value.hashCode()) * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly);
                            }

                            @NotNull
                            public String toString() {
                                return "AgeGroupDto(type=" + this.type + ", value=" + this.value + ", required=" + this.required + ", readOnly=" + this.readOnly + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$FirstNameDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "required", "", "readOnly", "<init>", "(Ljava/lang/String;ZZ)V", "getType", "()Ljava/lang/String;", "getRequired", "()Z", "getReadOnly", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class FirstNameDto {
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            public FirstNameDto(@NotNull String str, boolean z, boolean z2) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                this.type = str;
                                this.required = z;
                                this.readOnly = z2;
                            }

                            public static /* synthetic */ FirstNameDto copy$default(FirstNameDto firstNameDto, String str, boolean z, boolean z2, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = firstNameDto.type;
                                }
                                if ((i & 2) != 0) {
                                    z = firstNameDto.required;
                                }
                                if ((i & 4) != 0) {
                                    z2 = firstNameDto.readOnly;
                                }
                                return firstNameDto.copy(str, z, z2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            @NotNull
                            public final FirstNameDto copy(@NotNull String type, boolean required, boolean readOnly) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                return new FirstNameDto(type, required, readOnly);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof FirstNameDto)) {
                                    return false;
                                }
                                FirstNameDto firstNameDto = (FirstNameDto) other;
                                return Intrinsics.areEqual(this.type, firstNameDto.type) && this.required == firstNameDto.required && this.readOnly == firstNameDto.readOnly;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            public int hashCode() {
                                return (((this.type.hashCode() * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly);
                            }

                            @NotNull
                            public String toString() {
                                return "FirstNameDto(type=" + this.type + ", required=" + this.required + ", readOnly=" + this.readOnly + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$GuidDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "required", "", "readOnly", "<init>", "(Ljava/lang/String;ZZ)V", "getType", "()Ljava/lang/String;", "getRequired", "()Z", "getReadOnly", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class GuidDto {
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            public GuidDto(@NotNull String str, boolean z, boolean z2) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                this.type = str;
                                this.required = z;
                                this.readOnly = z2;
                            }

                            public static /* synthetic */ GuidDto copy$default(GuidDto guidDto, String str, boolean z, boolean z2, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = guidDto.type;
                                }
                                if ((i & 2) != 0) {
                                    z = guidDto.required;
                                }
                                if ((i & 4) != 0) {
                                    z2 = guidDto.readOnly;
                                }
                                return guidDto.copy(str, z, z2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            @NotNull
                            public final GuidDto copy(@NotNull String type, boolean required, boolean readOnly) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                return new GuidDto(type, required, readOnly);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof GuidDto)) {
                                    return false;
                                }
                                GuidDto guidDto = (GuidDto) other;
                                return Intrinsics.areEqual(this.type, guidDto.type) && this.required == guidDto.required && this.readOnly == guidDto.readOnly;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            public int hashCode() {
                                return (((this.type.hashCode() * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly);
                            }

                            @NotNull
                            public String toString() {
                                return "GuidDto(type=" + this.type + ", required=" + this.required + ", readOnly=" + this.readOnly + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$LastNameDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "required", "", "readOnly", "<init>", "(Ljava/lang/String;ZZ)V", "getType", "()Ljava/lang/String;", "getRequired", "()Z", "getReadOnly", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class LastNameDto {
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            public LastNameDto(@NotNull String str, boolean z, boolean z2) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                this.type = str;
                                this.required = z;
                                this.readOnly = z2;
                            }

                            public static /* synthetic */ LastNameDto copy$default(LastNameDto lastNameDto, String str, boolean z, boolean z2, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = lastNameDto.type;
                                }
                                if ((i & 2) != 0) {
                                    z = lastNameDto.required;
                                }
                                if ((i & 4) != 0) {
                                    z2 = lastNameDto.readOnly;
                                }
                                return lastNameDto.copy(str, z, z2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            @NotNull
                            public final LastNameDto copy(@NotNull String type, boolean required, boolean readOnly) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                return new LastNameDto(type, required, readOnly);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof LastNameDto)) {
                                    return false;
                                }
                                LastNameDto lastNameDto = (LastNameDto) other;
                                return Intrinsics.areEqual(this.type, lastNameDto.type) && this.required == lastNameDto.required && this.readOnly == lastNameDto.readOnly;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            public int hashCode() {
                                return (((this.type.hashCode() * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly);
                            }

                            @NotNull
                            public String toString() {
                                return "LastNameDto(type=" + this.type + ", required=" + this.required + ", readOnly=" + this.readOnly + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$MiddleInitialDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "required", "", "readOnly", "<init>", "(Ljava/lang/String;ZZ)V", "getType", "()Ljava/lang/String;", "getRequired", "()Z", "getReadOnly", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class MiddleInitialDto {
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            public MiddleInitialDto(@NotNull String str, boolean z, boolean z2) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                this.type = str;
                                this.required = z;
                                this.readOnly = z2;
                            }

                            public static /* synthetic */ MiddleInitialDto copy$default(MiddleInitialDto middleInitialDto, String str, boolean z, boolean z2, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = middleInitialDto.type;
                                }
                                if ((i & 2) != 0) {
                                    z = middleInitialDto.required;
                                }
                                if ((i & 4) != 0) {
                                    z2 = middleInitialDto.readOnly;
                                }
                                return middleInitialDto.copy(str, z, z2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            @NotNull
                            public final MiddleInitialDto copy(@NotNull String type, boolean required, boolean readOnly) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                return new MiddleInitialDto(type, required, readOnly);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof MiddleInitialDto)) {
                                    return false;
                                }
                                MiddleInitialDto middleInitialDto = (MiddleInitialDto) other;
                                return Intrinsics.areEqual(this.type, middleInitialDto.type) && this.required == middleInitialDto.required && this.readOnly == middleInitialDto.readOnly;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            public int hashCode() {
                                return (((this.type.hashCode() * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly);
                            }

                            @NotNull
                            public String toString() {
                                return "MiddleInitialDto(type=" + this.type + ", required=" + this.required + ", readOnly=" + this.readOnly + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$ParticipantIdDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "value", "required", "", "readOnly", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "getType", "()Ljava/lang/String;", "getValue", "getRequired", "()Z", "getReadOnly", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class ParticipantIdDto {
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            @NotNull
                            private final String value;

                            public ParticipantIdDto(@NotNull String str, @NotNull String str2, boolean z, boolean z2) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                Intrinsics.checkNotNullParameter(str2, "value");
                                this.type = str;
                                this.value = str2;
                                this.required = z;
                                this.readOnly = z2;
                            }

                            public static /* synthetic */ ParticipantIdDto copy$default(ParticipantIdDto participantIdDto, String str, String str2, boolean z, boolean z2, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = participantIdDto.type;
                                }
                                if ((i & 2) != 0) {
                                    str2 = participantIdDto.value;
                                }
                                if ((i & 4) != 0) {
                                    z = participantIdDto.required;
                                }
                                if ((i & 8) != 0) {
                                    z2 = participantIdDto.readOnly;
                                }
                                return participantIdDto.copy(str, str2, z, z2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final String getValue() {
                                return this.value;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component4, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            @NotNull
                            public final ParticipantIdDto copy(@NotNull String type, @NotNull String value, boolean required, boolean readOnly) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                Intrinsics.checkNotNullParameter(value, "value");
                                return new ParticipantIdDto(type, value, required, readOnly);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof ParticipantIdDto)) {
                                    return false;
                                }
                                ParticipantIdDto participantIdDto = (ParticipantIdDto) other;
                                return Intrinsics.areEqual(this.type, participantIdDto.type) && Intrinsics.areEqual(this.value, participantIdDto.value) && this.required == participantIdDto.required && this.readOnly == participantIdDto.readOnly;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            @NotNull
                            public final String getValue() {
                                return this.value;
                            }

                            public int hashCode() {
                                return (((((this.type.hashCode() * 31) + this.value.hashCode()) * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly);
                            }

                            @NotNull
                            public String toString() {
                                return "ParticipantIdDto(type=" + this.type + ", value=" + this.value + ", required=" + this.required + ", readOnly=" + this.readOnly + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$PrefixDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "required", "", "readOnly", "multi", "options", "", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$PrefixDto$OptionDto;", "<init>", "(Ljava/lang/String;ZZZLjava/util/List;)V", "getType", "()Ljava/lang/String;", "getRequired", "()Z", "getReadOnly", "getMulti", "getOptions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "OptionDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class PrefixDto {
                            private final boolean multi;

                            @NotNull
                            private final List<OptionDto> options;
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001bB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$PrefixDto$OptionDto;", "", "value", "", "text", "checked", "info", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$PrefixDto$OptionDto$InfoDto;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$PrefixDto$OptionDto$InfoDto;)V", "getValue", "()Ljava/lang/String;", "getText", "getChecked", "getInfo", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$PrefixDto$OptionDto$InfoDto;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "InfoDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                            public static final /* data */ class OptionDto {

                                @Nullable
                                private final String checked;

                                @Nullable
                                private final InfoDto info;

                                @NotNull
                                private final String text;

                                @NotNull
                                private final String value;

                                @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$PrefixDto$OptionDto$InfoDto;", "", "gender", "", "<init>", "(Ljava/lang/String;)V", "getGender", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                                public static final /* data */ class InfoDto {

                                    @NotNull
                                    private final String gender;

                                    public InfoDto(@NotNull String str) {
                                        Intrinsics.checkNotNullParameter(str, "gender");
                                        this.gender = str;
                                    }

                                    public static /* synthetic */ InfoDto copy$default(InfoDto infoDto, String str, int i, Object obj) {
                                        if ((i & 1) != 0) {
                                            str = infoDto.gender;
                                        }
                                        return infoDto.copy(str);
                                    }

                                    @NotNull
                                    /* JADX INFO: renamed from: component1, reason: from getter */
                                    public final String getGender() {
                                        return this.gender;
                                    }

                                    @NotNull
                                    public final InfoDto copy(@NotNull String gender) {
                                        Intrinsics.checkNotNullParameter(gender, "gender");
                                        return new InfoDto(gender);
                                    }

                                    public boolean equals(@Nullable Object other) {
                                        if (this == other) {
                                            return true;
                                        }
                                        return (other instanceof InfoDto) && Intrinsics.areEqual(this.gender, ((InfoDto) other).gender);
                                    }

                                    @NotNull
                                    public final String getGender() {
                                        return this.gender;
                                    }

                                    public int hashCode() {
                                        return this.gender.hashCode();
                                    }

                                    @NotNull
                                    public String toString() {
                                        return "InfoDto(gender=" + this.gender + ")";
                                    }
                                }

                                public OptionDto(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable InfoDto infoDto) {
                                    Intrinsics.checkNotNullParameter(str, "value");
                                    Intrinsics.checkNotNullParameter(str2, "text");
                                    this.value = str;
                                    this.text = str2;
                                    this.checked = str3;
                                    this.info = infoDto;
                                }

                                public static /* synthetic */ OptionDto copy$default(OptionDto optionDto, String str, String str2, String str3, InfoDto infoDto, int i, Object obj) {
                                    if ((i & 1) != 0) {
                                        str = optionDto.value;
                                    }
                                    if ((i & 2) != 0) {
                                        str2 = optionDto.text;
                                    }
                                    if ((i & 4) != 0) {
                                        str3 = optionDto.checked;
                                    }
                                    if ((i & 8) != 0) {
                                        infoDto = optionDto.info;
                                    }
                                    return optionDto.copy(str, str2, str3, infoDto);
                                }

                                @NotNull
                                /* JADX INFO: renamed from: component1, reason: from getter */
                                public final String getValue() {
                                    return this.value;
                                }

                                @NotNull
                                /* JADX INFO: renamed from: component2, reason: from getter */
                                public final String getText() {
                                    return this.text;
                                }

                                @Nullable
                                /* JADX INFO: renamed from: component3, reason: from getter */
                                public final String getChecked() {
                                    return this.checked;
                                }

                                @Nullable
                                /* JADX INFO: renamed from: component4, reason: from getter */
                                public final InfoDto getInfo() {
                                    return this.info;
                                }

                                @NotNull
                                public final OptionDto copy(@NotNull String value, @NotNull String text, @Nullable String checked, @Nullable InfoDto info) {
                                    Intrinsics.checkNotNullParameter(value, "value");
                                    Intrinsics.checkNotNullParameter(text, "text");
                                    return new OptionDto(value, text, checked, info);
                                }

                                public boolean equals(@Nullable Object other) {
                                    if (this == other) {
                                        return true;
                                    }
                                    if (!(other instanceof OptionDto)) {
                                        return false;
                                    }
                                    OptionDto optionDto = (OptionDto) other;
                                    return Intrinsics.areEqual(this.value, optionDto.value) && Intrinsics.areEqual(this.text, optionDto.text) && Intrinsics.areEqual(this.checked, optionDto.checked) && Intrinsics.areEqual(this.info, optionDto.info);
                                }

                                @Nullable
                                public final String getChecked() {
                                    return this.checked;
                                }

                                @Nullable
                                public final InfoDto getInfo() {
                                    return this.info;
                                }

                                @NotNull
                                public final String getText() {
                                    return this.text;
                                }

                                @NotNull
                                public final String getValue() {
                                    return this.value;
                                }

                                public int hashCode() {
                                    int iHashCode = ((this.value.hashCode() * 31) + this.text.hashCode()) * 31;
                                    String str = this.checked;
                                    int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                                    InfoDto infoDto = this.info;
                                    return iHashCode2 + (infoDto != null ? infoDto.hashCode() : 0);
                                }

                                @NotNull
                                public String toString() {
                                    return "OptionDto(value=" + this.value + ", text=" + this.text + ", checked=" + this.checked + ", info=" + this.info + ")";
                                }
                            }

                            public PrefixDto(@NotNull String str, boolean z, boolean z2, boolean z3, @NotNull List<OptionDto> list) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                Intrinsics.checkNotNullParameter(list, "options");
                                this.type = str;
                                this.required = z;
                                this.readOnly = z2;
                                this.multi = z3;
                                this.options = list;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            public static /* synthetic */ PrefixDto copy$default(PrefixDto prefixDto, String str, boolean z, boolean z2, boolean z3, List list, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = prefixDto.type;
                                }
                                if ((i & 2) != 0) {
                                    z = prefixDto.required;
                                }
                                if ((i & 4) != 0) {
                                    z2 = prefixDto.readOnly;
                                }
                                if ((i & 8) != 0) {
                                    z3 = prefixDto.multi;
                                }
                                if ((i & 16) != 0) {
                                    list = prefixDto.options;
                                }
                                List list2 = list;
                                boolean z4 = z2;
                                return prefixDto.copy(str, z, z4, z3, list2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            /* JADX INFO: renamed from: component4, reason: from getter */
                            public final boolean getMulti() {
                                return this.multi;
                            }

                            @NotNull
                            public final List<OptionDto> component5() {
                                return this.options;
                            }

                            @NotNull
                            public final PrefixDto copy(@NotNull String type, boolean required, boolean readOnly, boolean multi, @NotNull List<OptionDto> options) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                Intrinsics.checkNotNullParameter(options, "options");
                                return new PrefixDto(type, required, readOnly, multi, options);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof PrefixDto)) {
                                    return false;
                                }
                                PrefixDto prefixDto = (PrefixDto) other;
                                return Intrinsics.areEqual(this.type, prefixDto.type) && this.required == prefixDto.required && this.readOnly == prefixDto.readOnly && this.multi == prefixDto.multi && Intrinsics.areEqual(this.options, prefixDto.options);
                            }

                            public final boolean getMulti() {
                                return this.multi;
                            }

                            @NotNull
                            public final List<OptionDto> getOptions() {
                                return this.options;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            public int hashCode() {
                                return (((((((this.type.hashCode() * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly)) * 31) + Boolean.hashCode(this.multi)) * 31) + this.options.hashCode();
                            }

                            @NotNull
                            public String toString() {
                                return "PrefixDto(type=" + this.type + ", required=" + this.required + ", readOnly=" + this.readOnly + ", multi=" + this.multi + ", options=" + this.options + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$ProfileLinkDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "required", "", "readOnly", "<init>", "(Ljava/lang/String;ZZ)V", "getType", "()Ljava/lang/String;", "getRequired", "()Z", "getReadOnly", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class ProfileLinkDto {
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            public ProfileLinkDto(@NotNull String str, boolean z, boolean z2) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                this.type = str;
                                this.required = z;
                                this.readOnly = z2;
                            }

                            public static /* synthetic */ ProfileLinkDto copy$default(ProfileLinkDto profileLinkDto, String str, boolean z, boolean z2, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = profileLinkDto.type;
                                }
                                if ((i & 2) != 0) {
                                    z = profileLinkDto.required;
                                }
                                if ((i & 4) != 0) {
                                    z2 = profileLinkDto.readOnly;
                                }
                                return profileLinkDto.copy(str, z, z2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            @NotNull
                            public final ProfileLinkDto copy(@NotNull String type, boolean required, boolean readOnly) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                return new ProfileLinkDto(type, required, readOnly);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof ProfileLinkDto)) {
                                    return false;
                                }
                                ProfileLinkDto profileLinkDto = (ProfileLinkDto) other;
                                return Intrinsics.areEqual(this.type, profileLinkDto.type) && this.required == profileLinkDto.required && this.readOnly == profileLinkDto.readOnly;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            public int hashCode() {
                                return (((this.type.hashCode() * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly);
                            }

                            @NotNull
                            public String toString() {
                                return "ProfileLinkDto(type=" + this.type + ", required=" + this.required + ", readOnly=" + this.readOnly + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$SuffixDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "required", "", "readOnly", "multi", "options", "", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$SuffixDto$OptionDto;", "<init>", "(Ljava/lang/String;ZZZLjava/util/List;)V", "getType", "()Ljava/lang/String;", "getRequired", "()Z", "getReadOnly", "getMulti", "getOptions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "OptionDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class SuffixDto {
                            private final boolean multi;

                            @NotNull
                            private final List<OptionDto> options;
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$SuffixDto$OptionDto;", "", "value", "", "text", "checked", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "getText", "getChecked", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                            public static final /* data */ class OptionDto {

                                @Nullable
                                private final String checked;

                                @NotNull
                                private final String text;

                                @NotNull
                                private final String value;

                                public OptionDto(@NotNull String str, @NotNull String str2, @Nullable String str3) {
                                    Intrinsics.checkNotNullParameter(str, "value");
                                    Intrinsics.checkNotNullParameter(str2, "text");
                                    this.value = str;
                                    this.text = str2;
                                    this.checked = str3;
                                }

                                public static /* synthetic */ OptionDto copy$default(OptionDto optionDto, String str, String str2, String str3, int i, Object obj) {
                                    if ((i & 1) != 0) {
                                        str = optionDto.value;
                                    }
                                    if ((i & 2) != 0) {
                                        str2 = optionDto.text;
                                    }
                                    if ((i & 4) != 0) {
                                        str3 = optionDto.checked;
                                    }
                                    return optionDto.copy(str, str2, str3);
                                }

                                @NotNull
                                /* JADX INFO: renamed from: component1, reason: from getter */
                                public final String getValue() {
                                    return this.value;
                                }

                                @NotNull
                                /* JADX INFO: renamed from: component2, reason: from getter */
                                public final String getText() {
                                    return this.text;
                                }

                                @Nullable
                                /* JADX INFO: renamed from: component3, reason: from getter */
                                public final String getChecked() {
                                    return this.checked;
                                }

                                @NotNull
                                public final OptionDto copy(@NotNull String value, @NotNull String text, @Nullable String checked) {
                                    Intrinsics.checkNotNullParameter(value, "value");
                                    Intrinsics.checkNotNullParameter(text, "text");
                                    return new OptionDto(value, text, checked);
                                }

                                public boolean equals(@Nullable Object other) {
                                    if (this == other) {
                                        return true;
                                    }
                                    if (!(other instanceof OptionDto)) {
                                        return false;
                                    }
                                    OptionDto optionDto = (OptionDto) other;
                                    return Intrinsics.areEqual(this.value, optionDto.value) && Intrinsics.areEqual(this.text, optionDto.text) && Intrinsics.areEqual(this.checked, optionDto.checked);
                                }

                                @Nullable
                                public final String getChecked() {
                                    return this.checked;
                                }

                                @NotNull
                                public final String getText() {
                                    return this.text;
                                }

                                @NotNull
                                public final String getValue() {
                                    return this.value;
                                }

                                public int hashCode() {
                                    int iHashCode = ((this.value.hashCode() * 31) + this.text.hashCode()) * 31;
                                    String str = this.checked;
                                    return iHashCode + (str == null ? 0 : str.hashCode());
                                }

                                @NotNull
                                public String toString() {
                                    return "OptionDto(value=" + this.value + ", text=" + this.text + ", checked=" + this.checked + ")";
                                }
                            }

                            public SuffixDto(@NotNull String str, boolean z, boolean z2, boolean z3, @NotNull List<OptionDto> list) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                Intrinsics.checkNotNullParameter(list, "options");
                                this.type = str;
                                this.required = z;
                                this.readOnly = z2;
                                this.multi = z3;
                                this.options = list;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            public static /* synthetic */ SuffixDto copy$default(SuffixDto suffixDto, String str, boolean z, boolean z2, boolean z3, List list, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = suffixDto.type;
                                }
                                if ((i & 2) != 0) {
                                    z = suffixDto.required;
                                }
                                if ((i & 4) != 0) {
                                    z2 = suffixDto.readOnly;
                                }
                                if ((i & 8) != 0) {
                                    z3 = suffixDto.multi;
                                }
                                if ((i & 16) != 0) {
                                    list = suffixDto.options;
                                }
                                List list2 = list;
                                boolean z4 = z2;
                                return suffixDto.copy(str, z, z4, z3, list2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            /* JADX INFO: renamed from: component4, reason: from getter */
                            public final boolean getMulti() {
                                return this.multi;
                            }

                            @NotNull
                            public final List<OptionDto> component5() {
                                return this.options;
                            }

                            @NotNull
                            public final SuffixDto copy(@NotNull String type, boolean required, boolean readOnly, boolean multi, @NotNull List<OptionDto> options) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                Intrinsics.checkNotNullParameter(options, "options");
                                return new SuffixDto(type, required, readOnly, multi, options);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof SuffixDto)) {
                                    return false;
                                }
                                SuffixDto suffixDto = (SuffixDto) other;
                                return Intrinsics.areEqual(this.type, suffixDto.type) && this.required == suffixDto.required && this.readOnly == suffixDto.readOnly && this.multi == suffixDto.multi && Intrinsics.areEqual(this.options, suffixDto.options);
                            }

                            public final boolean getMulti() {
                                return this.multi;
                            }

                            @NotNull
                            public final List<OptionDto> getOptions() {
                                return this.options;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            public int hashCode() {
                                return (((((((this.type.hashCode() * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly)) * 31) + Boolean.hashCode(this.multi)) * 31) + this.options.hashCode();
                            }

                            @NotNull
                            public String toString() {
                                return "SuffixDto(type=" + this.type + ", required=" + this.required + ", readOnly=" + this.readOnly + ", multi=" + this.multi + ", options=" + this.options + ")";
                            }
                        }

                        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$GuestInfoFormDto$FormDto$GuestInfo1$SwidDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "required", "", "readOnly", "<init>", "(Ljava/lang/String;ZZ)V", "getType", "()Ljava/lang/String;", "getRequired", "()Z", "getReadOnly", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                        public static final /* data */ class SwidDto {
                            private final boolean readOnly;
                            private final boolean required;

                            @NotNull
                            private final String type;

                            public SwidDto(@NotNull String str, boolean z, boolean z2) {
                                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                                this.type = str;
                                this.required = z;
                                this.readOnly = z2;
                            }

                            public static /* synthetic */ SwidDto copy$default(SwidDto swidDto, String str, boolean z, boolean z2, int i, Object obj) {
                                if ((i & 1) != 0) {
                                    str = swidDto.type;
                                }
                                if ((i & 2) != 0) {
                                    z = swidDto.required;
                                }
                                if ((i & 4) != 0) {
                                    z2 = swidDto.readOnly;
                                }
                                return swidDto.copy(str, z, z2);
                            }

                            @NotNull
                            /* JADX INFO: renamed from: component1, reason: from getter */
                            public final String getType() {
                                return this.type;
                            }

                            /* JADX INFO: renamed from: component2, reason: from getter */
                            public final boolean getRequired() {
                                return this.required;
                            }

                            /* JADX INFO: renamed from: component3, reason: from getter */
                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            @NotNull
                            public final SwidDto copy(@NotNull String type, boolean required, boolean readOnly) {
                                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                                return new SwidDto(type, required, readOnly);
                            }

                            public boolean equals(@Nullable Object other) {
                                if (this == other) {
                                    return true;
                                }
                                if (!(other instanceof SwidDto)) {
                                    return false;
                                }
                                SwidDto swidDto = (SwidDto) other;
                                return Intrinsics.areEqual(this.type, swidDto.type) && this.required == swidDto.required && this.readOnly == swidDto.readOnly;
                            }

                            public final boolean getReadOnly() {
                                return this.readOnly;
                            }

                            public final boolean getRequired() {
                                return this.required;
                            }

                            @NotNull
                            public final String getType() {
                                return this.type;
                            }

                            public int hashCode() {
                                return (((this.type.hashCode() * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly);
                            }

                            @NotNull
                            public String toString() {
                                return "SwidDto(type=" + this.type + ", required=" + this.required + ", readOnly=" + this.readOnly + ")";
                            }
                        }

                        public GuestInfo1(@NotNull GuidDto guidDto, @NotNull LastNameDto lastNameDto, @NotNull AgeDto ageDto, @NotNull PrefixDto prefixDto, @NotNull ParticipantIdDto participantIdDto, @NotNull MiddleInitialDto middleInitialDto, @NotNull FirstNameDto firstNameDto, @NotNull ProfileLinkDto profileLinkDto, @NotNull SuffixDto suffixDto, @NotNull SwidDto swidDto, @NotNull AgeGroupDto ageGroupDto) {
                            Intrinsics.checkNotNullParameter(guidDto, "guid");
                            Intrinsics.checkNotNullParameter(lastNameDto, "lastName");
                            Intrinsics.checkNotNullParameter(ageDto, "age");
                            Intrinsics.checkNotNullParameter(prefixDto, "prefix");
                            Intrinsics.checkNotNullParameter(participantIdDto, "participantId");
                            Intrinsics.checkNotNullParameter(middleInitialDto, "middleInitial");
                            Intrinsics.checkNotNullParameter(firstNameDto, "firstName");
                            Intrinsics.checkNotNullParameter(profileLinkDto, "profileLink");
                            Intrinsics.checkNotNullParameter(suffixDto, "suffix");
                            Intrinsics.checkNotNullParameter(swidDto, CheckoutConstants.SWID);
                            Intrinsics.checkNotNullParameter(ageGroupDto, "ageGroup");
                            this.guid = guidDto;
                            this.lastName = lastNameDto;
                            this.age = ageDto;
                            this.prefix = prefixDto;
                            this.participantId = participantIdDto;
                            this.middleInitial = middleInitialDto;
                            this.firstName = firstNameDto;
                            this.profileLink = profileLinkDto;
                            this.suffix = suffixDto;
                            this.swid = swidDto;
                            this.ageGroup = ageGroupDto;
                        }

                        public static /* synthetic */ GuestInfo1 copy$default(GuestInfo1 guestInfo1, GuidDto guidDto, LastNameDto lastNameDto, AgeDto ageDto, PrefixDto prefixDto, ParticipantIdDto participantIdDto, MiddleInitialDto middleInitialDto, FirstNameDto firstNameDto, ProfileLinkDto profileLinkDto, SuffixDto suffixDto, SwidDto swidDto, AgeGroupDto ageGroupDto, int i, Object obj) {
                            if ((i & 1) != 0) {
                                guidDto = guestInfo1.guid;
                            }
                            if ((i & 2) != 0) {
                                lastNameDto = guestInfo1.lastName;
                            }
                            if ((i & 4) != 0) {
                                ageDto = guestInfo1.age;
                            }
                            if ((i & 8) != 0) {
                                prefixDto = guestInfo1.prefix;
                            }
                            if ((i & 16) != 0) {
                                participantIdDto = guestInfo1.participantId;
                            }
                            if ((i & 32) != 0) {
                                middleInitialDto = guestInfo1.middleInitial;
                            }
                            if ((i & 64) != 0) {
                                firstNameDto = guestInfo1.firstName;
                            }
                            if ((i & 128) != 0) {
                                profileLinkDto = guestInfo1.profileLink;
                            }
                            if ((i & 256) != 0) {
                                suffixDto = guestInfo1.suffix;
                            }
                            if ((i & 512) != 0) {
                                swidDto = guestInfo1.swid;
                            }
                            if ((i & 1024) != 0) {
                                ageGroupDto = guestInfo1.ageGroup;
                            }
                            SwidDto swidDto2 = swidDto;
                            AgeGroupDto ageGroupDto2 = ageGroupDto;
                            ProfileLinkDto profileLinkDto2 = profileLinkDto;
                            SuffixDto suffixDto2 = suffixDto;
                            MiddleInitialDto middleInitialDto2 = middleInitialDto;
                            FirstNameDto firstNameDto2 = firstNameDto;
                            ParticipantIdDto participantIdDto2 = participantIdDto;
                            AgeDto ageDto2 = ageDto;
                            return guestInfo1.copy(guidDto, lastNameDto, ageDto2, prefixDto, participantIdDto2, middleInitialDto2, firstNameDto2, profileLinkDto2, suffixDto2, swidDto2, ageGroupDto2);
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component1, reason: from getter */
                        public final GuidDto getGuid() {
                            return this.guid;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component10, reason: from getter */
                        public final SwidDto getSwid() {
                            return this.swid;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component11, reason: from getter */
                        public final AgeGroupDto getAgeGroup() {
                            return this.ageGroup;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component2, reason: from getter */
                        public final LastNameDto getLastName() {
                            return this.lastName;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component3, reason: from getter */
                        public final AgeDto getAge() {
                            return this.age;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component4, reason: from getter */
                        public final PrefixDto getPrefix() {
                            return this.prefix;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component5, reason: from getter */
                        public final ParticipantIdDto getParticipantId() {
                            return this.participantId;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component6, reason: from getter */
                        public final MiddleInitialDto getMiddleInitial() {
                            return this.middleInitial;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component7, reason: from getter */
                        public final FirstNameDto getFirstName() {
                            return this.firstName;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component8, reason: from getter */
                        public final ProfileLinkDto getProfileLink() {
                            return this.profileLink;
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component9, reason: from getter */
                        public final SuffixDto getSuffix() {
                            return this.suffix;
                        }

                        @NotNull
                        public final GuestInfo1 copy(@NotNull GuidDto guid, @NotNull LastNameDto lastName, @NotNull AgeDto age, @NotNull PrefixDto prefix, @NotNull ParticipantIdDto participantId, @NotNull MiddleInitialDto middleInitial, @NotNull FirstNameDto firstName, @NotNull ProfileLinkDto profileLink, @NotNull SuffixDto suffix, @NotNull SwidDto swid, @NotNull AgeGroupDto ageGroup) {
                            Intrinsics.checkNotNullParameter(guid, "guid");
                            Intrinsics.checkNotNullParameter(lastName, "lastName");
                            Intrinsics.checkNotNullParameter(age, "age");
                            Intrinsics.checkNotNullParameter(prefix, "prefix");
                            Intrinsics.checkNotNullParameter(participantId, "participantId");
                            Intrinsics.checkNotNullParameter(middleInitial, "middleInitial");
                            Intrinsics.checkNotNullParameter(firstName, "firstName");
                            Intrinsics.checkNotNullParameter(profileLink, "profileLink");
                            Intrinsics.checkNotNullParameter(suffix, "suffix");
                            Intrinsics.checkNotNullParameter(swid, CheckoutConstants.SWID);
                            Intrinsics.checkNotNullParameter(ageGroup, "ageGroup");
                            return new GuestInfo1(guid, lastName, age, prefix, participantId, middleInitial, firstName, profileLink, suffix, swid, ageGroup);
                        }

                        public boolean equals(@Nullable Object other) {
                            if (this == other) {
                                return true;
                            }
                            if (!(other instanceof GuestInfo1)) {
                                return false;
                            }
                            GuestInfo1 guestInfo1 = (GuestInfo1) other;
                            return Intrinsics.areEqual(this.guid, guestInfo1.guid) && Intrinsics.areEqual(this.lastName, guestInfo1.lastName) && Intrinsics.areEqual(this.age, guestInfo1.age) && Intrinsics.areEqual(this.prefix, guestInfo1.prefix) && Intrinsics.areEqual(this.participantId, guestInfo1.participantId) && Intrinsics.areEqual(this.middleInitial, guestInfo1.middleInitial) && Intrinsics.areEqual(this.firstName, guestInfo1.firstName) && Intrinsics.areEqual(this.profileLink, guestInfo1.profileLink) && Intrinsics.areEqual(this.suffix, guestInfo1.suffix) && Intrinsics.areEqual(this.swid, guestInfo1.swid) && Intrinsics.areEqual(this.ageGroup, guestInfo1.ageGroup);
                        }

                        @NotNull
                        public final AgeDto getAge() {
                            return this.age;
                        }

                        @NotNull
                        public final AgeGroupDto getAgeGroup() {
                            return this.ageGroup;
                        }

                        @NotNull
                        public final FirstNameDto getFirstName() {
                            return this.firstName;
                        }

                        @NotNull
                        public final GuidDto getGuid() {
                            return this.guid;
                        }

                        @NotNull
                        public final LastNameDto getLastName() {
                            return this.lastName;
                        }

                        @NotNull
                        public final MiddleInitialDto getMiddleInitial() {
                            return this.middleInitial;
                        }

                        @NotNull
                        public final ParticipantIdDto getParticipantId() {
                            return this.participantId;
                        }

                        @NotNull
                        public final PrefixDto getPrefix() {
                            return this.prefix;
                        }

                        @NotNull
                        public final ProfileLinkDto getProfileLink() {
                            return this.profileLink;
                        }

                        @NotNull
                        public final SuffixDto getSuffix() {
                            return this.suffix;
                        }

                        @NotNull
                        public final SwidDto getSwid() {
                            return this.swid;
                        }

                        public int hashCode() {
                            return (((((((((((((((((((this.guid.hashCode() * 31) + this.lastName.hashCode()) * 31) + this.age.hashCode()) * 31) + this.prefix.hashCode()) * 31) + this.participantId.hashCode()) * 31) + this.middleInitial.hashCode()) * 31) + this.firstName.hashCode()) * 31) + this.profileLink.hashCode()) * 31) + this.suffix.hashCode()) * 31) + this.swid.hashCode()) * 31) + this.ageGroup.hashCode();
                        }

                        @NotNull
                        public String toString() {
                            return "GuestInfo1(guid=" + this.guid + ", lastName=" + this.lastName + ", age=" + this.age + ", prefix=" + this.prefix + ", participantId=" + this.participantId + ", middleInitial=" + this.middleInitial + ", firstName=" + this.firstName + ", profileLink=" + this.profileLink + ", suffix=" + this.suffix + ", swid=" + this.swid + ", ageGroup=" + this.ageGroup + ")";
                        }
                    }

                    public FormDto(@NotNull GuestInfo1 guestInfo1) {
                        Intrinsics.checkNotNullParameter(guestInfo1, "guestInfo1");
                        this.guestInfo1 = guestInfo1;
                    }

                    public static /* synthetic */ FormDto copy$default(FormDto formDto, GuestInfo1 guestInfo1, int i, Object obj) {
                        if ((i & 1) != 0) {
                            guestInfo1 = formDto.guestInfo1;
                        }
                        return formDto.copy(guestInfo1);
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final GuestInfo1 getGuestInfo1() {
                        return this.guestInfo1;
                    }

                    @NotNull
                    public final FormDto copy(@NotNull GuestInfo1 guestInfo1) {
                        Intrinsics.checkNotNullParameter(guestInfo1, "guestInfo1");
                        return new FormDto(guestInfo1);
                    }

                    public boolean equals(@Nullable Object other) {
                        if (this == other) {
                            return true;
                        }
                        return (other instanceof FormDto) && Intrinsics.areEqual(this.guestInfo1, ((FormDto) other).guestInfo1);
                    }

                    @NotNull
                    public final GuestInfo1 getGuestInfo1() {
                        return this.guestInfo1;
                    }

                    public int hashCode() {
                        return this.guestInfo1.hashCode();
                    }

                    @NotNull
                    public String toString() {
                        return "FormDto(guestInfo1=" + this.guestInfo1 + ")";
                    }
                }

                public GuestInfoFormDto(@NotNull HashMap<String, LinkDto> map, @NotNull FormDto formDto) {
                    Intrinsics.checkNotNullParameter(map, "links");
                    Intrinsics.checkNotNullParameter(formDto, "form");
                    this.links = map;
                    this.form = formDto;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ GuestInfoFormDto copy$default(GuestInfoFormDto guestInfoFormDto, HashMap map, FormDto formDto, int i, Object obj) {
                    if ((i & 1) != 0) {
                        map = guestInfoFormDto.links;
                    }
                    if ((i & 2) != 0) {
                        formDto = guestInfoFormDto.form;
                    }
                    return guestInfoFormDto.copy(map, formDto);
                }

                @NotNull
                public final HashMap<String, LinkDto> component1() {
                    return this.links;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final FormDto getForm() {
                    return this.form;
                }

                @NotNull
                public final GuestInfoFormDto copy(@NotNull HashMap<String, LinkDto> links, @NotNull FormDto form) {
                    Intrinsics.checkNotNullParameter(links, "links");
                    Intrinsics.checkNotNullParameter(form, "form");
                    return new GuestInfoFormDto(links, form);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof GuestInfoFormDto)) {
                        return false;
                    }
                    GuestInfoFormDto guestInfoFormDto = (GuestInfoFormDto) other;
                    return Intrinsics.areEqual(this.links, guestInfoFormDto.links) && Intrinsics.areEqual(this.form, guestInfoFormDto.form);
                }

                @NotNull
                public final FormDto getForm() {
                    return this.form;
                }

                @NotNull
                public final HashMap<String, LinkDto> getLinks() {
                    return this.links;
                }

                public int hashCode() {
                    return (this.links.hashCode() * 31) + this.form.hashCode();
                }

                @NotNull
                public String toString() {
                    return "GuestInfoFormDto(links=" + this.links + ", form=" + this.form + ")";
                }
            }

            @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#BQ\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J]\u0010\u001d\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\bHÖ\u0001J\t\u0010\"\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ParticipantsDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", "offset", "", "limit", "total", "entries", "", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ParticipantsDto$EntryDto;", "<init>", "(Ljava/util/HashMap;IIILjava/util/List;)V", "getLinks", "()Ljava/util/HashMap;", "getOffset", "()I", "getLimit", "getTotal", "getEntries", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "EntryDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class ParticipantsDto {

                @NotNull
                private final List<EntryDto> entries;
                private final int limit;

                @NotNull
                private final HashMap<String, LinkDto> links;
                private final int offset;
                private final int total;

                @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B3\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010\u0010\u001a\u00020\bHÆ\u0003J9\u0010\u0011\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ParticipantsDto$EntryDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", "participant", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ParticipantsDto$EntryDto$ParticipantDto;", "<init>", "(Ljava/util/HashMap;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ParticipantsDto$EntryDto$ParticipantDto;)V", "getLinks", "()Ljava/util/HashMap;", "getParticipant", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ParticipantsDto$EntryDto$ParticipantDto;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ParticipantDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final /* data */ class EntryDto {

                    @NotNull
                    private final HashMap<String, LinkDto> links;

                    @NotNull
                    private final ParticipantDto participant;

                    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ParticipantsDto$EntryDto$ParticipantDto;", "", "participantId", "", "primary", "", "age", "", "infantSittingWithAdult", "<init>", "(Ljava/lang/String;ZIZ)V", "getParticipantId", "()Ljava/lang/String;", "getPrimary", "()Z", "getAge", "()I", "getInfantSittingWithAdult", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                    public static final /* data */ class ParticipantDto {
                        private final int age;
                        private final boolean infantSittingWithAdult;

                        @NotNull
                        private final String participantId;
                        private final boolean primary;

                        public ParticipantDto(@NotNull String str, boolean z, int i, boolean z2) {
                            Intrinsics.checkNotNullParameter(str, "participantId");
                            this.participantId = str;
                            this.primary = z;
                            this.age = i;
                            this.infantSittingWithAdult = z2;
                        }

                        public static /* synthetic */ ParticipantDto copy$default(ParticipantDto participantDto, String str, boolean z, int i, boolean z2, int i2, Object obj) {
                            if ((i2 & 1) != 0) {
                                str = participantDto.participantId;
                            }
                            if ((i2 & 2) != 0) {
                                z = participantDto.primary;
                            }
                            if ((i2 & 4) != 0) {
                                i = participantDto.age;
                            }
                            if ((i2 & 8) != 0) {
                                z2 = participantDto.infantSittingWithAdult;
                            }
                            return participantDto.copy(str, z, i, z2);
                        }

                        @NotNull
                        /* JADX INFO: renamed from: component1, reason: from getter */
                        public final String getParticipantId() {
                            return this.participantId;
                        }

                        /* JADX INFO: renamed from: component2, reason: from getter */
                        public final boolean getPrimary() {
                            return this.primary;
                        }

                        /* JADX INFO: renamed from: component3, reason: from getter */
                        public final int getAge() {
                            return this.age;
                        }

                        /* JADX INFO: renamed from: component4, reason: from getter */
                        public final boolean getInfantSittingWithAdult() {
                            return this.infantSittingWithAdult;
                        }

                        @NotNull
                        public final ParticipantDto copy(@NotNull String participantId, boolean primary, int age, boolean infantSittingWithAdult) {
                            Intrinsics.checkNotNullParameter(participantId, "participantId");
                            return new ParticipantDto(participantId, primary, age, infantSittingWithAdult);
                        }

                        public boolean equals(@Nullable Object other) {
                            if (this == other) {
                                return true;
                            }
                            if (!(other instanceof ParticipantDto)) {
                                return false;
                            }
                            ParticipantDto participantDto = (ParticipantDto) other;
                            return Intrinsics.areEqual(this.participantId, participantDto.participantId) && this.primary == participantDto.primary && this.age == participantDto.age && this.infantSittingWithAdult == participantDto.infantSittingWithAdult;
                        }

                        public final int getAge() {
                            return this.age;
                        }

                        public final boolean getInfantSittingWithAdult() {
                            return this.infantSittingWithAdult;
                        }

                        @NotNull
                        public final String getParticipantId() {
                            return this.participantId;
                        }

                        public final boolean getPrimary() {
                            return this.primary;
                        }

                        public int hashCode() {
                            return (((((this.participantId.hashCode() * 31) + Boolean.hashCode(this.primary)) * 31) + Integer.hashCode(this.age)) * 31) + Boolean.hashCode(this.infantSittingWithAdult);
                        }

                        @NotNull
                        public String toString() {
                            return "ParticipantDto(participantId=" + this.participantId + ", primary=" + this.primary + ", age=" + this.age + ", infantSittingWithAdult=" + this.infantSittingWithAdult + ")";
                        }
                    }

                    public EntryDto(@NotNull HashMap<String, LinkDto> map, @NotNull ParticipantDto participantDto) {
                        Intrinsics.checkNotNullParameter(map, "links");
                        Intrinsics.checkNotNullParameter(participantDto, "participant");
                        this.links = map;
                        this.participant = participantDto;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static /* synthetic */ EntryDto copy$default(EntryDto entryDto, HashMap map, ParticipantDto participantDto, int i, Object obj) {
                        if ((i & 1) != 0) {
                            map = entryDto.links;
                        }
                        if ((i & 2) != 0) {
                            participantDto = entryDto.participant;
                        }
                        return entryDto.copy(map, participantDto);
                    }

                    @NotNull
                    public final HashMap<String, LinkDto> component1() {
                        return this.links;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component2, reason: from getter */
                    public final ParticipantDto getParticipant() {
                        return this.participant;
                    }

                    @NotNull
                    public final EntryDto copy(@NotNull HashMap<String, LinkDto> links, @NotNull ParticipantDto participant) {
                        Intrinsics.checkNotNullParameter(links, "links");
                        Intrinsics.checkNotNullParameter(participant, "participant");
                        return new EntryDto(links, participant);
                    }

                    public boolean equals(@Nullable Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof EntryDto)) {
                            return false;
                        }
                        EntryDto entryDto = (EntryDto) other;
                        return Intrinsics.areEqual(this.links, entryDto.links) && Intrinsics.areEqual(this.participant, entryDto.participant);
                    }

                    @NotNull
                    public final HashMap<String, LinkDto> getLinks() {
                        return this.links;
                    }

                    @NotNull
                    public final ParticipantDto getParticipant() {
                        return this.participant;
                    }

                    public int hashCode() {
                        return (this.links.hashCode() * 31) + this.participant.hashCode();
                    }

                    @NotNull
                    public String toString() {
                        return "EntryDto(links=" + this.links + ", participant=" + this.participant + ")";
                    }
                }

                public ParticipantsDto(@NotNull HashMap<String, LinkDto> map, int i, int i2, int i3, @NotNull List<EntryDto> list) {
                    Intrinsics.checkNotNullParameter(map, "links");
                    Intrinsics.checkNotNullParameter(list, "entries");
                    this.links = map;
                    this.offset = i;
                    this.limit = i2;
                    this.total = i3;
                    this.entries = list;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ ParticipantsDto copy$default(ParticipantsDto participantsDto, HashMap map, int i, int i2, int i3, List list, int i4, Object obj) {
                    if ((i4 & 1) != 0) {
                        map = participantsDto.links;
                    }
                    if ((i4 & 2) != 0) {
                        i = participantsDto.offset;
                    }
                    if ((i4 & 4) != 0) {
                        i2 = participantsDto.limit;
                    }
                    if ((i4 & 8) != 0) {
                        i3 = participantsDto.total;
                    }
                    if ((i4 & 16) != 0) {
                        list = participantsDto.entries;
                    }
                    List list2 = list;
                    int i5 = i2;
                    return participantsDto.copy(map, i, i5, i3, list2);
                }

                @NotNull
                public final HashMap<String, LinkDto> component1() {
                    return this.links;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final int getOffset() {
                    return this.offset;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final int getLimit() {
                    return this.limit;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final int getTotal() {
                    return this.total;
                }

                @NotNull
                public final List<EntryDto> component5() {
                    return this.entries;
                }

                @NotNull
                public final ParticipantsDto copy(@NotNull HashMap<String, LinkDto> links, int offset, int limit, int total, @NotNull List<EntryDto> entries) {
                    Intrinsics.checkNotNullParameter(links, "links");
                    Intrinsics.checkNotNullParameter(entries, "entries");
                    return new ParticipantsDto(links, offset, limit, total, entries);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ParticipantsDto)) {
                        return false;
                    }
                    ParticipantsDto participantsDto = (ParticipantsDto) other;
                    return Intrinsics.areEqual(this.links, participantsDto.links) && this.offset == participantsDto.offset && this.limit == participantsDto.limit && this.total == participantsDto.total && Intrinsics.areEqual(this.entries, participantsDto.entries);
                }

                @NotNull
                public final List<EntryDto> getEntries() {
                    return this.entries;
                }

                public final int getLimit() {
                    return this.limit;
                }

                @NotNull
                public final HashMap<String, LinkDto> getLinks() {
                    return this.links;
                }

                public final int getOffset() {
                    return this.offset;
                }

                public final int getTotal() {
                    return this.total;
                }

                public int hashCode() {
                    return (((((((this.links.hashCode() * 31) + Integer.hashCode(this.offset)) * 31) + Integer.hashCode(this.limit)) * 31) + Integer.hashCode(this.total)) * 31) + this.entries.hashCode();
                }

                @NotNull
                public String toString() {
                    return "ParticipantsDto(links=" + this.links + ", offset=" + this.offset + ", limit=" + this.limit + ", total=" + this.total + ", entries=" + this.entries + ")";
                }
            }

            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$PricingDto;", "", "totalPrice", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$PricingDto$TotalPriceDto;", "<init>", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$PricingDto$TotalPriceDto;)V", "getTotalPrice", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$PricingDto$TotalPriceDto;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "TotalPriceDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class PricingDto {

                @NotNull
                private final TotalPriceDto totalPrice;

                @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$PricingDto$TotalPriceDto;", "", "subtotal", "", "tax", "gratuity", "total", "currency", "Lcom/disney/wdpro/bookingservices/model/Currency;", "taxIncluded", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/Currency;Z)V", "getSubtotal", "()Ljava/lang/String;", "getTax", "getGratuity", "getTotal", "getCurrency", "()Lcom/disney/wdpro/bookingservices/model/Currency;", "getTaxIncluded", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final /* data */ class TotalPriceDto {

                    @NotNull
                    private final Currency currency;

                    @NotNull
                    private final String gratuity;

                    @NotNull
                    private final String subtotal;

                    @NotNull
                    private final String tax;
                    private final boolean taxIncluded;

                    @NotNull
                    private final String total;

                    public TotalPriceDto(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Currency currency, boolean z) {
                        Intrinsics.checkNotNullParameter(str, "subtotal");
                        Intrinsics.checkNotNullParameter(str2, "tax");
                        Intrinsics.checkNotNullParameter(str3, "gratuity");
                        Intrinsics.checkNotNullParameter(str4, "total");
                        Intrinsics.checkNotNullParameter(currency, "currency");
                        this.subtotal = str;
                        this.tax = str2;
                        this.gratuity = str3;
                        this.total = str4;
                        this.currency = currency;
                        this.taxIncluded = z;
                    }

                    public static /* synthetic */ TotalPriceDto copy$default(TotalPriceDto totalPriceDto, String str, String str2, String str3, String str4, Currency currency, boolean z, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = totalPriceDto.subtotal;
                        }
                        if ((i & 2) != 0) {
                            str2 = totalPriceDto.tax;
                        }
                        if ((i & 4) != 0) {
                            str3 = totalPriceDto.gratuity;
                        }
                        if ((i & 8) != 0) {
                            str4 = totalPriceDto.total;
                        }
                        if ((i & 16) != 0) {
                            currency = totalPriceDto.currency;
                        }
                        if ((i & 32) != 0) {
                            z = totalPriceDto.taxIncluded;
                        }
                        Currency currency2 = currency;
                        boolean z2 = z;
                        return totalPriceDto.copy(str, str2, str3, str4, currency2, z2);
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final String getSubtotal() {
                        return this.subtotal;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component2, reason: from getter */
                    public final String getTax() {
                        return this.tax;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component3, reason: from getter */
                    public final String getGratuity() {
                        return this.gratuity;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component4, reason: from getter */
                    public final String getTotal() {
                        return this.total;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component5, reason: from getter */
                    public final Currency getCurrency() {
                        return this.currency;
                    }

                    /* JADX INFO: renamed from: component6, reason: from getter */
                    public final boolean getTaxIncluded() {
                        return this.taxIncluded;
                    }

                    @NotNull
                    public final TotalPriceDto copy(@NotNull String subtotal, @NotNull String tax, @NotNull String gratuity, @NotNull String total, @NotNull Currency currency, boolean taxIncluded) {
                        Intrinsics.checkNotNullParameter(subtotal, "subtotal");
                        Intrinsics.checkNotNullParameter(tax, "tax");
                        Intrinsics.checkNotNullParameter(gratuity, "gratuity");
                        Intrinsics.checkNotNullParameter(total, "total");
                        Intrinsics.checkNotNullParameter(currency, "currency");
                        return new TotalPriceDto(subtotal, tax, gratuity, total, currency, taxIncluded);
                    }

                    public boolean equals(@Nullable Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof TotalPriceDto)) {
                            return false;
                        }
                        TotalPriceDto totalPriceDto = (TotalPriceDto) other;
                        return Intrinsics.areEqual(this.subtotal, totalPriceDto.subtotal) && Intrinsics.areEqual(this.tax, totalPriceDto.tax) && Intrinsics.areEqual(this.gratuity, totalPriceDto.gratuity) && Intrinsics.areEqual(this.total, totalPriceDto.total) && this.currency == totalPriceDto.currency && this.taxIncluded == totalPriceDto.taxIncluded;
                    }

                    @NotNull
                    public final Currency getCurrency() {
                        return this.currency;
                    }

                    @NotNull
                    public final String getGratuity() {
                        return this.gratuity;
                    }

                    @NotNull
                    public final String getSubtotal() {
                        return this.subtotal;
                    }

                    @NotNull
                    public final String getTax() {
                        return this.tax;
                    }

                    public final boolean getTaxIncluded() {
                        return this.taxIncluded;
                    }

                    @NotNull
                    public final String getTotal() {
                        return this.total;
                    }

                    public int hashCode() {
                        return (((((((((this.subtotal.hashCode() * 31) + this.tax.hashCode()) * 31) + this.gratuity.hashCode()) * 31) + this.total.hashCode()) * 31) + this.currency.hashCode()) * 31) + Boolean.hashCode(this.taxIncluded);
                    }

                    @NotNull
                    public String toString() {
                        return "TotalPriceDto(subtotal=" + this.subtotal + ", tax=" + this.tax + ", gratuity=" + this.gratuity + ", total=" + this.total + ", currency=" + this.currency + ", taxIncluded=" + this.taxIncluded + ")";
                    }
                }

                public PricingDto(@NotNull TotalPriceDto totalPriceDto) {
                    Intrinsics.checkNotNullParameter(totalPriceDto, "totalPrice");
                    this.totalPrice = totalPriceDto;
                }

                public static /* synthetic */ PricingDto copy$default(PricingDto pricingDto, TotalPriceDto totalPriceDto, int i, Object obj) {
                    if ((i & 1) != 0) {
                        totalPriceDto = pricingDto.totalPrice;
                    }
                    return pricingDto.copy(totalPriceDto);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final TotalPriceDto getTotalPrice() {
                    return this.totalPrice;
                }

                @NotNull
                public final PricingDto copy(@NotNull TotalPriceDto totalPrice) {
                    Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
                    return new PricingDto(totalPrice);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof PricingDto) && Intrinsics.areEqual(this.totalPrice, ((PricingDto) other).totalPrice);
                }

                @NotNull
                public final TotalPriceDto getTotalPrice() {
                    return this.totalPrice;
                }

                public int hashCode() {
                    return this.totalPrice.hashCode();
                }

                @NotNull
                public String toString() {
                    return "PricingDto(totalPrice=" + this.totalPrice + ")";
                }
            }

            public EntryDto(@NotNull HashMap<String, LinkDto> map, @NotNull String str, @NotNull ComponentsDto componentsDto, @NotNull String str2, @NotNull PricingDto pricingDto, @NotNull String str3, @Nullable String str4, @NotNull GuestInfoFormDto guestInfoFormDto, @NotNull ParticipantsDto participantsDto, @NotNull EntitlementAssignmentDto entitlementAssignmentDto, boolean z, int i, @Nullable List<String> list, @Nullable List<String> list2) {
                Intrinsics.checkNotNullParameter(map, "links");
                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                Intrinsics.checkNotNullParameter(componentsDto, "components");
                Intrinsics.checkNotNullParameter(str2, "confirmationNumber");
                Intrinsics.checkNotNullParameter(pricingDto, "pricing");
                Intrinsics.checkNotNullParameter(str3, "status");
                Intrinsics.checkNotNullParameter(guestInfoFormDto, "guestInfoForm");
                Intrinsics.checkNotNullParameter(participantsDto, DineConstants.PARTICIPANTS);
                Intrinsics.checkNotNullParameter(entitlementAssignmentDto, "entitlementAssignment");
                this.links = map;
                this.type = str;
                this.components = componentsDto;
                this.confirmationNumber = str2;
                this.pricing = pricingDto;
                this.status = str3;
                this.discountGroup = str4;
                this.guestInfoForm = guestInfoFormDto;
                this.participants = participantsDto;
                this.entitlementAssignment = entitlementAssignmentDto;
                this.guestsEditable = z;
                this.timeToThaw = i;
                this.newEntitlementIds = list;
                this.entitlementIds = list2;
            }

            @NotNull
            public final HashMap<String, LinkDto> component1() {
                return this.links;
            }

            @NotNull
            /* JADX INFO: renamed from: component10, reason: from getter */
            public final EntitlementAssignmentDto getEntitlementAssignment() {
                return this.entitlementAssignment;
            }

            /* JADX INFO: renamed from: component11, reason: from getter */
            public final boolean getGuestsEditable() {
                return this.guestsEditable;
            }

            /* JADX INFO: renamed from: component12, reason: from getter */
            public final int getTimeToThaw() {
                return this.timeToThaw;
            }

            @Nullable
            public final List<String> component13() {
                return this.newEntitlementIds;
            }

            @Nullable
            public final List<String> component14() {
                return this.entitlementIds;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getType() {
                return this.type;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final ComponentsDto getComponents() {
                return this.components;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getConfirmationNumber() {
                return this.confirmationNumber;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final PricingDto getPricing() {
                return this.pricing;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getStatus() {
                return this.status;
            }

            @Nullable
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final String getDiscountGroup() {
                return this.discountGroup;
            }

            @NotNull
            /* JADX INFO: renamed from: component8, reason: from getter */
            public final GuestInfoFormDto getGuestInfoForm() {
                return this.guestInfoForm;
            }

            @NotNull
            /* JADX INFO: renamed from: component9, reason: from getter */
            public final ParticipantsDto getParticipants() {
                return this.participants;
            }

            @NotNull
            public final EntryDto copy(@NotNull HashMap<String, LinkDto> links, @NotNull String type, @NotNull ComponentsDto components, @NotNull String confirmationNumber, @NotNull PricingDto pricing, @NotNull String status, @Nullable String discountGroup, @NotNull GuestInfoFormDto guestInfoForm, @NotNull ParticipantsDto participants, @NotNull EntitlementAssignmentDto entitlementAssignment, boolean guestsEditable, int timeToThaw, @Nullable List<String> newEntitlementIds, @Nullable List<String> entitlementIds) {
                Intrinsics.checkNotNullParameter(links, "links");
                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                Intrinsics.checkNotNullParameter(components, "components");
                Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
                Intrinsics.checkNotNullParameter(pricing, "pricing");
                Intrinsics.checkNotNullParameter(status, "status");
                Intrinsics.checkNotNullParameter(guestInfoForm, "guestInfoForm");
                Intrinsics.checkNotNullParameter(participants, DineConstants.PARTICIPANTS);
                Intrinsics.checkNotNullParameter(entitlementAssignment, "entitlementAssignment");
                return new EntryDto(links, type, components, confirmationNumber, pricing, status, discountGroup, guestInfoForm, participants, entitlementAssignment, guestsEditable, timeToThaw, newEntitlementIds, entitlementIds);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof EntryDto)) {
                    return false;
                }
                EntryDto entryDto = (EntryDto) other;
                return Intrinsics.areEqual(this.links, entryDto.links) && Intrinsics.areEqual(this.type, entryDto.type) && Intrinsics.areEqual(this.components, entryDto.components) && Intrinsics.areEqual(this.confirmationNumber, entryDto.confirmationNumber) && Intrinsics.areEqual(this.pricing, entryDto.pricing) && Intrinsics.areEqual(this.status, entryDto.status) && Intrinsics.areEqual(this.discountGroup, entryDto.discountGroup) && Intrinsics.areEqual(this.guestInfoForm, entryDto.guestInfoForm) && Intrinsics.areEqual(this.participants, entryDto.participants) && Intrinsics.areEqual(this.entitlementAssignment, entryDto.entitlementAssignment) && this.guestsEditable == entryDto.guestsEditable && this.timeToThaw == entryDto.timeToThaw && Intrinsics.areEqual(this.newEntitlementIds, entryDto.newEntitlementIds) && Intrinsics.areEqual(this.entitlementIds, entryDto.entitlementIds);
            }

            @NotNull
            public final ComponentsDto getComponents() {
                return this.components;
            }

            @NotNull
            public final String getConfirmationNumber() {
                return this.confirmationNumber;
            }

            @Nullable
            public final String getDiscountGroup() {
                return this.discountGroup;
            }

            @NotNull
            public final EntitlementAssignmentDto getEntitlementAssignment() {
                return this.entitlementAssignment;
            }

            @Nullable
            public final List<String> getEntitlementIds() {
                return this.entitlementIds;
            }

            @NotNull
            public final GuestInfoFormDto getGuestInfoForm() {
                return this.guestInfoForm;
            }

            public final boolean getGuestsEditable() {
                return this.guestsEditable;
            }

            @NotNull
            public final HashMap<String, LinkDto> getLinks() {
                return this.links;
            }

            @Nullable
            public final List<String> getNewEntitlementIds() {
                return this.newEntitlementIds;
            }

            @NotNull
            public final ParticipantsDto getParticipants() {
                return this.participants;
            }

            @NotNull
            public final PricingDto getPricing() {
                return this.pricing;
            }

            @NotNull
            public final String getStatus() {
                return this.status;
            }

            public final int getTimeToThaw() {
                return this.timeToThaw;
            }

            @NotNull
            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                int iHashCode = ((((((((((this.links.hashCode() * 31) + this.type.hashCode()) * 31) + this.components.hashCode()) * 31) + this.confirmationNumber.hashCode()) * 31) + this.pricing.hashCode()) * 31) + this.status.hashCode()) * 31;
                String str = this.discountGroup;
                int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.guestInfoForm.hashCode()) * 31) + this.participants.hashCode()) * 31) + this.entitlementAssignment.hashCode()) * 31) + Boolean.hashCode(this.guestsEditable)) * 31) + Integer.hashCode(this.timeToThaw)) * 31;
                List<String> list = this.newEntitlementIds;
                int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
                List<String> list2 = this.entitlementIds;
                return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "EntryDto(links=" + this.links + ", type=" + this.type + ", components=" + this.components + ", confirmationNumber=" + this.confirmationNumber + ", pricing=" + this.pricing + ", status=" + this.status + ", discountGroup=" + this.discountGroup + ", guestInfoForm=" + this.guestInfoForm + ", participants=" + this.participants + ", entitlementAssignment=" + this.entitlementAssignment + ", guestsEditable=" + this.guestsEditable + ", timeToThaw=" + this.timeToThaw + ", newEntitlementIds=" + this.newEntitlementIds + ", entitlementIds=" + this.entitlementIds + ")";
            }
        }

        public OrderItemsDto(@NotNull HashMap<String, LinkDto> map, int i, int i2, int i3, @NotNull List<EntryDto> list) {
            Intrinsics.checkNotNullParameter(map, "links");
            Intrinsics.checkNotNullParameter(list, "entries");
            this.links = map;
            this.offset = i;
            this.limit = i2;
            this.total = i3;
            this.entries = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrderItemsDto copy$default(OrderItemsDto orderItemsDto, HashMap map, int i, int i2, int i3, List list, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                map = orderItemsDto.links;
            }
            if ((i4 & 2) != 0) {
                i = orderItemsDto.offset;
            }
            if ((i4 & 4) != 0) {
                i2 = orderItemsDto.limit;
            }
            if ((i4 & 8) != 0) {
                i3 = orderItemsDto.total;
            }
            if ((i4 & 16) != 0) {
                list = orderItemsDto.entries;
            }
            List list2 = list;
            int i5 = i2;
            return orderItemsDto.copy(map, i, i5, i3, list2);
        }

        @NotNull
        public final HashMap<String, LinkDto> component1() {
            return this.links;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getOffset() {
            return this.offset;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getLimit() {
            return this.limit;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getTotal() {
            return this.total;
        }

        @NotNull
        public final List<EntryDto> component5() {
            return this.entries;
        }

        @NotNull
        public final OrderItemsDto copy(@NotNull HashMap<String, LinkDto> links, int offset, int limit, int total, @NotNull List<EntryDto> entries) {
            Intrinsics.checkNotNullParameter(links, "links");
            Intrinsics.checkNotNullParameter(entries, "entries");
            return new OrderItemsDto(links, offset, limit, total, entries);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderItemsDto)) {
                return false;
            }
            OrderItemsDto orderItemsDto = (OrderItemsDto) other;
            return Intrinsics.areEqual(this.links, orderItemsDto.links) && this.offset == orderItemsDto.offset && this.limit == orderItemsDto.limit && this.total == orderItemsDto.total && Intrinsics.areEqual(this.entries, orderItemsDto.entries);
        }

        @NotNull
        public final List<EntryDto> getEntries() {
            return this.entries;
        }

        public final int getLimit() {
            return this.limit;
        }

        @NotNull
        public final HashMap<String, LinkDto> getLinks() {
            return this.links;
        }

        public final int getOffset() {
            return this.offset;
        }

        public final int getTotal() {
            return this.total;
        }

        public int hashCode() {
            return (((((((this.links.hashCode() * 31) + Integer.hashCode(this.offset)) * 31) + Integer.hashCode(this.limit)) * 31) + Integer.hashCode(this.total)) * 31) + this.entries.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrderItemsDto(links=" + this.links + ", offset=" + this.offset + ", limit=" + this.limit + ", total=" + this.total + ", entries=" + this.entries + ")";
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u000234Bm\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\u0004HÆ\u0003J\t\u0010)\u001a\u00020\u000eHÆ\u0003J\t\u0010*\u001a\u00020\u0010HÆ\u0003J\t\u0010+\u001a\u00020\u0010HÆ\u0003J\t\u0010,\u001a\u00020\u0010HÆ\u0003J\u0081\u0001\u0010-\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0010HÆ\u0001J\u0013\u0010.\u001a\u00020\u00102\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\u0012\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!¨\u00065"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$PaymentDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", "paymentCard", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$PaymentDto$PaymentCardDto;", "billingEmail", "billingPhone", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$PaymentDto$BillingPhoneDto;", "amount", "currency", "Lcom/disney/wdpro/bookingservices/model/Currency;", "applied", "", "diningPlanUsed", "visaCheckoutPayment", "<init>", "(Ljava/util/HashMap;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$PaymentDto$PaymentCardDto;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$PaymentDto$BillingPhoneDto;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/Currency;ZZZ)V", "getLinks", "()Ljava/util/HashMap;", "getPaymentCard", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$PaymentDto$PaymentCardDto;", "getBillingEmail", "()Ljava/lang/String;", "getBillingPhone", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$PaymentDto$BillingPhoneDto;", "getAmount", "getCurrency", "()Lcom/disney/wdpro/bookingservices/model/Currency;", "getApplied", "()Z", "getDiningPlanUsed", "getVisaCheckoutPayment", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "BillingPhoneDto", "PaymentCardDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PaymentDto {

        @NotNull
        private final String amount;
        private final boolean applied;

        @Nullable
        private final String billingEmail;

        @NotNull
        private final BillingPhoneDto billingPhone;

        @NotNull
        private final Currency currency;
        private final boolean diningPlanUsed;

        @NotNull
        private final HashMap<String, LinkDto> links;

        @NotNull
        private final PaymentCardDto paymentCard;
        private final boolean visaCheckoutPayment;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$PaymentDto$BillingPhoneDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "number", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getNumber", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class BillingPhoneDto {

            @NotNull
            private final String number;

            @NotNull
            private final String type;

            public BillingPhoneDto(@NotNull String str, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                Intrinsics.checkNotNullParameter(str2, "number");
                this.type = str;
                this.number = str2;
            }

            public static /* synthetic */ BillingPhoneDto copy$default(BillingPhoneDto billingPhoneDto, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = billingPhoneDto.type;
                }
                if ((i & 2) != 0) {
                    str2 = billingPhoneDto.number;
                }
                return billingPhoneDto.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getType() {
                return this.type;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getNumber() {
                return this.number;
            }

            @NotNull
            public final BillingPhoneDto copy(@NotNull String type, @NotNull String number) {
                Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                Intrinsics.checkNotNullParameter(number, "number");
                return new BillingPhoneDto(type, number);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof BillingPhoneDto)) {
                    return false;
                }
                BillingPhoneDto billingPhoneDto = (BillingPhoneDto) other;
                return Intrinsics.areEqual(this.type, billingPhoneDto.type) && Intrinsics.areEqual(this.number, billingPhoneDto.number);
            }

            @NotNull
            public final String getNumber() {
                return this.number;
            }

            @NotNull
            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                return (this.type.hashCode() * 31) + this.number.hashCode();
            }

            @NotNull
            public String toString() {
                return "BillingPhoneDto(type=" + this.type + ", number=" + this.number + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\b\u0086\b\u0018\u00002\u00020\u0001:\u000245B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\t\u0010,\u001a\u00020\u000fHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003Jw\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u00100\u001a\u00020\r2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0007HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u00066"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$PaymentDto$PaymentCardDto;", "", "cardType", "", "cardSubType", "maskedCardNumber", "expirationMonth", "", "expirationYear", "billingName", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$PaymentDto$PaymentCardDto$BillingNameDto;", "cardholderName", "useCardForIncidentals", "", "billingAddress", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$PaymentDto$PaymentCardDto$BillingAddressDto;", "storedPayment", "cardNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$PaymentDto$PaymentCardDto$BillingNameDto;Ljava/lang/String;ZLcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$PaymentDto$PaymentCardDto$BillingAddressDto;ZLjava/lang/String;)V", "getCardType", "()Ljava/lang/String;", "getCardSubType", "getMaskedCardNumber", "getExpirationMonth", "()I", "getExpirationYear", "getBillingName", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$PaymentDto$PaymentCardDto$BillingNameDto;", "getCardholderName", "getUseCardForIncidentals", "()Z", "getBillingAddress", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$PaymentDto$PaymentCardDto$BillingAddressDto;", "getStoredPayment", "getCardNumber", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "BillingAddressDto", "BillingNameDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PaymentCardDto {

            @NotNull
            private final BillingAddressDto billingAddress;

            @NotNull
            private final BillingNameDto billingName;

            @NotNull
            private final String cardNumber;

            @NotNull
            private final String cardSubType;

            @NotNull
            private final String cardType;

            @NotNull
            private final String cardholderName;
            private final int expirationMonth;
            private final int expirationYear;

            @NotNull
            private final String maskedCardNumber;
            private final boolean storedPayment;
            private final boolean useCardForIncidentals;

            @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$PaymentDto$PaymentCardDto$BillingAddressDto;", "", "readOnly", "", "line1", "", "city", "stateOrProvince", "postalCode", "country", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReadOnly", "()Z", "getLine1", "()Ljava/lang/String;", "getCity", "getStateOrProvince", "getPostalCode", "getCountry", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class BillingAddressDto {

                @NotNull
                private final String city;

                @NotNull
                private final String country;

                @NotNull
                private final String line1;

                @NotNull
                private final String postalCode;
                private final boolean readOnly;

                @NotNull
                private final String stateOrProvince;

                public BillingAddressDto(boolean z, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
                    Intrinsics.checkNotNullParameter(str, "line1");
                    Intrinsics.checkNotNullParameter(str2, "city");
                    Intrinsics.checkNotNullParameter(str3, "stateOrProvince");
                    Intrinsics.checkNotNullParameter(str4, "postalCode");
                    Intrinsics.checkNotNullParameter(str5, "country");
                    this.readOnly = z;
                    this.line1 = str;
                    this.city = str2;
                    this.stateOrProvince = str3;
                    this.postalCode = str4;
                    this.country = str5;
                }

                public static /* synthetic */ BillingAddressDto copy$default(BillingAddressDto billingAddressDto, boolean z, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
                    if ((i & 1) != 0) {
                        z = billingAddressDto.readOnly;
                    }
                    if ((i & 2) != 0) {
                        str = billingAddressDto.line1;
                    }
                    if ((i & 4) != 0) {
                        str2 = billingAddressDto.city;
                    }
                    if ((i & 8) != 0) {
                        str3 = billingAddressDto.stateOrProvince;
                    }
                    if ((i & 16) != 0) {
                        str4 = billingAddressDto.postalCode;
                    }
                    if ((i & 32) != 0) {
                        str5 = billingAddressDto.country;
                    }
                    String str6 = str4;
                    String str7 = str5;
                    return billingAddressDto.copy(z, str, str2, str3, str6, str7);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final boolean getReadOnly() {
                    return this.readOnly;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getLine1() {
                    return this.line1;
                }

                @NotNull
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getCity() {
                    return this.city;
                }

                @NotNull
                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getStateOrProvince() {
                    return this.stateOrProvince;
                }

                @NotNull
                /* JADX INFO: renamed from: component5, reason: from getter */
                public final String getPostalCode() {
                    return this.postalCode;
                }

                @NotNull
                /* JADX INFO: renamed from: component6, reason: from getter */
                public final String getCountry() {
                    return this.country;
                }

                @NotNull
                public final BillingAddressDto copy(boolean readOnly, @NotNull String line1, @NotNull String city, @NotNull String stateOrProvince, @NotNull String postalCode, @NotNull String country) {
                    Intrinsics.checkNotNullParameter(line1, "line1");
                    Intrinsics.checkNotNullParameter(city, "city");
                    Intrinsics.checkNotNullParameter(stateOrProvince, "stateOrProvince");
                    Intrinsics.checkNotNullParameter(postalCode, "postalCode");
                    Intrinsics.checkNotNullParameter(country, "country");
                    return new BillingAddressDto(readOnly, line1, city, stateOrProvince, postalCode, country);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof BillingAddressDto)) {
                        return false;
                    }
                    BillingAddressDto billingAddressDto = (BillingAddressDto) other;
                    return this.readOnly == billingAddressDto.readOnly && Intrinsics.areEqual(this.line1, billingAddressDto.line1) && Intrinsics.areEqual(this.city, billingAddressDto.city) && Intrinsics.areEqual(this.stateOrProvince, billingAddressDto.stateOrProvince) && Intrinsics.areEqual(this.postalCode, billingAddressDto.postalCode) && Intrinsics.areEqual(this.country, billingAddressDto.country);
                }

                @NotNull
                public final String getCity() {
                    return this.city;
                }

                @NotNull
                public final String getCountry() {
                    return this.country;
                }

                @NotNull
                public final String getLine1() {
                    return this.line1;
                }

                @NotNull
                public final String getPostalCode() {
                    return this.postalCode;
                }

                public final boolean getReadOnly() {
                    return this.readOnly;
                }

                @NotNull
                public final String getStateOrProvince() {
                    return this.stateOrProvince;
                }

                public int hashCode() {
                    return (((((((((Boolean.hashCode(this.readOnly) * 31) + this.line1.hashCode()) * 31) + this.city.hashCode()) * 31) + this.stateOrProvince.hashCode()) * 31) + this.postalCode.hashCode()) * 31) + this.country.hashCode();
                }

                @NotNull
                public String toString() {
                    return "BillingAddressDto(readOnly=" + this.readOnly + ", line1=" + this.line1 + ", city=" + this.city + ", stateOrProvince=" + this.stateOrProvince + ", postalCode=" + this.postalCode + ", country=" + this.country + ")";
                }
            }

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$PaymentDto$PaymentCardDto$BillingNameDto;", "", "firstName", "", "lastName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFirstName", "()Ljava/lang/String;", "getLastName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class BillingNameDto {

                @NotNull
                private final String firstName;

                @NotNull
                private final String lastName;

                public BillingNameDto(@NotNull String str, @NotNull String str2) {
                    Intrinsics.checkNotNullParameter(str, "firstName");
                    Intrinsics.checkNotNullParameter(str2, "lastName");
                    this.firstName = str;
                    this.lastName = str2;
                }

                public static /* synthetic */ BillingNameDto copy$default(BillingNameDto billingNameDto, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = billingNameDto.firstName;
                    }
                    if ((i & 2) != 0) {
                        str2 = billingNameDto.lastName;
                    }
                    return billingNameDto.copy(str, str2);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getFirstName() {
                    return this.firstName;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getLastName() {
                    return this.lastName;
                }

                @NotNull
                public final BillingNameDto copy(@NotNull String firstName, @NotNull String lastName) {
                    Intrinsics.checkNotNullParameter(firstName, "firstName");
                    Intrinsics.checkNotNullParameter(lastName, "lastName");
                    return new BillingNameDto(firstName, lastName);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof BillingNameDto)) {
                        return false;
                    }
                    BillingNameDto billingNameDto = (BillingNameDto) other;
                    return Intrinsics.areEqual(this.firstName, billingNameDto.firstName) && Intrinsics.areEqual(this.lastName, billingNameDto.lastName);
                }

                @NotNull
                public final String getFirstName() {
                    return this.firstName;
                }

                @NotNull
                public final String getLastName() {
                    return this.lastName;
                }

                public int hashCode() {
                    return (this.firstName.hashCode() * 31) + this.lastName.hashCode();
                }

                @NotNull
                public String toString() {
                    return "BillingNameDto(firstName=" + this.firstName + ", lastName=" + this.lastName + ")";
                }
            }

            public PaymentCardDto(@NotNull String str, @NotNull String str2, @NotNull String str3, int i, int i2, @NotNull BillingNameDto billingNameDto, @NotNull String str4, boolean z, @NotNull BillingAddressDto billingAddressDto, boolean z2, @NotNull String str5) {
                Intrinsics.checkNotNullParameter(str, "cardType");
                Intrinsics.checkNotNullParameter(str2, "cardSubType");
                Intrinsics.checkNotNullParameter(str3, "maskedCardNumber");
                Intrinsics.checkNotNullParameter(billingNameDto, "billingName");
                Intrinsics.checkNotNullParameter(str4, "cardholderName");
                Intrinsics.checkNotNullParameter(billingAddressDto, "billingAddress");
                Intrinsics.checkNotNullParameter(str5, "cardNumber");
                this.cardType = str;
                this.cardSubType = str2;
                this.maskedCardNumber = str3;
                this.expirationMonth = i;
                this.expirationYear = i2;
                this.billingName = billingNameDto;
                this.cardholderName = str4;
                this.useCardForIncidentals = z;
                this.billingAddress = billingAddressDto;
                this.storedPayment = z2;
                this.cardNumber = str5;
            }

            public static /* synthetic */ PaymentCardDto copy$default(PaymentCardDto paymentCardDto, String str, String str2, String str3, int i, int i2, BillingNameDto billingNameDto, String str4, boolean z, BillingAddressDto billingAddressDto, boolean z2, String str5, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = paymentCardDto.cardType;
                }
                if ((i3 & 2) != 0) {
                    str2 = paymentCardDto.cardSubType;
                }
                if ((i3 & 4) != 0) {
                    str3 = paymentCardDto.maskedCardNumber;
                }
                if ((i3 & 8) != 0) {
                    i = paymentCardDto.expirationMonth;
                }
                if ((i3 & 16) != 0) {
                    i2 = paymentCardDto.expirationYear;
                }
                if ((i3 & 32) != 0) {
                    billingNameDto = paymentCardDto.billingName;
                }
                if ((i3 & 64) != 0) {
                    str4 = paymentCardDto.cardholderName;
                }
                if ((i3 & 128) != 0) {
                    z = paymentCardDto.useCardForIncidentals;
                }
                if ((i3 & 256) != 0) {
                    billingAddressDto = paymentCardDto.billingAddress;
                }
                if ((i3 & 512) != 0) {
                    z2 = paymentCardDto.storedPayment;
                }
                if ((i3 & 1024) != 0) {
                    str5 = paymentCardDto.cardNumber;
                }
                boolean z3 = z2;
                String str6 = str5;
                boolean z4 = z;
                BillingAddressDto billingAddressDto2 = billingAddressDto;
                BillingNameDto billingNameDto2 = billingNameDto;
                String str7 = str4;
                int i4 = i2;
                String str8 = str3;
                return paymentCardDto.copy(str, str2, str8, i, i4, billingNameDto2, str7, z4, billingAddressDto2, z3, str6);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCardType() {
                return this.cardType;
            }

            /* JADX INFO: renamed from: component10, reason: from getter */
            public final boolean getStoredPayment() {
                return this.storedPayment;
            }

            @NotNull
            /* JADX INFO: renamed from: component11, reason: from getter */
            public final String getCardNumber() {
                return this.cardNumber;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getCardSubType() {
                return this.cardSubType;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getMaskedCardNumber() {
                return this.maskedCardNumber;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final int getExpirationMonth() {
                return this.expirationMonth;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final int getExpirationYear() {
                return this.expirationYear;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final BillingNameDto getBillingName() {
                return this.billingName;
            }

            @NotNull
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final String getCardholderName() {
                return this.cardholderName;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final boolean getUseCardForIncidentals() {
                return this.useCardForIncidentals;
            }

            @NotNull
            /* JADX INFO: renamed from: component9, reason: from getter */
            public final BillingAddressDto getBillingAddress() {
                return this.billingAddress;
            }

            @NotNull
            public final PaymentCardDto copy(@NotNull String cardType, @NotNull String cardSubType, @NotNull String maskedCardNumber, int expirationMonth, int expirationYear, @NotNull BillingNameDto billingName, @NotNull String cardholderName, boolean useCardForIncidentals, @NotNull BillingAddressDto billingAddress, boolean storedPayment, @NotNull String cardNumber) {
                Intrinsics.checkNotNullParameter(cardType, "cardType");
                Intrinsics.checkNotNullParameter(cardSubType, "cardSubType");
                Intrinsics.checkNotNullParameter(maskedCardNumber, "maskedCardNumber");
                Intrinsics.checkNotNullParameter(billingName, "billingName");
                Intrinsics.checkNotNullParameter(cardholderName, "cardholderName");
                Intrinsics.checkNotNullParameter(billingAddress, "billingAddress");
                Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
                return new PaymentCardDto(cardType, cardSubType, maskedCardNumber, expirationMonth, expirationYear, billingName, cardholderName, useCardForIncidentals, billingAddress, storedPayment, cardNumber);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PaymentCardDto)) {
                    return false;
                }
                PaymentCardDto paymentCardDto = (PaymentCardDto) other;
                return Intrinsics.areEqual(this.cardType, paymentCardDto.cardType) && Intrinsics.areEqual(this.cardSubType, paymentCardDto.cardSubType) && Intrinsics.areEqual(this.maskedCardNumber, paymentCardDto.maskedCardNumber) && this.expirationMonth == paymentCardDto.expirationMonth && this.expirationYear == paymentCardDto.expirationYear && Intrinsics.areEqual(this.billingName, paymentCardDto.billingName) && Intrinsics.areEqual(this.cardholderName, paymentCardDto.cardholderName) && this.useCardForIncidentals == paymentCardDto.useCardForIncidentals && Intrinsics.areEqual(this.billingAddress, paymentCardDto.billingAddress) && this.storedPayment == paymentCardDto.storedPayment && Intrinsics.areEqual(this.cardNumber, paymentCardDto.cardNumber);
            }

            @NotNull
            public final BillingAddressDto getBillingAddress() {
                return this.billingAddress;
            }

            @NotNull
            public final BillingNameDto getBillingName() {
                return this.billingName;
            }

            @NotNull
            public final String getCardNumber() {
                return this.cardNumber;
            }

            @NotNull
            public final String getCardSubType() {
                return this.cardSubType;
            }

            @NotNull
            public final String getCardType() {
                return this.cardType;
            }

            @NotNull
            public final String getCardholderName() {
                return this.cardholderName;
            }

            public final int getExpirationMonth() {
                return this.expirationMonth;
            }

            public final int getExpirationYear() {
                return this.expirationYear;
            }

            @NotNull
            public final String getMaskedCardNumber() {
                return this.maskedCardNumber;
            }

            public final boolean getStoredPayment() {
                return this.storedPayment;
            }

            public final boolean getUseCardForIncidentals() {
                return this.useCardForIncidentals;
            }

            public int hashCode() {
                return (((((((((((((((((((this.cardType.hashCode() * 31) + this.cardSubType.hashCode()) * 31) + this.maskedCardNumber.hashCode()) * 31) + Integer.hashCode(this.expirationMonth)) * 31) + Integer.hashCode(this.expirationYear)) * 31) + this.billingName.hashCode()) * 31) + this.cardholderName.hashCode()) * 31) + Boolean.hashCode(this.useCardForIncidentals)) * 31) + this.billingAddress.hashCode()) * 31) + Boolean.hashCode(this.storedPayment)) * 31) + this.cardNumber.hashCode();
            }

            @NotNull
            public String toString() {
                return "PaymentCardDto(cardType=" + this.cardType + ", cardSubType=" + this.cardSubType + ", maskedCardNumber=" + this.maskedCardNumber + ", expirationMonth=" + this.expirationMonth + ", expirationYear=" + this.expirationYear + ", billingName=" + this.billingName + ", cardholderName=" + this.cardholderName + ", useCardForIncidentals=" + this.useCardForIncidentals + ", billingAddress=" + this.billingAddress + ", storedPayment=" + this.storedPayment + ", cardNumber=" + this.cardNumber + ")";
            }
        }

        public PaymentDto(@NotNull HashMap<String, LinkDto> map, @NotNull PaymentCardDto paymentCardDto, @Nullable String str, @NotNull BillingPhoneDto billingPhoneDto, @NotNull String str2, @NotNull Currency currency, boolean z, boolean z2, boolean z3) {
            Intrinsics.checkNotNullParameter(map, "links");
            Intrinsics.checkNotNullParameter(paymentCardDto, "paymentCard");
            Intrinsics.checkNotNullParameter(billingPhoneDto, "billingPhone");
            Intrinsics.checkNotNullParameter(str2, "amount");
            Intrinsics.checkNotNullParameter(currency, "currency");
            this.links = map;
            this.paymentCard = paymentCardDto;
            this.billingEmail = str;
            this.billingPhone = billingPhoneDto;
            this.amount = str2;
            this.currency = currency;
            this.applied = z;
            this.diningPlanUsed = z2;
            this.visaCheckoutPayment = z3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PaymentDto copy$default(PaymentDto paymentDto, HashMap map, PaymentCardDto paymentCardDto, String str, BillingPhoneDto billingPhoneDto, String str2, Currency currency, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                map = paymentDto.links;
            }
            if ((i & 2) != 0) {
                paymentCardDto = paymentDto.paymentCard;
            }
            if ((i & 4) != 0) {
                str = paymentDto.billingEmail;
            }
            if ((i & 8) != 0) {
                billingPhoneDto = paymentDto.billingPhone;
            }
            if ((i & 16) != 0) {
                str2 = paymentDto.amount;
            }
            if ((i & 32) != 0) {
                currency = paymentDto.currency;
            }
            if ((i & 64) != 0) {
                z = paymentDto.applied;
            }
            if ((i & 128) != 0) {
                z2 = paymentDto.diningPlanUsed;
            }
            if ((i & 256) != 0) {
                z3 = paymentDto.visaCheckoutPayment;
            }
            boolean z4 = z2;
            boolean z5 = z3;
            Currency currency2 = currency;
            boolean z6 = z;
            String str3 = str2;
            String str4 = str;
            return paymentDto.copy(map, paymentCardDto, str4, billingPhoneDto, str3, currency2, z6, z4, z5);
        }

        @NotNull
        public final HashMap<String, LinkDto> component1() {
            return this.links;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PaymentCardDto getPaymentCard() {
            return this.paymentCard;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBillingEmail() {
            return this.billingEmail;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final BillingPhoneDto getBillingPhone() {
            return this.billingPhone;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getAmount() {
            return this.amount;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Currency getCurrency() {
            return this.currency;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getApplied() {
            return this.applied;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getDiningPlanUsed() {
            return this.diningPlanUsed;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getVisaCheckoutPayment() {
            return this.visaCheckoutPayment;
        }

        @NotNull
        public final PaymentDto copy(@NotNull HashMap<String, LinkDto> links, @NotNull PaymentCardDto paymentCard, @Nullable String billingEmail, @NotNull BillingPhoneDto billingPhone, @NotNull String amount, @NotNull Currency currency, boolean applied, boolean diningPlanUsed, boolean visaCheckoutPayment) {
            Intrinsics.checkNotNullParameter(links, "links");
            Intrinsics.checkNotNullParameter(paymentCard, "paymentCard");
            Intrinsics.checkNotNullParameter(billingPhone, "billingPhone");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(currency, "currency");
            return new PaymentDto(links, paymentCard, billingEmail, billingPhone, amount, currency, applied, diningPlanUsed, visaCheckoutPayment);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentDto)) {
                return false;
            }
            PaymentDto paymentDto = (PaymentDto) other;
            return Intrinsics.areEqual(this.links, paymentDto.links) && Intrinsics.areEqual(this.paymentCard, paymentDto.paymentCard) && Intrinsics.areEqual(this.billingEmail, paymentDto.billingEmail) && Intrinsics.areEqual(this.billingPhone, paymentDto.billingPhone) && Intrinsics.areEqual(this.amount, paymentDto.amount) && this.currency == paymentDto.currency && this.applied == paymentDto.applied && this.diningPlanUsed == paymentDto.diningPlanUsed && this.visaCheckoutPayment == paymentDto.visaCheckoutPayment;
        }

        @NotNull
        public final String getAmount() {
            return this.amount;
        }

        public final boolean getApplied() {
            return this.applied;
        }

        @Nullable
        public final String getBillingEmail() {
            return this.billingEmail;
        }

        @NotNull
        public final BillingPhoneDto getBillingPhone() {
            return this.billingPhone;
        }

        @NotNull
        public final Currency getCurrency() {
            return this.currency;
        }

        public final boolean getDiningPlanUsed() {
            return this.diningPlanUsed;
        }

        @NotNull
        public final HashMap<String, LinkDto> getLinks() {
            return this.links;
        }

        @NotNull
        public final PaymentCardDto getPaymentCard() {
            return this.paymentCard;
        }

        public final boolean getVisaCheckoutPayment() {
            return this.visaCheckoutPayment;
        }

        public int hashCode() {
            int iHashCode = ((this.links.hashCode() * 31) + this.paymentCard.hashCode()) * 31;
            String str = this.billingEmail;
            return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.billingPhone.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.currency.hashCode()) * 31) + Boolean.hashCode(this.applied)) * 31) + Boolean.hashCode(this.diningPlanUsed)) * 31) + Boolean.hashCode(this.visaCheckoutPayment);
        }

        @NotNull
        public String toString() {
            return "PaymentDto(links=" + this.links + ", paymentCard=" + this.paymentCard + ", billingEmail=" + this.billingEmail + ", billingPhone=" + this.billingPhone + ", amount=" + this.amount + ", currency=" + this.currency + ", applied=" + this.applied + ", diningPlanUsed=" + this.diningPlanUsed + ", visaCheckoutPayment=" + this.visaCheckoutPayment + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$RemainingBalanceDto;", "", "total", "", "currency", "Lcom/disney/wdpro/bookingservices/model/Currency;", "taxIncluded", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/Currency;Z)V", "getTotal", "()Ljava/lang/String;", "getCurrency", "()Lcom/disney/wdpro/bookingservices/model/Currency;", "getTaxIncluded", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RemainingBalanceDto {

        @NotNull
        private final Currency currency;
        private final boolean taxIncluded;

        @NotNull
        private final String total;

        public RemainingBalanceDto(@NotNull String str, @NotNull Currency currency, boolean z) {
            Intrinsics.checkNotNullParameter(str, "total");
            Intrinsics.checkNotNullParameter(currency, "currency");
            this.total = str;
            this.currency = currency;
            this.taxIncluded = z;
        }

        public static /* synthetic */ RemainingBalanceDto copy$default(RemainingBalanceDto remainingBalanceDto, String str, Currency currency, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = remainingBalanceDto.total;
            }
            if ((i & 2) != 0) {
                currency = remainingBalanceDto.currency;
            }
            if ((i & 4) != 0) {
                z = remainingBalanceDto.taxIncluded;
            }
            return remainingBalanceDto.copy(str, currency, z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTotal() {
            return this.total;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Currency getCurrency() {
            return this.currency;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getTaxIncluded() {
            return this.taxIncluded;
        }

        @NotNull
        public final RemainingBalanceDto copy(@NotNull String total, @NotNull Currency currency, boolean taxIncluded) {
            Intrinsics.checkNotNullParameter(total, "total");
            Intrinsics.checkNotNullParameter(currency, "currency");
            return new RemainingBalanceDto(total, currency, taxIncluded);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RemainingBalanceDto)) {
                return false;
            }
            RemainingBalanceDto remainingBalanceDto = (RemainingBalanceDto) other;
            return Intrinsics.areEqual(this.total, remainingBalanceDto.total) && this.currency == remainingBalanceDto.currency && this.taxIncluded == remainingBalanceDto.taxIncluded;
        }

        @NotNull
        public final Currency getCurrency() {
            return this.currency;
        }

        public final boolean getTaxIncluded() {
            return this.taxIncluded;
        }

        @NotNull
        public final String getTotal() {
            return this.total;
        }

        public int hashCode() {
            return (((this.total.hashCode() * 31) + this.currency.hashCode()) * 31) + Boolean.hashCode(this.taxIncluded);
        }

        @NotNull
        public String toString() {
            return "RemainingBalanceDto(total=" + this.total + ", currency=" + this.currency + ", taxIncluded=" + this.taxIncluded + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$ShipToNameDto;", "", "prefix", "", "firstName", "lastName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPrefix", "()Ljava/lang/String;", "getFirstName", "getLastName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ShipToNameDto {

        @NotNull
        private final String firstName;

        @NotNull
        private final String lastName;

        @NotNull
        private final String prefix;

        public ShipToNameDto(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "prefix");
            Intrinsics.checkNotNullParameter(str2, "firstName");
            Intrinsics.checkNotNullParameter(str3, "lastName");
            this.prefix = str;
            this.firstName = str2;
            this.lastName = str3;
        }

        public static /* synthetic */ ShipToNameDto copy$default(ShipToNameDto shipToNameDto, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = shipToNameDto.prefix;
            }
            if ((i & 2) != 0) {
                str2 = shipToNameDto.firstName;
            }
            if ((i & 4) != 0) {
                str3 = shipToNameDto.lastName;
            }
            return shipToNameDto.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPrefix() {
            return this.prefix;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFirstName() {
            return this.firstName;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLastName() {
            return this.lastName;
        }

        @NotNull
        public final ShipToNameDto copy(@NotNull String prefix, @NotNull String firstName, @NotNull String lastName) {
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            Intrinsics.checkNotNullParameter(firstName, "firstName");
            Intrinsics.checkNotNullParameter(lastName, "lastName");
            return new ShipToNameDto(prefix, firstName, lastName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShipToNameDto)) {
                return false;
            }
            ShipToNameDto shipToNameDto = (ShipToNameDto) other;
            return Intrinsics.areEqual(this.prefix, shipToNameDto.prefix) && Intrinsics.areEqual(this.firstName, shipToNameDto.firstName) && Intrinsics.areEqual(this.lastName, shipToNameDto.lastName);
        }

        @NotNull
        public final String getFirstName() {
            return this.firstName;
        }

        @NotNull
        public final String getLastName() {
            return this.lastName;
        }

        @NotNull
        public final String getPrefix() {
            return this.prefix;
        }

        public int hashCode() {
            return (((this.prefix.hashCode() * 31) + this.firstName.hashCode()) * 31) + this.lastName.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShipToNameDto(prefix=" + this.prefix + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006#"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$ShippingAddressDto;", "", "readOnly", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "line1", "city", "stateOrProvince", "postalCode", "country", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReadOnly", "()Z", "getType", "()Ljava/lang/String;", "getLine1", "getCity", "getStateOrProvince", "getPostalCode", "getCountry", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ShippingAddressDto {

        @NotNull
        private final String city;

        @NotNull
        private final String country;

        @NotNull
        private final String line1;

        @NotNull
        private final String postalCode;
        private final boolean readOnly;

        @NotNull
        private final String stateOrProvince;

        @NotNull
        private final String type;

        public ShippingAddressDto(boolean z, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
            Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
            Intrinsics.checkNotNullParameter(str2, "line1");
            Intrinsics.checkNotNullParameter(str3, "city");
            Intrinsics.checkNotNullParameter(str4, "stateOrProvince");
            Intrinsics.checkNotNullParameter(str5, "postalCode");
            Intrinsics.checkNotNullParameter(str6, "country");
            this.readOnly = z;
            this.type = str;
            this.line1 = str2;
            this.city = str3;
            this.stateOrProvince = str4;
            this.postalCode = str5;
            this.country = str6;
        }

        public static /* synthetic */ ShippingAddressDto copy$default(ShippingAddressDto shippingAddressDto, boolean z, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                z = shippingAddressDto.readOnly;
            }
            if ((i & 2) != 0) {
                str = shippingAddressDto.type;
            }
            if ((i & 4) != 0) {
                str2 = shippingAddressDto.line1;
            }
            if ((i & 8) != 0) {
                str3 = shippingAddressDto.city;
            }
            if ((i & 16) != 0) {
                str4 = shippingAddressDto.stateOrProvince;
            }
            if ((i & 32) != 0) {
                str5 = shippingAddressDto.postalCode;
            }
            if ((i & 64) != 0) {
                str6 = shippingAddressDto.country;
            }
            String str7 = str5;
            String str8 = str6;
            String str9 = str4;
            String str10 = str2;
            return shippingAddressDto.copy(z, str, str10, str3, str9, str7, str8);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getReadOnly() {
            return this.readOnly;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLine1() {
            return this.line1;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCity() {
            return this.city;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getStateOrProvince() {
            return this.stateOrProvince;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getPostalCode() {
            return this.postalCode;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getCountry() {
            return this.country;
        }

        @NotNull
        public final ShippingAddressDto copy(boolean readOnly, @NotNull String type, @NotNull String line1, @NotNull String city, @NotNull String stateOrProvince, @NotNull String postalCode, @NotNull String country) {
            Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
            Intrinsics.checkNotNullParameter(line1, "line1");
            Intrinsics.checkNotNullParameter(city, "city");
            Intrinsics.checkNotNullParameter(stateOrProvince, "stateOrProvince");
            Intrinsics.checkNotNullParameter(postalCode, "postalCode");
            Intrinsics.checkNotNullParameter(country, "country");
            return new ShippingAddressDto(readOnly, type, line1, city, stateOrProvince, postalCode, country);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShippingAddressDto)) {
                return false;
            }
            ShippingAddressDto shippingAddressDto = (ShippingAddressDto) other;
            return this.readOnly == shippingAddressDto.readOnly && Intrinsics.areEqual(this.type, shippingAddressDto.type) && Intrinsics.areEqual(this.line1, shippingAddressDto.line1) && Intrinsics.areEqual(this.city, shippingAddressDto.city) && Intrinsics.areEqual(this.stateOrProvince, shippingAddressDto.stateOrProvince) && Intrinsics.areEqual(this.postalCode, shippingAddressDto.postalCode) && Intrinsics.areEqual(this.country, shippingAddressDto.country);
        }

        @NotNull
        public final String getCity() {
            return this.city;
        }

        @NotNull
        public final String getCountry() {
            return this.country;
        }

        @NotNull
        public final String getLine1() {
            return this.line1;
        }

        @NotNull
        public final String getPostalCode() {
            return this.postalCode;
        }

        public final boolean getReadOnly() {
            return this.readOnly;
        }

        @NotNull
        public final String getStateOrProvince() {
            return this.stateOrProvince;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            return (((((((((((Boolean.hashCode(this.readOnly) * 31) + this.type.hashCode()) * 31) + this.line1.hashCode()) * 31) + this.city.hashCode()) * 31) + this.stateOrProvince.hashCode()) * 31) + this.postalCode.hashCode()) * 31) + this.country.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShippingAddressDto(readOnly=" + this.readOnly + ", type=" + this.type + ", line1=" + this.line1 + ", city=" + this.city + ", stateOrProvince=" + this.stateOrProvince + ", postalCode=" + this.postalCode + ", country=" + this.country + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$ShippingCostDto;", "", "subtotal", "", "tax", "gratuity", "total", "currency", "Lcom/disney/wdpro/bookingservices/model/Currency;", "taxIncluded", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/Currency;Z)V", "getSubtotal", "()Ljava/lang/String;", "getTax", "getGratuity", "getTotal", "getCurrency", "()Lcom/disney/wdpro/bookingservices/model/Currency;", "getTaxIncluded", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ShippingCostDto {

        @NotNull
        private final Currency currency;

        @NotNull
        private final String gratuity;

        @NotNull
        private final String subtotal;

        @NotNull
        private final String tax;
        private final boolean taxIncluded;

        @NotNull
        private final String total;

        public ShippingCostDto(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Currency currency, boolean z) {
            Intrinsics.checkNotNullParameter(str, "subtotal");
            Intrinsics.checkNotNullParameter(str2, "tax");
            Intrinsics.checkNotNullParameter(str3, "gratuity");
            Intrinsics.checkNotNullParameter(str4, "total");
            Intrinsics.checkNotNullParameter(currency, "currency");
            this.subtotal = str;
            this.tax = str2;
            this.gratuity = str3;
            this.total = str4;
            this.currency = currency;
            this.taxIncluded = z;
        }

        public static /* synthetic */ ShippingCostDto copy$default(ShippingCostDto shippingCostDto, String str, String str2, String str3, String str4, Currency currency, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = shippingCostDto.subtotal;
            }
            if ((i & 2) != 0) {
                str2 = shippingCostDto.tax;
            }
            if ((i & 4) != 0) {
                str3 = shippingCostDto.gratuity;
            }
            if ((i & 8) != 0) {
                str4 = shippingCostDto.total;
            }
            if ((i & 16) != 0) {
                currency = shippingCostDto.currency;
            }
            if ((i & 32) != 0) {
                z = shippingCostDto.taxIncluded;
            }
            Currency currency2 = currency;
            boolean z2 = z;
            return shippingCostDto.copy(str, str2, str3, str4, currency2, z2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSubtotal() {
            return this.subtotal;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTax() {
            return this.tax;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getGratuity() {
            return this.gratuity;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTotal() {
            return this.total;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Currency getCurrency() {
            return this.currency;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getTaxIncluded() {
            return this.taxIncluded;
        }

        @NotNull
        public final ShippingCostDto copy(@NotNull String subtotal, @NotNull String tax, @NotNull String gratuity, @NotNull String total, @NotNull Currency currency, boolean taxIncluded) {
            Intrinsics.checkNotNullParameter(subtotal, "subtotal");
            Intrinsics.checkNotNullParameter(tax, "tax");
            Intrinsics.checkNotNullParameter(gratuity, "gratuity");
            Intrinsics.checkNotNullParameter(total, "total");
            Intrinsics.checkNotNullParameter(currency, "currency");
            return new ShippingCostDto(subtotal, tax, gratuity, total, currency, taxIncluded);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShippingCostDto)) {
                return false;
            }
            ShippingCostDto shippingCostDto = (ShippingCostDto) other;
            return Intrinsics.areEqual(this.subtotal, shippingCostDto.subtotal) && Intrinsics.areEqual(this.tax, shippingCostDto.tax) && Intrinsics.areEqual(this.gratuity, shippingCostDto.gratuity) && Intrinsics.areEqual(this.total, shippingCostDto.total) && this.currency == shippingCostDto.currency && this.taxIncluded == shippingCostDto.taxIncluded;
        }

        @NotNull
        public final Currency getCurrency() {
            return this.currency;
        }

        @NotNull
        public final String getGratuity() {
            return this.gratuity;
        }

        @NotNull
        public final String getSubtotal() {
            return this.subtotal;
        }

        @NotNull
        public final String getTax() {
            return this.tax;
        }

        public final boolean getTaxIncluded() {
            return this.taxIncluded;
        }

        @NotNull
        public final String getTotal() {
            return this.total;
        }

        public int hashCode() {
            return (((((((((this.subtotal.hashCode() * 31) + this.tax.hashCode()) * 31) + this.gratuity.hashCode()) * 31) + this.total.hashCode()) * 31) + this.currency.hashCode()) * 31) + Boolean.hashCode(this.taxIncluded);
        }

        @NotNull
        public String toString() {
            return "ShippingCostDto(subtotal=" + this.subtotal + ", tax=" + this.tax + ", gratuity=" + this.gratuity + ", total=" + this.total + ", currency=" + this.currency + ", taxIncluded=" + this.taxIncluded + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$ShippingPhoneDto;", "", "number", "", "<init>", "(Ljava/lang/String;)V", "getNumber", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ShippingPhoneDto {

        @NotNull
        private final String number;

        public ShippingPhoneDto(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "number");
            this.number = str;
        }

        public static /* synthetic */ ShippingPhoneDto copy$default(ShippingPhoneDto shippingPhoneDto, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = shippingPhoneDto.number;
            }
            return shippingPhoneDto.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNumber() {
            return this.number;
        }

        @NotNull
        public final ShippingPhoneDto copy(@NotNull String number) {
            Intrinsics.checkNotNullParameter(number, "number");
            return new ShippingPhoneDto(number);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShippingPhoneDto) && Intrinsics.areEqual(this.number, ((ShippingPhoneDto) other).number);
        }

        @NotNull
        public final String getNumber() {
            return this.number;
        }

        public int hashCode() {
            return this.number.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShippingPhoneDto(number=" + this.number + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$SubmissionContextDto;", "", "requiresName", "", "requiresPhone", "<init>", "(ZZ)V", "getRequiresName", "()Z", "getRequiresPhone", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SubmissionContextDto {
        private final boolean requiresName;
        private final boolean requiresPhone;

        public SubmissionContextDto(boolean z, boolean z2) {
            this.requiresName = z;
            this.requiresPhone = z2;
        }

        public static /* synthetic */ SubmissionContextDto copy$default(SubmissionContextDto submissionContextDto, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = submissionContextDto.requiresName;
            }
            if ((i & 2) != 0) {
                z2 = submissionContextDto.requiresPhone;
            }
            return submissionContextDto.copy(z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getRequiresName() {
            return this.requiresName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getRequiresPhone() {
            return this.requiresPhone;
        }

        @NotNull
        public final SubmissionContextDto copy(boolean requiresName, boolean requiresPhone) {
            return new SubmissionContextDto(requiresName, requiresPhone);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubmissionContextDto)) {
                return false;
            }
            SubmissionContextDto submissionContextDto = (SubmissionContextDto) other;
            return this.requiresName == submissionContextDto.requiresName && this.requiresPhone == submissionContextDto.requiresPhone;
        }

        public final boolean getRequiresName() {
            return this.requiresName;
        }

        public final boolean getRequiresPhone() {
            return this.requiresPhone;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.requiresName) * 31) + Boolean.hashCode(this.requiresPhone);
        }

        @NotNull
        public String toString() {
            return "SubmissionContextDto(requiresName=" + this.requiresName + ", requiresPhone=" + this.requiresPhone + ")";
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001&BY\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003Jg\u0010\u001f\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0004HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013¨\u0006'"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TermsAndConditionsDto;", "", "links", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "Lkotlin/collections/HashMap;", DineConstants.DEEP_LINK_PARAMETER_ID, DineCrashHelper.DINE_RESERVATION_TYPE, "name", "policies", "", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TermsAndConditionsDto$PolicyDto;", "bookingTermsAndConditions", "<init>", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getLinks", "()Ljava/util/HashMap;", "getId", "()Ljava/lang/String;", "getType", "getName", "getPolicies", "()Ljava/util/List;", "getBookingTermsAndConditions", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "PolicyDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TermsAndConditionsDto {

        @NotNull
        private final String bookingTermsAndConditions;

        @NotNull
        private final String id;

        @NotNull
        private final HashMap<String, LinkDto> links;

        @NotNull
        private final String name;

        @NotNull
        private final List<PolicyDto> policies;

        @NotNull
        private final String type;

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002&'BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012(\u0010\u0005\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b`\t0\u0006\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J+\u0010\u001b\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b`\t0\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\rHÆ\u0003Jg\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032*\b\u0002\u0010\u0005\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b`\t0\u00062\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R3\u0010\u0005\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b`\t0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006("}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TermsAndConditionsDto$PolicyDto;", "", DineConstants.DEEP_LINK_PARAMETER_ID, "", "name", "descriptions", "", "Ljava/util/HashMap;", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TermsAndConditionsDto$PolicyDto$DescriptionDto;", "Lkotlin/collections/HashMap;", PhotoPassConstants.CATEGORY_KEY, "source", "media", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TermsAndConditionsDto$PolicyDto$MediaDto;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TermsAndConditionsDto$PolicyDto$MediaDto;)V", "getId", "()Ljava/lang/String;", "getName", "getDescriptions", "()Ljava/util/List;", "getCategory", "getSource", "getMedia", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TermsAndConditionsDto$PolicyDto$MediaDto;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "DescriptionDto", "MediaDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PolicyDto {

            @NotNull
            private final String category;

            @NotNull
            private final List<HashMap<String, DescriptionDto>> descriptions;

            @NotNull
            private final String id;

            @NotNull
            private final MediaDto media;

            @NotNull
            private final String name;

            @NotNull
            private final String source;

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TermsAndConditionsDto$PolicyDto$DescriptionDto;", "", DineConstants.DEEP_LINK_PARAMETER_ID, "", "key", "text", DineCrashHelper.DINE_RESERVATION_TYPE, "usageType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getKey", "getText", "getType", "getUsageType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class DescriptionDto {

                @NotNull
                private final String id;

                @NotNull
                private final String key;

                @NotNull
                private final String text;

                @NotNull
                private final String type;

                @NotNull
                private final String usageType;

                public DescriptionDto(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
                    Intrinsics.checkNotNullParameter(str, DineConstants.DEEP_LINK_PARAMETER_ID);
                    Intrinsics.checkNotNullParameter(str2, "key");
                    Intrinsics.checkNotNullParameter(str3, "text");
                    Intrinsics.checkNotNullParameter(str4, DineCrashHelper.DINE_RESERVATION_TYPE);
                    Intrinsics.checkNotNullParameter(str5, "usageType");
                    this.id = str;
                    this.key = str2;
                    this.text = str3;
                    this.type = str4;
                    this.usageType = str5;
                }

                public static /* synthetic */ DescriptionDto copy$default(DescriptionDto descriptionDto, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = descriptionDto.id;
                    }
                    if ((i & 2) != 0) {
                        str2 = descriptionDto.key;
                    }
                    if ((i & 4) != 0) {
                        str3 = descriptionDto.text;
                    }
                    if ((i & 8) != 0) {
                        str4 = descriptionDto.type;
                    }
                    if ((i & 16) != 0) {
                        str5 = descriptionDto.usageType;
                    }
                    String str6 = str5;
                    String str7 = str3;
                    return descriptionDto.copy(str, str2, str7, str4, str6);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getId() {
                    return this.id;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getKey() {
                    return this.key;
                }

                @NotNull
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getText() {
                    return this.text;
                }

                @NotNull
                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getType() {
                    return this.type;
                }

                @NotNull
                /* JADX INFO: renamed from: component5, reason: from getter */
                public final String getUsageType() {
                    return this.usageType;
                }

                @NotNull
                public final DescriptionDto copy(@NotNull String id, @NotNull String key, @NotNull String text, @NotNull String type, @NotNull String usageType) {
                    Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(text, "text");
                    Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                    Intrinsics.checkNotNullParameter(usageType, "usageType");
                    return new DescriptionDto(id, key, text, type, usageType);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof DescriptionDto)) {
                        return false;
                    }
                    DescriptionDto descriptionDto = (DescriptionDto) other;
                    return Intrinsics.areEqual(this.id, descriptionDto.id) && Intrinsics.areEqual(this.key, descriptionDto.key) && Intrinsics.areEqual(this.text, descriptionDto.text) && Intrinsics.areEqual(this.type, descriptionDto.type) && Intrinsics.areEqual(this.usageType, descriptionDto.usageType);
                }

                @NotNull
                public final String getId() {
                    return this.id;
                }

                @NotNull
                public final String getKey() {
                    return this.key;
                }

                @NotNull
                public final String getText() {
                    return this.text;
                }

                @NotNull
                public final String getType() {
                    return this.type;
                }

                @NotNull
                public final String getUsageType() {
                    return this.usageType;
                }

                public int hashCode() {
                    return (((((((this.id.hashCode() * 31) + this.key.hashCode()) * 31) + this.text.hashCode()) * 31) + this.type.hashCode()) * 31) + this.usageType.hashCode();
                }

                @NotNull
                public String toString() {
                    return "DescriptionDto(id=" + this.id + ", key=" + this.key + ", text=" + this.text + ", type=" + this.type + ", usageType=" + this.usageType + ")";
                }
            }

            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TermsAndConditionsDto$PolicyDto$MediaDto;", "", "webfont", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TermsAndConditionsDto$PolicyDto$MediaDto$WebfontDto;", "<init>", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TermsAndConditionsDto$PolicyDto$MediaDto$WebfontDto;)V", "getWebfont", "()Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TermsAndConditionsDto$PolicyDto$MediaDto$WebfontDto;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "WebfontDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class MediaDto {

                @NotNull
                private final WebfontDto webfont;

                @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TermsAndConditionsDto$PolicyDto$MediaDto$WebfontDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "hexCharacter", "htmlCharacter", "fontName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getHexCharacter", "getHtmlCharacter", "getFontName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final /* data */ class WebfontDto {

                    @NotNull
                    private final String fontName;

                    @NotNull
                    private final String hexCharacter;

                    @NotNull
                    private final String htmlCharacter;

                    @NotNull
                    private final String type;

                    public WebfontDto(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
                        Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                        Intrinsics.checkNotNullParameter(str2, "hexCharacter");
                        Intrinsics.checkNotNullParameter(str3, "htmlCharacter");
                        Intrinsics.checkNotNullParameter(str4, "fontName");
                        this.type = str;
                        this.hexCharacter = str2;
                        this.htmlCharacter = str3;
                        this.fontName = str4;
                    }

                    public static /* synthetic */ WebfontDto copy$default(WebfontDto webfontDto, String str, String str2, String str3, String str4, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = webfontDto.type;
                        }
                        if ((i & 2) != 0) {
                            str2 = webfontDto.hexCharacter;
                        }
                        if ((i & 4) != 0) {
                            str3 = webfontDto.htmlCharacter;
                        }
                        if ((i & 8) != 0) {
                            str4 = webfontDto.fontName;
                        }
                        return webfontDto.copy(str, str2, str3, str4);
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final String getType() {
                        return this.type;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component2, reason: from getter */
                    public final String getHexCharacter() {
                        return this.hexCharacter;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component3, reason: from getter */
                    public final String getHtmlCharacter() {
                        return this.htmlCharacter;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component4, reason: from getter */
                    public final String getFontName() {
                        return this.fontName;
                    }

                    @NotNull
                    public final WebfontDto copy(@NotNull String type, @NotNull String hexCharacter, @NotNull String htmlCharacter, @NotNull String fontName) {
                        Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                        Intrinsics.checkNotNullParameter(hexCharacter, "hexCharacter");
                        Intrinsics.checkNotNullParameter(htmlCharacter, "htmlCharacter");
                        Intrinsics.checkNotNullParameter(fontName, "fontName");
                        return new WebfontDto(type, hexCharacter, htmlCharacter, fontName);
                    }

                    public boolean equals(@Nullable Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof WebfontDto)) {
                            return false;
                        }
                        WebfontDto webfontDto = (WebfontDto) other;
                        return Intrinsics.areEqual(this.type, webfontDto.type) && Intrinsics.areEqual(this.hexCharacter, webfontDto.hexCharacter) && Intrinsics.areEqual(this.htmlCharacter, webfontDto.htmlCharacter) && Intrinsics.areEqual(this.fontName, webfontDto.fontName);
                    }

                    @NotNull
                    public final String getFontName() {
                        return this.fontName;
                    }

                    @NotNull
                    public final String getHexCharacter() {
                        return this.hexCharacter;
                    }

                    @NotNull
                    public final String getHtmlCharacter() {
                        return this.htmlCharacter;
                    }

                    @NotNull
                    public final String getType() {
                        return this.type;
                    }

                    public int hashCode() {
                        return (((((this.type.hashCode() * 31) + this.hexCharacter.hashCode()) * 31) + this.htmlCharacter.hashCode()) * 31) + this.fontName.hashCode();
                    }

                    @NotNull
                    public String toString() {
                        return "WebfontDto(type=" + this.type + ", hexCharacter=" + this.hexCharacter + ", htmlCharacter=" + this.htmlCharacter + ", fontName=" + this.fontName + ")";
                    }
                }

                public MediaDto(@NotNull WebfontDto webfontDto) {
                    Intrinsics.checkNotNullParameter(webfontDto, "webfont");
                    this.webfont = webfontDto;
                }

                public static /* synthetic */ MediaDto copy$default(MediaDto mediaDto, WebfontDto webfontDto, int i, Object obj) {
                    if ((i & 1) != 0) {
                        webfontDto = mediaDto.webfont;
                    }
                    return mediaDto.copy(webfontDto);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final WebfontDto getWebfont() {
                    return this.webfont;
                }

                @NotNull
                public final MediaDto copy(@NotNull WebfontDto webfont) {
                    Intrinsics.checkNotNullParameter(webfont, "webfont");
                    return new MediaDto(webfont);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof MediaDto) && Intrinsics.areEqual(this.webfont, ((MediaDto) other).webfont);
                }

                @NotNull
                public final WebfontDto getWebfont() {
                    return this.webfont;
                }

                public int hashCode() {
                    return this.webfont.hashCode();
                }

                @NotNull
                public String toString() {
                    return "MediaDto(webfont=" + this.webfont + ")";
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public PolicyDto(@NotNull String str, @NotNull String str2, @NotNull List<? extends HashMap<String, DescriptionDto>> list, @NotNull String str3, @NotNull String str4, @NotNull MediaDto mediaDto) {
                Intrinsics.checkNotNullParameter(str, DineConstants.DEEP_LINK_PARAMETER_ID);
                Intrinsics.checkNotNullParameter(str2, "name");
                Intrinsics.checkNotNullParameter(list, "descriptions");
                Intrinsics.checkNotNullParameter(str3, PhotoPassConstants.CATEGORY_KEY);
                Intrinsics.checkNotNullParameter(str4, "source");
                Intrinsics.checkNotNullParameter(mediaDto, "media");
                this.id = str;
                this.name = str2;
                this.descriptions = list;
                this.category = str3;
                this.source = str4;
                this.media = mediaDto;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PolicyDto copy$default(PolicyDto policyDto, String str, String str2, List list, String str3, String str4, MediaDto mediaDto, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = policyDto.id;
                }
                if ((i & 2) != 0) {
                    str2 = policyDto.name;
                }
                if ((i & 4) != 0) {
                    list = policyDto.descriptions;
                }
                if ((i & 8) != 0) {
                    str3 = policyDto.category;
                }
                if ((i & 16) != 0) {
                    str4 = policyDto.source;
                }
                if ((i & 32) != 0) {
                    mediaDto = policyDto.media;
                }
                String str5 = str4;
                MediaDto mediaDto2 = mediaDto;
                return policyDto.copy(str, str2, list, str3, str5, mediaDto2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getName() {
                return this.name;
            }

            @NotNull
            public final List<HashMap<String, DescriptionDto>> component3() {
                return this.descriptions;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getCategory() {
                return this.category;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getSource() {
                return this.source;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final MediaDto getMedia() {
                return this.media;
            }

            @NotNull
            public final PolicyDto copy(@NotNull String id, @NotNull String name, @NotNull List<? extends HashMap<String, DescriptionDto>> descriptions, @NotNull String category, @NotNull String source, @NotNull MediaDto media) {
                Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(descriptions, "descriptions");
                Intrinsics.checkNotNullParameter(category, PhotoPassConstants.CATEGORY_KEY);
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(media, "media");
                return new PolicyDto(id, name, descriptions, category, source, media);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PolicyDto)) {
                    return false;
                }
                PolicyDto policyDto = (PolicyDto) other;
                return Intrinsics.areEqual(this.id, policyDto.id) && Intrinsics.areEqual(this.name, policyDto.name) && Intrinsics.areEqual(this.descriptions, policyDto.descriptions) && Intrinsics.areEqual(this.category, policyDto.category) && Intrinsics.areEqual(this.source, policyDto.source) && Intrinsics.areEqual(this.media, policyDto.media);
            }

            @NotNull
            public final String getCategory() {
                return this.category;
            }

            @NotNull
            public final List<HashMap<String, DescriptionDto>> getDescriptions() {
                return this.descriptions;
            }

            @NotNull
            public final String getId() {
                return this.id;
            }

            @NotNull
            public final MediaDto getMedia() {
                return this.media;
            }

            @NotNull
            public final String getName() {
                return this.name;
            }

            @NotNull
            public final String getSource() {
                return this.source;
            }

            public int hashCode() {
                return (((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.descriptions.hashCode()) * 31) + this.category.hashCode()) * 31) + this.source.hashCode()) * 31) + this.media.hashCode();
            }

            @NotNull
            public String toString() {
                return "PolicyDto(id=" + this.id + ", name=" + this.name + ", descriptions=" + this.descriptions + ", category=" + this.category + ", source=" + this.source + ", media=" + this.media + ")";
            }
        }

        public TermsAndConditionsDto(@NotNull HashMap<String, LinkDto> map, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<PolicyDto> list, @NotNull String str4) {
            Intrinsics.checkNotNullParameter(map, "links");
            Intrinsics.checkNotNullParameter(str, DineConstants.DEEP_LINK_PARAMETER_ID);
            Intrinsics.checkNotNullParameter(str2, DineCrashHelper.DINE_RESERVATION_TYPE);
            Intrinsics.checkNotNullParameter(str3, "name");
            Intrinsics.checkNotNullParameter(list, "policies");
            Intrinsics.checkNotNullParameter(str4, "bookingTermsAndConditions");
            this.links = map;
            this.id = str;
            this.type = str2;
            this.name = str3;
            this.policies = list;
            this.bookingTermsAndConditions = str4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TermsAndConditionsDto copy$default(TermsAndConditionsDto termsAndConditionsDto, HashMap map, String str, String str2, String str3, List list, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                map = termsAndConditionsDto.links;
            }
            if ((i & 2) != 0) {
                str = termsAndConditionsDto.id;
            }
            if ((i & 4) != 0) {
                str2 = termsAndConditionsDto.type;
            }
            if ((i & 8) != 0) {
                str3 = termsAndConditionsDto.name;
            }
            if ((i & 16) != 0) {
                list = termsAndConditionsDto.policies;
            }
            if ((i & 32) != 0) {
                str4 = termsAndConditionsDto.bookingTermsAndConditions;
            }
            List list2 = list;
            String str5 = str4;
            return termsAndConditionsDto.copy(map, str, str2, str3, list2, str5);
        }

        @NotNull
        public final HashMap<String, LinkDto> component1() {
            return this.links;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final List<PolicyDto> component5() {
            return this.policies;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getBookingTermsAndConditions() {
            return this.bookingTermsAndConditions;
        }

        @NotNull
        public final TermsAndConditionsDto copy(@NotNull HashMap<String, LinkDto> links, @NotNull String id, @NotNull String type, @NotNull String name, @NotNull List<PolicyDto> policies, @NotNull String bookingTermsAndConditions) {
            Intrinsics.checkNotNullParameter(links, "links");
            Intrinsics.checkNotNullParameter(id, DineConstants.DEEP_LINK_PARAMETER_ID);
            Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(policies, "policies");
            Intrinsics.checkNotNullParameter(bookingTermsAndConditions, "bookingTermsAndConditions");
            return new TermsAndConditionsDto(links, id, type, name, policies, bookingTermsAndConditions);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TermsAndConditionsDto)) {
                return false;
            }
            TermsAndConditionsDto termsAndConditionsDto = (TermsAndConditionsDto) other;
            return Intrinsics.areEqual(this.links, termsAndConditionsDto.links) && Intrinsics.areEqual(this.id, termsAndConditionsDto.id) && Intrinsics.areEqual(this.type, termsAndConditionsDto.type) && Intrinsics.areEqual(this.name, termsAndConditionsDto.name) && Intrinsics.areEqual(this.policies, termsAndConditionsDto.policies) && Intrinsics.areEqual(this.bookingTermsAndConditions, termsAndConditionsDto.bookingTermsAndConditions);
        }

        @NotNull
        public final String getBookingTermsAndConditions() {
            return this.bookingTermsAndConditions;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final HashMap<String, LinkDto> getLinks() {
            return this.links;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final List<PolicyDto> getPolicies() {
            return this.policies;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            return (((((((((this.links.hashCode() * 31) + this.id.hashCode()) * 31) + this.type.hashCode()) * 31) + this.name.hashCode()) * 31) + this.policies.hashCode()) * 31) + this.bookingTermsAndConditions.hashCode();
        }

        @NotNull
        public String toString() {
            return "TermsAndConditionsDto(links=" + this.links + ", id=" + this.id + ", type=" + this.type + ", name=" + this.name + ", policies=" + this.policies + ", bookingTermsAndConditions=" + this.bookingTermsAndConditions + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$TotalDepositDue;", "", "total", "", "currency", "Lcom/disney/wdpro/bookingservices/model/Currency;", "taxIncluded", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/Currency;Z)V", "getTotal", "()Ljava/lang/String;", "getCurrency", "()Lcom/disney/wdpro/bookingservices/model/Currency;", "getTaxIncluded", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TotalDepositDue {

        @NotNull
        private final Currency currency;
        private final boolean taxIncluded;

        @NotNull
        private final String total;

        public TotalDepositDue(@NotNull String str, @NotNull Currency currency, boolean z) {
            Intrinsics.checkNotNullParameter(str, "total");
            Intrinsics.checkNotNullParameter(currency, "currency");
            this.total = str;
            this.currency = currency;
            this.taxIncluded = z;
        }

        public static /* synthetic */ TotalDepositDue copy$default(TotalDepositDue totalDepositDue, String str, Currency currency, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = totalDepositDue.total;
            }
            if ((i & 2) != 0) {
                currency = totalDepositDue.currency;
            }
            if ((i & 4) != 0) {
                z = totalDepositDue.taxIncluded;
            }
            return totalDepositDue.copy(str, currency, z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTotal() {
            return this.total;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Currency getCurrency() {
            return this.currency;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getTaxIncluded() {
            return this.taxIncluded;
        }

        @NotNull
        public final TotalDepositDue copy(@NotNull String total, @NotNull Currency currency, boolean taxIncluded) {
            Intrinsics.checkNotNullParameter(total, "total");
            Intrinsics.checkNotNullParameter(currency, "currency");
            return new TotalDepositDue(total, currency, taxIncluded);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TotalDepositDue)) {
                return false;
            }
            TotalDepositDue totalDepositDue = (TotalDepositDue) other;
            return Intrinsics.areEqual(this.total, totalDepositDue.total) && this.currency == totalDepositDue.currency && this.taxIncluded == totalDepositDue.taxIncluded;
        }

        @NotNull
        public final Currency getCurrency() {
            return this.currency;
        }

        public final boolean getTaxIncluded() {
            return this.taxIncluded;
        }

        @NotNull
        public final String getTotal() {
            return this.total;
        }

        public int hashCode() {
            return (((this.total.hashCode() * 31) + this.currency.hashCode()) * 31) + Boolean.hashCode(this.taxIncluded);
        }

        @NotNull
        public String toString() {
            return "TotalDepositDue(total=" + this.total + ", currency=" + this.currency + ", taxIncluded=" + this.taxIncluded + ")";
        }
    }

    public ExpressCheckoutResponseDto(@NotNull HashMap<String, LinkDto> map, @NotNull ShippingAddressDto shippingAddressDto, @NotNull ShippingPhoneDto shippingPhoneDto, @NotNull ShipToNameDto shipToNameDto, @Nullable ShippingCostDto shippingCostDto, @NotNull PricingDto pricingDto, @Nullable List<PaymentDto> list, @NotNull RemainingBalanceDto remainingBalanceDto, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull List<ConfirmationEmailDto> list2, @NotNull TotalDepositDue totalDepositDue, @NotNull String str6, @NotNull String str7, @NotNull String str8, boolean z, boolean z2, @NotNull DiningPlanInformationDto diningPlanInformationDto, @NotNull TermsAndConditionsDto termsAndConditionsDto, @NotNull DeliveryOptionDto deliveryOptionDto, @NotNull String str9, @NotNull NextStepsDto nextStepsDto, boolean z3, boolean z4, boolean z5, @NotNull List<GuestDto> list3, @NotNull SubmissionContextDto submissionContextDto, @Nullable String str10, @Nullable List<BookingError> list4, @NotNull GuestProfileDto guestProfileDto, @NotNull OrderItemsDto orderItemsDto, @Nullable Map<String, CalendarDto> map2, @Nullable Map<VisitDayName, CalendarNameDto> map3, boolean z6, int i, boolean z7, @NotNull String str11, boolean z8, boolean z9, boolean z10, boolean z11, @Nullable MonthlyPaymentAmountDto monthlyPaymentAmountDto, @Nullable DownPaymentAmountDto downPaymentAmountDto) {
        Intrinsics.checkNotNullParameter(map, "links");
        Intrinsics.checkNotNullParameter(shippingAddressDto, "shippingAddress");
        Intrinsics.checkNotNullParameter(shippingPhoneDto, "shippingPhone");
        Intrinsics.checkNotNullParameter(shipToNameDto, "shipToName");
        Intrinsics.checkNotNullParameter(pricingDto, "pricing");
        Intrinsics.checkNotNullParameter(remainingBalanceDto, "remainingBalance");
        Intrinsics.checkNotNullParameter(str, "selectedDeliveryOption");
        Intrinsics.checkNotNullParameter(str2, "totalNumberOfItems");
        Intrinsics.checkNotNullParameter(str3, "status");
        Intrinsics.checkNotNullParameter(str4, DineCrashHelper.DINE_RESERVATION_TYPE);
        Intrinsics.checkNotNullParameter(str5, "bookingTermsAndConditions");
        Intrinsics.checkNotNullParameter(list2, "confirmationEmails");
        Intrinsics.checkNotNullParameter(totalDepositDue, "totalDepositDue");
        Intrinsics.checkNotNullParameter(str6, "balanceDueDate");
        Intrinsics.checkNotNullParameter(str7, "depositDueDate");
        Intrinsics.checkNotNullParameter(str8, CheckoutConstants.SWID);
        Intrinsics.checkNotNullParameter(diningPlanInformationDto, "diningPlanInformation");
        Intrinsics.checkNotNullParameter(termsAndConditionsDto, "termsAndConditions");
        Intrinsics.checkNotNullParameter(deliveryOptionDto, "deliveryOption");
        Intrinsics.checkNotNullParameter(str9, PhotoPassConstants.STORE_ID_KEY);
        Intrinsics.checkNotNullParameter(nextStepsDto, "nextSteps");
        Intrinsics.checkNotNullParameter(list3, "guests");
        Intrinsics.checkNotNullParameter(submissionContextDto, "submissionContext");
        Intrinsics.checkNotNullParameter(guestProfileDto, "guestProfile");
        Intrinsics.checkNotNullParameter(orderItemsDto, "orderItems");
        Intrinsics.checkNotNullParameter(str11, "orderType");
        this.links = map;
        this.shippingAddress = shippingAddressDto;
        this.shippingPhone = shippingPhoneDto;
        this.shipToName = shipToNameDto;
        this.shippingCost = shippingCostDto;
        this.pricing = pricingDto;
        this.payments = list;
        this.remainingBalance = remainingBalanceDto;
        this.selectedDeliveryOption = str;
        this.totalNumberOfItems = str2;
        this.status = str3;
        this.type = str4;
        this.bookingTermsAndConditions = str5;
        this.confirmationEmails = list2;
        this.totalDepositDue = totalDepositDue;
        this.balanceDueDate = str6;
        this.depositDueDate = str7;
        this.swid = str8;
        this.prepayAnyway = z;
        this.diningPlanEligible = z2;
        this.diningPlanInformation = diningPlanInformationDto;
        this.termsAndConditions = termsAndConditionsDto;
        this.deliveryOption = deliveryOptionDto;
        this.storeId = str9;
        this.nextSteps = nextStepsDto;
        this.supportsInsurance = z3;
        this.insuranceSellable = z4;
        this.supportsDeliverySkip = z5;
        this.guests = list3;
        this.submissionContext = submissionContextDto;
        this.bookingDate = str10;
        this.bookingErrors = list4;
        this.guestProfile = guestProfileDto;
        this.orderItems = orderItemsDto;
        this.calendars = map2;
        this.calendarNames = map3;
        this.holdEligible = z6;
        this.maxHoldDays = i;
        this.soCalAffiliation = z7;
        this.orderType = str11;
        this.taxExemptOrganization = z8;
        this.dtg = z9;
        this.isGift = z10;
        this.isGiftable = z11;
        this.monthlyPaymentAmount = monthlyPaymentAmountDto;
        this.downPaymentAmount = downPaymentAmountDto;
    }

    @NotNull
    public final HashMap<String, LinkDto> component1() {
        return this.links;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTotalNumberOfItems() {
        return this.totalNumberOfItems;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getBookingTermsAndConditions() {
        return this.bookingTermsAndConditions;
    }

    @NotNull
    public final List<ConfirmationEmailDto> component14() {
        return this.confirmationEmails;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final TotalDepositDue getTotalDepositDue() {
        return this.totalDepositDue;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getBalanceDueDate() {
        return this.balanceDueDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getDepositDueDate() {
        return this.depositDueDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getPrepayAnyway() {
        return this.prepayAnyway;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ShippingAddressDto getShippingAddress() {
        return this.shippingAddress;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getDiningPlanEligible() {
        return this.diningPlanEligible;
    }

    @NotNull
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final DiningPlanInformationDto getDiningPlanInformation() {
        return this.diningPlanInformation;
    }

    @NotNull
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final TermsAndConditionsDto getTermsAndConditions() {
        return this.termsAndConditions;
    }

    @NotNull
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final DeliveryOptionDto getDeliveryOption() {
        return this.deliveryOption;
    }

    @NotNull
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getStoreId() {
        return this.storeId;
    }

    @NotNull
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final NextStepsDto getNextSteps() {
        return this.nextSteps;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final boolean getSupportsInsurance() {
        return this.supportsInsurance;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final boolean getInsuranceSellable() {
        return this.insuranceSellable;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final boolean getSupportsDeliverySkip() {
        return this.supportsDeliverySkip;
    }

    @NotNull
    public final List<GuestDto> component29() {
        return this.guests;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ShippingPhoneDto getShippingPhone() {
        return this.shippingPhone;
    }

    @NotNull
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final SubmissionContextDto getSubmissionContext() {
        return this.submissionContext;
    }

    @Nullable
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getBookingDate() {
        return this.bookingDate;
    }

    @Nullable
    public final List<BookingError> component32() {
        return this.bookingErrors;
    }

    @NotNull
    /* JADX INFO: renamed from: component33, reason: from getter */
    public final GuestProfileDto getGuestProfile() {
        return this.guestProfile;
    }

    @NotNull
    /* JADX INFO: renamed from: component34, reason: from getter */
    public final OrderItemsDto getOrderItems() {
        return this.orderItems;
    }

    @Nullable
    public final Map<String, CalendarDto> component35() {
        return this.calendars;
    }

    @Nullable
    public final Map<VisitDayName, CalendarNameDto> component36() {
        return this.calendarNames;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final boolean getHoldEligible() {
        return this.holdEligible;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final int getMaxHoldDays() {
        return this.maxHoldDays;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final boolean getSoCalAffiliation() {
        return this.soCalAffiliation;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ShipToNameDto getShipToName() {
        return this.shipToName;
    }

    @NotNull
    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getOrderType() {
        return this.orderType;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final boolean getTaxExemptOrganization() {
        return this.taxExemptOrganization;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final boolean getDtg() {
        return this.dtg;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final boolean getIsGift() {
        return this.isGift;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final boolean getIsGiftable() {
        return this.isGiftable;
    }

    @Nullable
    /* JADX INFO: renamed from: component45, reason: from getter */
    public final MonthlyPaymentAmountDto getMonthlyPaymentAmount() {
        return this.monthlyPaymentAmount;
    }

    @Nullable
    /* JADX INFO: renamed from: component46, reason: from getter */
    public final DownPaymentAmountDto getDownPaymentAmount() {
        return this.downPaymentAmount;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ShippingCostDto getShippingCost() {
        return this.shippingCost;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PricingDto getPricing() {
        return this.pricing;
    }

    @Nullable
    public final List<PaymentDto> component7() {
        return this.payments;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final RemainingBalanceDto getRemainingBalance() {
        return this.remainingBalance;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSelectedDeliveryOption() {
        return this.selectedDeliveryOption;
    }

    @NotNull
    public final ExpressCheckoutResponseDto copy(@NotNull HashMap<String, LinkDto> links, @NotNull ShippingAddressDto shippingAddress, @NotNull ShippingPhoneDto shippingPhone, @NotNull ShipToNameDto shipToName, @Nullable ShippingCostDto shippingCost, @NotNull PricingDto pricing, @Nullable List<PaymentDto> payments, @NotNull RemainingBalanceDto remainingBalance, @NotNull String selectedDeliveryOption, @NotNull String totalNumberOfItems, @NotNull String status, @NotNull String type, @NotNull String bookingTermsAndConditions, @NotNull List<ConfirmationEmailDto> confirmationEmails, @NotNull TotalDepositDue totalDepositDue, @NotNull String balanceDueDate, @NotNull String depositDueDate, @NotNull String swid, boolean prepayAnyway, boolean diningPlanEligible, @NotNull DiningPlanInformationDto diningPlanInformation, @NotNull TermsAndConditionsDto termsAndConditions, @NotNull DeliveryOptionDto deliveryOption, @NotNull String storeId, @NotNull NextStepsDto nextSteps, boolean supportsInsurance, boolean insuranceSellable, boolean supportsDeliverySkip, @NotNull List<GuestDto> guests, @NotNull SubmissionContextDto submissionContext, @Nullable String bookingDate, @Nullable List<BookingError> bookingErrors, @NotNull GuestProfileDto guestProfile, @NotNull OrderItemsDto orderItems, @Nullable Map<String, CalendarDto> calendars, @Nullable Map<VisitDayName, CalendarNameDto> calendarNames, boolean holdEligible, int maxHoldDays, boolean soCalAffiliation, @NotNull String orderType, boolean taxExemptOrganization, boolean dtg, boolean isGift, boolean isGiftable, @Nullable MonthlyPaymentAmountDto monthlyPaymentAmount, @Nullable DownPaymentAmountDto downPaymentAmount) {
        Intrinsics.checkNotNullParameter(links, "links");
        Intrinsics.checkNotNullParameter(shippingAddress, "shippingAddress");
        Intrinsics.checkNotNullParameter(shippingPhone, "shippingPhone");
        Intrinsics.checkNotNullParameter(shipToName, "shipToName");
        Intrinsics.checkNotNullParameter(pricing, "pricing");
        Intrinsics.checkNotNullParameter(remainingBalance, "remainingBalance");
        Intrinsics.checkNotNullParameter(selectedDeliveryOption, "selectedDeliveryOption");
        Intrinsics.checkNotNullParameter(totalNumberOfItems, "totalNumberOfItems");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
        Intrinsics.checkNotNullParameter(bookingTermsAndConditions, "bookingTermsAndConditions");
        Intrinsics.checkNotNullParameter(confirmationEmails, "confirmationEmails");
        Intrinsics.checkNotNullParameter(totalDepositDue, "totalDepositDue");
        Intrinsics.checkNotNullParameter(balanceDueDate, "balanceDueDate");
        Intrinsics.checkNotNullParameter(depositDueDate, "depositDueDate");
        Intrinsics.checkNotNullParameter(swid, CheckoutConstants.SWID);
        Intrinsics.checkNotNullParameter(diningPlanInformation, "diningPlanInformation");
        Intrinsics.checkNotNullParameter(termsAndConditions, "termsAndConditions");
        Intrinsics.checkNotNullParameter(deliveryOption, "deliveryOption");
        Intrinsics.checkNotNullParameter(storeId, PhotoPassConstants.STORE_ID_KEY);
        Intrinsics.checkNotNullParameter(nextSteps, "nextSteps");
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(submissionContext, "submissionContext");
        Intrinsics.checkNotNullParameter(guestProfile, "guestProfile");
        Intrinsics.checkNotNullParameter(orderItems, "orderItems");
        Intrinsics.checkNotNullParameter(orderType, "orderType");
        return new ExpressCheckoutResponseDto(links, shippingAddress, shippingPhone, shipToName, shippingCost, pricing, payments, remainingBalance, selectedDeliveryOption, totalNumberOfItems, status, type, bookingTermsAndConditions, confirmationEmails, totalDepositDue, balanceDueDate, depositDueDate, swid, prepayAnyway, diningPlanEligible, diningPlanInformation, termsAndConditions, deliveryOption, storeId, nextSteps, supportsInsurance, insuranceSellable, supportsDeliverySkip, guests, submissionContext, bookingDate, bookingErrors, guestProfile, orderItems, calendars, calendarNames, holdEligible, maxHoldDays, soCalAffiliation, orderType, taxExemptOrganization, dtg, isGift, isGiftable, monthlyPaymentAmount, downPaymentAmount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpressCheckoutResponseDto)) {
            return false;
        }
        ExpressCheckoutResponseDto expressCheckoutResponseDto = (ExpressCheckoutResponseDto) other;
        return Intrinsics.areEqual(this.links, expressCheckoutResponseDto.links) && Intrinsics.areEqual(this.shippingAddress, expressCheckoutResponseDto.shippingAddress) && Intrinsics.areEqual(this.shippingPhone, expressCheckoutResponseDto.shippingPhone) && Intrinsics.areEqual(this.shipToName, expressCheckoutResponseDto.shipToName) && Intrinsics.areEqual(this.shippingCost, expressCheckoutResponseDto.shippingCost) && Intrinsics.areEqual(this.pricing, expressCheckoutResponseDto.pricing) && Intrinsics.areEqual(this.payments, expressCheckoutResponseDto.payments) && Intrinsics.areEqual(this.remainingBalance, expressCheckoutResponseDto.remainingBalance) && Intrinsics.areEqual(this.selectedDeliveryOption, expressCheckoutResponseDto.selectedDeliveryOption) && Intrinsics.areEqual(this.totalNumberOfItems, expressCheckoutResponseDto.totalNumberOfItems) && Intrinsics.areEqual(this.status, expressCheckoutResponseDto.status) && Intrinsics.areEqual(this.type, expressCheckoutResponseDto.type) && Intrinsics.areEqual(this.bookingTermsAndConditions, expressCheckoutResponseDto.bookingTermsAndConditions) && Intrinsics.areEqual(this.confirmationEmails, expressCheckoutResponseDto.confirmationEmails) && Intrinsics.areEqual(this.totalDepositDue, expressCheckoutResponseDto.totalDepositDue) && Intrinsics.areEqual(this.balanceDueDate, expressCheckoutResponseDto.balanceDueDate) && Intrinsics.areEqual(this.depositDueDate, expressCheckoutResponseDto.depositDueDate) && Intrinsics.areEqual(this.swid, expressCheckoutResponseDto.swid) && this.prepayAnyway == expressCheckoutResponseDto.prepayAnyway && this.diningPlanEligible == expressCheckoutResponseDto.diningPlanEligible && Intrinsics.areEqual(this.diningPlanInformation, expressCheckoutResponseDto.diningPlanInformation) && Intrinsics.areEqual(this.termsAndConditions, expressCheckoutResponseDto.termsAndConditions) && Intrinsics.areEqual(this.deliveryOption, expressCheckoutResponseDto.deliveryOption) && Intrinsics.areEqual(this.storeId, expressCheckoutResponseDto.storeId) && Intrinsics.areEqual(this.nextSteps, expressCheckoutResponseDto.nextSteps) && this.supportsInsurance == expressCheckoutResponseDto.supportsInsurance && this.insuranceSellable == expressCheckoutResponseDto.insuranceSellable && this.supportsDeliverySkip == expressCheckoutResponseDto.supportsDeliverySkip && Intrinsics.areEqual(this.guests, expressCheckoutResponseDto.guests) && Intrinsics.areEqual(this.submissionContext, expressCheckoutResponseDto.submissionContext) && Intrinsics.areEqual(this.bookingDate, expressCheckoutResponseDto.bookingDate) && Intrinsics.areEqual(this.bookingErrors, expressCheckoutResponseDto.bookingErrors) && Intrinsics.areEqual(this.guestProfile, expressCheckoutResponseDto.guestProfile) && Intrinsics.areEqual(this.orderItems, expressCheckoutResponseDto.orderItems) && Intrinsics.areEqual(this.calendars, expressCheckoutResponseDto.calendars) && Intrinsics.areEqual(this.calendarNames, expressCheckoutResponseDto.calendarNames) && this.holdEligible == expressCheckoutResponseDto.holdEligible && this.maxHoldDays == expressCheckoutResponseDto.maxHoldDays && this.soCalAffiliation == expressCheckoutResponseDto.soCalAffiliation && Intrinsics.areEqual(this.orderType, expressCheckoutResponseDto.orderType) && this.taxExemptOrganization == expressCheckoutResponseDto.taxExemptOrganization && this.dtg == expressCheckoutResponseDto.dtg && this.isGift == expressCheckoutResponseDto.isGift && this.isGiftable == expressCheckoutResponseDto.isGiftable && Intrinsics.areEqual(this.monthlyPaymentAmount, expressCheckoutResponseDto.monthlyPaymentAmount) && Intrinsics.areEqual(this.downPaymentAmount, expressCheckoutResponseDto.downPaymentAmount);
    }

    @NotNull
    public final String getBalanceDueDate() {
        return this.balanceDueDate;
    }

    @Nullable
    public final String getBookingDate() {
        return this.bookingDate;
    }

    @Nullable
    public final List<BookingError> getBookingErrors() {
        return this.bookingErrors;
    }

    @NotNull
    public final String getBookingTermsAndConditions() {
        return this.bookingTermsAndConditions;
    }

    @Nullable
    public final Map<VisitDayName, CalendarNameDto> getCalendarNames() {
        return this.calendarNames;
    }

    @Nullable
    public final Map<String, CalendarDto> getCalendars() {
        return this.calendars;
    }

    @NotNull
    public final List<ConfirmationEmailDto> getConfirmationEmails() {
        return this.confirmationEmails;
    }

    @NotNull
    public final DeliveryOptionDto getDeliveryOption() {
        return this.deliveryOption;
    }

    @NotNull
    public final String getDepositDueDate() {
        return this.depositDueDate;
    }

    public final boolean getDiningPlanEligible() {
        return this.diningPlanEligible;
    }

    @NotNull
    public final DiningPlanInformationDto getDiningPlanInformation() {
        return this.diningPlanInformation;
    }

    @Nullable
    public final DownPaymentAmountDto getDownPaymentAmount() {
        return this.downPaymentAmount;
    }

    public final boolean getDtg() {
        return this.dtg;
    }

    @NotNull
    public final GuestProfileDto getGuestProfile() {
        return this.guestProfile;
    }

    @NotNull
    public final List<GuestDto> getGuests() {
        return this.guests;
    }

    public final boolean getHoldEligible() {
        return this.holdEligible;
    }

    public final boolean getInsuranceSellable() {
        return this.insuranceSellable;
    }

    @NotNull
    public final HashMap<String, LinkDto> getLinks() {
        return this.links;
    }

    public final int getMaxHoldDays() {
        return this.maxHoldDays;
    }

    @Nullable
    public final MonthlyPaymentAmountDto getMonthlyPaymentAmount() {
        return this.monthlyPaymentAmount;
    }

    @NotNull
    public final NextStepsDto getNextSteps() {
        return this.nextSteps;
    }

    @NotNull
    public final OrderItemsDto getOrderItems() {
        return this.orderItems;
    }

    @NotNull
    public final String getOrderType() {
        return this.orderType;
    }

    @Nullable
    public final List<PaymentDto> getPayments() {
        return this.payments;
    }

    public final boolean getPrepayAnyway() {
        return this.prepayAnyway;
    }

    @NotNull
    public final PricingDto getPricing() {
        return this.pricing;
    }

    @NotNull
    public final RemainingBalanceDto getRemainingBalance() {
        return this.remainingBalance;
    }

    @NotNull
    public final String getSelectedDeliveryOption() {
        return this.selectedDeliveryOption;
    }

    @NotNull
    public final ShipToNameDto getShipToName() {
        return this.shipToName;
    }

    @NotNull
    public final ShippingAddressDto getShippingAddress() {
        return this.shippingAddress;
    }

    @Nullable
    public final ShippingCostDto getShippingCost() {
        return this.shippingCost;
    }

    @NotNull
    public final ShippingPhoneDto getShippingPhone() {
        return this.shippingPhone;
    }

    public final boolean getSoCalAffiliation() {
        return this.soCalAffiliation;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getStoreId() {
        return this.storeId;
    }

    @NotNull
    public final SubmissionContextDto getSubmissionContext() {
        return this.submissionContext;
    }

    public final boolean getSupportsDeliverySkip() {
        return this.supportsDeliverySkip;
    }

    public final boolean getSupportsInsurance() {
        return this.supportsInsurance;
    }

    @NotNull
    public final String getSwid() {
        return this.swid;
    }

    public final boolean getTaxExemptOrganization() {
        return this.taxExemptOrganization;
    }

    @NotNull
    public final TermsAndConditionsDto getTermsAndConditions() {
        return this.termsAndConditions;
    }

    @NotNull
    public final TotalDepositDue getTotalDepositDue() {
        return this.totalDepositDue;
    }

    @NotNull
    public final String getTotalNumberOfItems() {
        return this.totalNumberOfItems;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((((this.links.hashCode() * 31) + this.shippingAddress.hashCode()) * 31) + this.shippingPhone.hashCode()) * 31) + this.shipToName.hashCode()) * 31;
        ShippingCostDto shippingCostDto = this.shippingCost;
        int iHashCode2 = (((iHashCode + (shippingCostDto == null ? 0 : shippingCostDto.hashCode())) * 31) + this.pricing.hashCode()) * 31;
        List<PaymentDto> list = this.payments;
        int iHashCode3 = (((((((((((((((((((((((((((((((((((((((((((((((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.remainingBalance.hashCode()) * 31) + this.selectedDeliveryOption.hashCode()) * 31) + this.totalNumberOfItems.hashCode()) * 31) + this.status.hashCode()) * 31) + this.type.hashCode()) * 31) + this.bookingTermsAndConditions.hashCode()) * 31) + this.confirmationEmails.hashCode()) * 31) + this.totalDepositDue.hashCode()) * 31) + this.balanceDueDate.hashCode()) * 31) + this.depositDueDate.hashCode()) * 31) + this.swid.hashCode()) * 31) + Boolean.hashCode(this.prepayAnyway)) * 31) + Boolean.hashCode(this.diningPlanEligible)) * 31) + this.diningPlanInformation.hashCode()) * 31) + this.termsAndConditions.hashCode()) * 31) + this.deliveryOption.hashCode()) * 31) + this.storeId.hashCode()) * 31) + this.nextSteps.hashCode()) * 31) + Boolean.hashCode(this.supportsInsurance)) * 31) + Boolean.hashCode(this.insuranceSellable)) * 31) + Boolean.hashCode(this.supportsDeliverySkip)) * 31) + this.guests.hashCode()) * 31) + this.submissionContext.hashCode()) * 31;
        String str = this.bookingDate;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<BookingError> list2 = this.bookingErrors;
        int iHashCode5 = (((((iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.guestProfile.hashCode()) * 31) + this.orderItems.hashCode()) * 31;
        Map<String, CalendarDto> map = this.calendars;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        Map<VisitDayName, CalendarNameDto> map2 = this.calendarNames;
        int iHashCode7 = (((((((((((((((((iHashCode6 + (map2 == null ? 0 : map2.hashCode())) * 31) + Boolean.hashCode(this.holdEligible)) * 31) + Integer.hashCode(this.maxHoldDays)) * 31) + Boolean.hashCode(this.soCalAffiliation)) * 31) + this.orderType.hashCode()) * 31) + Boolean.hashCode(this.taxExemptOrganization)) * 31) + Boolean.hashCode(this.dtg)) * 31) + Boolean.hashCode(this.isGift)) * 31) + Boolean.hashCode(this.isGiftable)) * 31;
        MonthlyPaymentAmountDto monthlyPaymentAmountDto = this.monthlyPaymentAmount;
        int iHashCode8 = (iHashCode7 + (monthlyPaymentAmountDto == null ? 0 : monthlyPaymentAmountDto.hashCode())) * 31;
        DownPaymentAmountDto downPaymentAmountDto = this.downPaymentAmount;
        return iHashCode8 + (downPaymentAmountDto != null ? downPaymentAmountDto.hashCode() : 0);
    }

    public final boolean isGift() {
        return this.isGift;
    }

    public final boolean isGiftable() {
        return this.isGiftable;
    }

    @NotNull
    public String toString() {
        return "ExpressCheckoutResponseDto(links=" + this.links + ", shippingAddress=" + this.shippingAddress + ", shippingPhone=" + this.shippingPhone + ", shipToName=" + this.shipToName + ", shippingCost=" + this.shippingCost + ", pricing=" + this.pricing + ", payments=" + this.payments + ", remainingBalance=" + this.remainingBalance + ", selectedDeliveryOption=" + this.selectedDeliveryOption + ", totalNumberOfItems=" + this.totalNumberOfItems + ", status=" + this.status + ", type=" + this.type + ", bookingTermsAndConditions=" + this.bookingTermsAndConditions + ", confirmationEmails=" + this.confirmationEmails + ", totalDepositDue=" + this.totalDepositDue + ", balanceDueDate=" + this.balanceDueDate + ", depositDueDate=" + this.depositDueDate + ", swid=" + this.swid + ", prepayAnyway=" + this.prepayAnyway + ", diningPlanEligible=" + this.diningPlanEligible + ", diningPlanInformation=" + this.diningPlanInformation + ", termsAndConditions=" + this.termsAndConditions + ", deliveryOption=" + this.deliveryOption + ", storeId=" + this.storeId + ", nextSteps=" + this.nextSteps + ", supportsInsurance=" + this.supportsInsurance + ", insuranceSellable=" + this.insuranceSellable + ", supportsDeliverySkip=" + this.supportsDeliverySkip + ", guests=" + this.guests + ", submissionContext=" + this.submissionContext + ", bookingDate=" + this.bookingDate + ", bookingErrors=" + this.bookingErrors + ", guestProfile=" + this.guestProfile + ", orderItems=" + this.orderItems + ", calendars=" + this.calendars + ", calendarNames=" + this.calendarNames + ", holdEligible=" + this.holdEligible + ", maxHoldDays=" + this.maxHoldDays + ", soCalAffiliation=" + this.soCalAffiliation + ", orderType=" + this.orderType + ", taxExemptOrganization=" + this.taxExemptOrganization + ", dtg=" + this.dtg + ", isGift=" + this.isGift + ", isGiftable=" + this.isGiftable + ", monthlyPaymentAmount=" + this.monthlyPaymentAmount + ", downPaymentAmount=" + this.downPaymentAmount + ")";
    }
}
