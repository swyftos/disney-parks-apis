package com.disney.wdpro.dinecheckin.common.copy;

import android.content.Context;
import com.disney.wdpro.commons.monitor.ArgumentFormat;
import com.disney.wdpro.commons.monitor.StringExtKt;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.common.copy.entity.DineCheckInCopy;
import com.disney.wdpro.dinecheckin.dine.TimeFormatUtility;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.DynamicContent;
import com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.WalkUpSettings;
import com.disney.wdpro.dinecheckin.services.walkup.model.WaitTimesResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.WaitTimesSettings;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0003\bÂ\u0002\b\u0007\u0018\u0000 \u0080\u00032\u00020\u0001:\u0002\u0080\u0003B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\n2\b\b\u0001\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u000eJ\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u0014J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u0014J\u0019\u0010\u001e\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\u000eJ\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010\u000eJ\u0017\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020\nH\u0016¢\u0006\u0004\b%\u0010\u000eJ\u001f\u0010&\u001a\u00020\f2\u0006\u0010$\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\f2\u0006\u0010(\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010\u000eJ\u0017\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010\u000eJ\u0017\u0010-\u001a\u00020\f2\u0006\u0010,\u001a\u00020\fH\u0016¢\u0006\u0004\b-\u0010\u0014J\u0017\u0010.\u001a\u00020\f2\u0006\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b.\u0010\u000eJ\u0017\u00100\u001a\u00020\f2\u0006\u0010/\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u0010\u000eJ\u0017\u00102\u001a\u00020\f2\u0006\u00101\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u0010\u000eJ\u0017\u00103\u001a\u00020\f2\u0006\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b3\u0010\u000eJ\u0017\u00105\u001a\u00020\f2\u0006\u00104\u001a\u00020\fH\u0016¢\u0006\u0004\b5\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00108R\u001d\u0010>\u001a\u0004\u0018\u0001098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R$\u0010@\u001a\u0004\u0018\u00010?8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0014\u0010M\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0014\u0010O\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010LR\u0014\u0010Q\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010LR\u0014\u0010S\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010LR\u0014\u0010U\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010LR\u0014\u0010W\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u0010LR\u0014\u0010Y\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bX\u0010LR\u0014\u0010[\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010LR\u0014\u0010]\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010LR\u0014\u0010`\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0014\u0010b\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u0010_R\u0014\u0010d\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bc\u0010LR\u0014\u0010f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\be\u0010LR\u0014\u0010h\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bg\u0010LR\u0014\u0010j\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bi\u0010LR\u0014\u0010l\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bk\u0010LR\u0014\u0010n\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bm\u0010LR\u0014\u0010p\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bo\u0010LR\u0014\u0010r\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bq\u0010LR\u0014\u0010t\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bs\u0010LR\u0014\u0010v\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bu\u0010LR\u0014\u0010x\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bw\u0010LR\u0014\u0010z\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\by\u0010LR\u0014\u0010|\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b{\u0010LR\u0014\u0010~\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b}\u0010LR\u0015\u0010\u0080\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010_R\u0016\u0010\u0082\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010LR\u0016\u0010\u0084\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010LR\u0016\u0010\u0086\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010LR\u0016\u0010\u0088\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0001\u0010LR\u0016\u0010\u008a\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010LR\u0016\u0010\u008c\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0001\u0010LR\u0016\u0010\u008e\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008d\u0001\u0010LR\u0016\u0010\u0090\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008f\u0001\u0010LR\u0015\u0010\u0019\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0091\u0001\u0010LR\u0016\u0010\u0093\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010LR\u0016\u0010\u0095\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010LR\u0016\u0010\u0097\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0096\u0001\u0010LR\u0016\u0010\u0099\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0098\u0001\u0010LR\u0015\u0010\u0013\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010LR\u0015\u0010\u0016\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009b\u0001\u0010LR\u0016\u0010\u009d\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009c\u0001\u0010LR\u0016\u0010\u009f\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010LR\u0016\u0010¡\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b \u0001\u0010LR\u0016\u0010£\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¢\u0001\u0010LR\u0016\u0010¥\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¤\u0001\u0010LR\u0016\u0010§\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¦\u0001\u0010LR\u0016\u0010©\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¨\u0001\u0010LR\u0016\u0010«\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bª\u0001\u0010LR\u0016\u0010\u00ad\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¬\u0001\u0010LR\u0016\u0010¯\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b®\u0001\u0010LR\u0016\u0010±\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b°\u0001\u0010LR\u0016\u0010³\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b²\u0001\u0010LR\u0016\u0010µ\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b´\u0001\u0010LR\u0016\u0010·\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010LR\u0016\u0010¹\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¸\u0001\u0010LR\u0016\u0010»\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bº\u0001\u0010LR\u0016\u0010½\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¼\u0001\u0010LR\u0016\u0010¿\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010LR\u0016\u0010Á\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÀ\u0001\u0010LR\u0016\u0010Ã\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÂ\u0001\u0010LR\u0016\u0010Å\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÄ\u0001\u0010LR\u0016\u0010Ç\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÆ\u0001\u0010LR\u0016\u0010É\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÈ\u0001\u0010LR\u0016\u0010Ë\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÊ\u0001\u0010LR\u0016\u0010Í\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÌ\u0001\u0010LR\u0016\u0010Ï\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÎ\u0001\u0010LR\u0016\u0010Ñ\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÐ\u0001\u0010LR\u0016\u0010Ó\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÒ\u0001\u0010LR\u0016\u0010Õ\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÔ\u0001\u0010LR\u0016\u0010×\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÖ\u0001\u0010LR\u0016\u0010Ù\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bØ\u0001\u0010LR\u0016\u0010Û\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÚ\u0001\u0010LR\u0016\u0010Ý\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÜ\u0001\u0010LR\u0016\u0010ß\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÞ\u0001\u0010LR\u0016\u0010á\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bà\u0001\u0010LR\u0016\u0010ã\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bâ\u0001\u0010LR\u0016\u0010å\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bä\u0001\u0010LR\u0016\u0010ç\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bæ\u0001\u0010LR\u0016\u0010é\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bè\u0001\u0010LR\u0016\u0010ë\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bê\u0001\u0010LR\u0016\u0010í\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bì\u0001\u0010LR\u0016\u0010ï\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bî\u0001\u0010LR\u0016\u0010ñ\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bð\u0001\u0010LR\u0016\u0010ó\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bò\u0001\u0010LR\u0016\u0010õ\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bô\u0001\u0010LR\u0016\u0010÷\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bö\u0001\u0010LR\u0016\u0010ù\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bø\u0001\u0010LR\u0016\u0010û\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bú\u0001\u0010LR\u0016\u0010ý\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bü\u0001\u0010LR\u0016\u0010ÿ\u0001\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bþ\u0001\u0010LR\u0016\u0010\u0081\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0002\u0010LR\u0016\u0010\u0083\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0082\u0002\u0010LR\u0016\u0010\u0085\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0002\u0010LR\u0016\u0010\u0087\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0086\u0002\u0010LR\u0016\u0010\u0089\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0088\u0002\u0010LR\u0016\u0010\u008b\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008a\u0002\u0010LR\u0016\u0010\u008d\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008c\u0002\u0010LR\u0016\u0010\u008f\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008e\u0002\u0010LR\u0016\u0010\u0091\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0090\u0002\u0010LR\u0016\u0010\u0093\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0092\u0002\u0010LR\u0016\u0010\u0095\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0094\u0002\u0010LR\u0016\u0010\u0097\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0096\u0002\u0010LR\u0016\u0010\u0099\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0098\u0002\u0010LR\u0016\u0010\u009b\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009a\u0002\u0010LR\u0016\u0010\u009d\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009c\u0002\u0010LR\u0016\u0010\u009f\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009e\u0002\u0010LR\u0016\u0010¡\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b \u0002\u0010LR\u0016\u0010£\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¢\u0002\u0010LR\u0016\u0010¥\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¤\u0002\u0010LR\u0016\u0010§\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¦\u0002\u0010LR\u0016\u0010©\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¨\u0002\u0010LR\u0016\u0010«\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bª\u0002\u0010LR\u0016\u0010\u00ad\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¬\u0002\u0010LR\u0016\u0010¯\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b®\u0002\u0010LR\u0016\u0010±\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b°\u0002\u0010LR\u0016\u0010³\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b²\u0002\u0010LR\u0016\u0010µ\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b´\u0002\u0010LR\u0016\u0010·\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¶\u0002\u0010LR\u0016\u0010¹\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¸\u0002\u0010LR\u0016\u0010»\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bº\u0002\u0010LR\u0016\u0010½\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¼\u0002\u0010LR\u0016\u0010¿\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¾\u0002\u0010LR\u0016\u0010Á\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÀ\u0002\u0010LR\u0016\u0010Ã\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÂ\u0002\u0010LR\u0016\u0010Å\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÄ\u0002\u0010LR\u0016\u0010Ç\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÆ\u0002\u0010LR\u0016\u0010É\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÈ\u0002\u0010LR\u0016\u0010Ë\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÊ\u0002\u0010LR\u0016\u0010Í\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÌ\u0002\u0010LR\u0016\u0010Ï\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÎ\u0002\u0010LR\u0016\u0010Ñ\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÐ\u0002\u0010LR\u0016\u0010Ó\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÒ\u0002\u0010LR\u0016\u0010Õ\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÔ\u0002\u0010LR\u0016\u0010×\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÖ\u0002\u0010LR\u0016\u0010Ù\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bØ\u0002\u0010LR\u0016\u0010Û\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÚ\u0002\u0010LR\u0016\u0010Ý\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÜ\u0002\u0010LR\u0016\u0010ß\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÞ\u0002\u0010LR\u0016\u0010á\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bà\u0002\u0010LR\u0016\u0010ã\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bâ\u0002\u0010_R\u0016\u0010å\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bä\u0002\u0010LR\u0016\u0010ç\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bæ\u0002\u0010LR\u0016\u0010é\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bè\u0002\u0010LR\u0016\u0010ë\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bê\u0002\u0010LR\u0016\u0010í\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bì\u0002\u0010LR\u0016\u0010ï\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bî\u0002\u0010LR\u0016\u0010ñ\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bð\u0002\u0010LR\u0016\u0010ó\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bò\u0002\u0010LR\u0016\u0010õ\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bô\u0002\u0010LR\u0016\u0010÷\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bö\u0002\u0010LR\u0016\u0010ù\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bø\u0002\u0010_R\u0016\u0010û\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bú\u0002\u0010LR\u0016\u0010ý\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bü\u0002\u0010LR\u0016\u0010ÿ\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bþ\u0002\u0010L¨\u0006\u0081\u0003"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProviderImpl;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyRepository;", "repository", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyRepository;Landroid/content/Context;Lcom/disney/wdpro/commons/x;)V", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "", "getString", "(I)Ljava/lang/String;", "resId", "getInteger", "(I)I", CheckInServiceConstantsKt.PROPERTY_TITLE, "walkUpReservationRequiredAffiliationTitle", "(Ljava/lang/String;)Ljava/lang/String;", "message", "walkUpReservationRequiredAffiliationMessage", "partySize", "formatBasedOnPartySize", "formatMin", "partyMaxErrorText", "getPartyMaxErrorTextAccessibility", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;", "waitTimesResponse", "getMaxPartySize", "(Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;)I", "waitTime", "getWaitTimeString", "additionalGuest", "increasePartySizeDisclaimerText", "originalPartySize", "increasePartySizeOneGuestDisclaimerText", "increasePartySizeDefaultDisclaimerText", "(II)Ljava/lang/String;", "maxPartySize", "walkupPartyMixAddGuestsDisclaimer", "gratuityLimit", "getGratuityWarning", "header", "viewCtaAccessibility", "confirmationWaitTimeString", "waitTimeDecrease", "getWaitTimeDecrease", "waitTimeIncrease", "getWaitTimeIncrease", "cardReservationWaitTime", "dateTime", "cardReservationCreatedDateTime", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyRepository;", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$Screens;", "screens$delegate", "Lkotlin/Lazy;", "getScreens", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$Screens;", "screens", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "locationSettings", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "getLocationSettings", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "setLocationSettings", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;)V", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;", "getWaitTimesResponse", "()Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;", "setWaitTimesResponse", "(Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;)V", "getWalkUpReservationRequiredAffiliationButton", "()Ljava/lang/String;", "walkUpReservationRequiredAffiliationButton", "getWalkUpCancelAlertTitle", "walkUpCancelAlertTitle", "getWalkUpCancelAlertMessage", "walkUpCancelAlertMessage", "getWalkUpCancelAlertPositiveOption", "walkUpCancelAlertPositiveOption", "getWalkUpCancelAlertPositiveOptionAccessibility", "walkUpCancelAlertPositiveOptionAccessibility", "getWalkUpCancelAlertNegativeOption", "walkUpCancelAlertNegativeOption", "getWalkUpCancelAlertNegativeOptionAccessibility", "walkUpCancelAlertNegativeOptionAccessibility", "getWalkUpCancelErrorBannerTitle", "walkUpCancelErrorBannerTitle", "getWalkUpCancelErrorBannerMessage", "walkUpCancelErrorBannerMessage", "getWaitTimeDefaultPartySize", "()I", "waitTimeDefaultPartySize", "getWaitTimeIdleTimeInMinutes", "waitTimeIdleTimeInMinutes", "getWaitTimeJoinTheWalkUpListTitle", "waitTimeJoinTheWalkUpListTitle", "getWaitTimeJoinTheWalkUpListSubTitle", "waitTimeJoinTheWalkUpListSubTitle", "getWaitTimeStepperTitle", "waitTimeStepperTitle", "getWaitTimeStepperSubTitle", "waitTimeStepperSubTitle", "getWaitTimeStepperPartySizeMaxWarning", "waitTimeStepperPartySizeMaxWarning", "getWaitTimeEstimatedText", "waitTimeEstimatedText", "getWaitTimeEstimatedUnit", "waitTimeEstimatedUnit", "getWaitTimeNoteLabel", "waitTimeNoteLabel", "getWaitTimeNoteText", "waitTimeNoteText", "getWaitTimeContinueCTA", "waitTimeContinueCTA", "getWaitTimeErrorCloseCTA", "waitTimeErrorCloseCTA", "getWaitTimeErrorViewMoreRestaurantsCTA", "waitTimeErrorViewMoreRestaurantsCTA", "getWalkUpReservationTooFarAlertTitle", "walkUpReservationTooFarAlertTitle", "getWalkUpReservationTooFarAlertMessage", "walkUpReservationTooFarAlertMessage", "getMaxWaitTimeInMinutes", "maxWaitTimeInMinutes", "getWalkUpErrorLocationClosedTitle", "walkUpErrorLocationClosedTitle", "getWalkUpErrorLocationClosedMessage", "walkUpErrorLocationClosedMessage", "getWalkUpErrorDisabledTitle", "walkUpErrorDisabledTitle", "getWalkUpErrorDisabledMessage", "walkUpErrorDisabledMessage", "getWalkUpErrorGenericTitle", "walkUpErrorGenericTitle", "getWalkUpErrorGenericMessage", "walkUpErrorGenericMessage", "getAlreadyOnTheListTitle", "alreadyOnTheListTitle", "getAlreadyOnTheListMessage", "alreadyOnTheListMessage", "getFormatMin", "getConflictScreenTitle", "conflictScreenTitle", "getConflictScreenSubtitle", "conflictScreenSubtitle", "getConflictScreenSeparator", "conflictScreenSeparator", "getRestaurantNotOperatingText", "restaurantNotOperatingText", "getWalkUpReservationRequiredAffiliationTitle", "getWalkUpReservationRequiredAffiliationMessage", "getLocationServicesDisabledTitle", "locationServicesDisabledTitle", "getLocationServicesDisabledSubtitle", "locationServicesDisabledSubtitle", "getWalkUpErrorCapacityErrorTitle", "walkUpErrorCapacityErrorTitle", "getWalkUpErrorCapacityErrorMessage", "walkUpErrorCapacityErrorMessage", "getMaxWaitTimeErrorText", "maxWaitTimeErrorText", "getStartCheckInCTA", "startCheckInCTA", "getErrorTitle", "errorTitle", "getCheckInUnavailable", "checkInUnavailable", "getCheckInErrorTitle", "checkInErrorTitle", "getCheckInErrorMessage", "checkInErrorMessage", "getCheckInNotAllowedAlertTitle", "checkInNotAllowedAlertTitle", "getCheckInNotAllowedAlertMessage", "checkInNotAllowedAlertMessage", "getPreciseLocationRequiredHeader", "preciseLocationRequiredHeader", "getPreciseLocationRequiredTitle", "preciseLocationRequiredTitle", "getPreciseLocationRequiredSubTitle", "preciseLocationRequiredSubTitle", "getPreciseLocationRequiredCta", "preciseLocationRequiredCta", "getLocationPermissionDeniedTitle", "locationPermissionDeniedTitle", "getLocationPermissionDeniedMessage", "locationPermissionDeniedMessage", "getLocationPermissionDeniedSettingsDialogTitle", "locationPermissionDeniedSettingsDialogTitle", "getLocationPermissionDeniedSettingsDialogMessage", "locationPermissionDeniedSettingsDialogMessage", "getLocationPermissionDeniedSettingsPositiveButton", "locationPermissionDeniedSettingsPositiveButton", "getLocationPermissionDeniedSettingsNegativeButton", "locationPermissionDeniedSettingsNegativeButton", "getLocationPermissionDisabledHeader", "locationPermissionDisabledHeader", "getCheckInLocationPermissionDisabledMessage", "checkInLocationPermissionDisabledMessage", "getContactTitle", "contactTitle", "getContactSectionHeader", "contactSectionHeader", "getContactSectionFirstName", "contactSectionFirstName", "getContactSectionLastName", "contactSectionLastName", "getInvalidPhoneNumberErrorMessage", "invalidPhoneNumberErrorMessage", "getNotificationsModuleTitle", "notificationsModuleTitle", "getNotificationsModuleNotificationsEnabledReminder", "notificationsModuleNotificationsEnabledReminder", "getNotificationsModuleNotificationsEnabledIcon", "notificationsModuleNotificationsEnabledIcon", "getNotificationsModuleSmsReminder", "notificationsModuleSmsReminder", "getNotificationsModuleSmsIcon", "notificationsModuleSmsIcon", "getNotificationsModuleSmsDisclaimer", "notificationsModuleSmsDisclaimer", "getNotificationsModulePrivacyRights", "notificationsModulePrivacyRights", "getSubmitHalfStackMessage", "submitHalfStackMessage", "getSubmitHalfStackConfirmCTA", "submitHalfStackConfirmCTA", "getSubmitHalfStackCancelCTA", "submitHalfStackCancelCTA", "getIncreasePartySizeSingularDisclaimerText", "increasePartySizeSingularDisclaimerText", "getDefaultGratuityWarning", "defaultGratuityWarning", "getNoPrefix", "noPrefix", "getNext", "next", "getSkip", "skip", "getContinueCta", "continueCta", "getSubmitButtonText", "submitButtonText", "getViewedStatus", "viewedStatus", "getEdit", "edit", "getView", "view", "getEditCtaAccessibility", "editCtaAccessibility", "getRegexUSPhone", "regexUSPhone", "getCheckInTimeSubtitle", "checkInTimeSubtitle", "getWalkUpTimeSubtitle", "walkUpTimeSubtitle", "getWalkUpListScreenTitle", "walkUpListScreenTitle", "getCheckInScreenTitle", "checkInScreenTitle", "getViewMenuCta", "viewMenuCta", "getViewMenuCtaAccessibility", "viewMenuCtaAccessibility", "getCheckInConfirmationMessage", "checkInConfirmationMessage", "getWalkUpConfirmationMessage", "walkUpConfirmationMessage", "getConfirmationSubHeader", "confirmationSubHeader", "getCheckInReservationTimeSubtitle", "checkInReservationTimeSubtitle", "getWalkUpMealPeriodWarning", "walkUpMealPeriodWarning", "getRemoveFromListButtonText", "removeFromListButtonText", "getDoneButtonText", "doneButtonText", "getTextMessageWarning", "textMessageWarning", "getTextAndNotificationWarning", "textAndNotificationWarning", "getNotificationWarning", "notificationWarning", "getNoTextOrNotificationWarning", "noTextOrNotificationWarning", "getCheckInConfirmationScreenHeader", "checkInConfirmationScreenHeader", "getWalkUpConfirmationScreenHeader", "walkUpConfirmationScreenHeader", "getCheckInLoadingText", "checkInLoadingText", "getWaitTimesIconClock", "waitTimesIconClock", "getWaitTimesIconDining", "waitTimesIconDining", "getGetGenericSubmitErrorTitle", "getGenericSubmitErrorTitle", "getGetGenericSubmitErrorMessage", "getGenericSubmitErrorMessage", "getGetLocationClosedSubmitErrorTitle", "getLocationClosedSubmitErrorTitle", "getGetLocationClosedSubmitErrorMessage", "getLocationClosedSubmitErrorMessage", "getGetCheckInSubmitErrorTitle", "getCheckInSubmitErrorTitle", "getGetCheckInSubmitErrorMessage", "getCheckInSubmitErrorMessage", "getAccessibilityFormatAlert", "accessibilityFormatAlert", "getAccessibilityFormatHeading", "accessibilityFormatHeading", "getNoNearRestaurants", "noNearRestaurants", "getNoOtherRestaurants", "noOtherRestaurants", "getDetailBaseParty", "detailBaseParty", "getClose", "close", "getViewMoreRestaurants", "viewMoreRestaurants", "getWalkUpListLoadingMessage", "walkUpListLoadingMessage", "getWalkUpListUnavailableTitle", "walkUpListUnavailableTitle", "getWalkUpListUnavailableMessage", "walkUpListUnavailableMessage", "getResultTitleWalkUpList", "resultTitleWalkUpList", "getWalkUpListScreenHeader", "walkUpListScreenHeader", "getWalkUpErrorTitle", "walkUpErrorTitle", "getWalkUpErrorMessage", "walkUpErrorMessage", "getNearMeLocationsSectionHeader", "nearMeLocationsSectionHeader", "getOtherLocationsSectionHeader", "otherLocationsSectionHeader", "getAvailableToJoinSectionHeader", "availableToJoinSectionHeader", "getTooFarAwaySectionHeader", "tooFarAwaySectionHeader", "getUnavailableSectionHeader", "unavailableSectionHeader", "getWalkUpReservationTooFarAlertButton", "walkUpReservationTooFarAlertButton", "getMaxDistanceInMeters", "maxDistanceInMeters", "getWalkUpListFooterDisclaimer", "walkUpListFooterDisclaimer", "getWalkUpReservationTooFarMessage", "walkUpReservationTooFarMessage", "getWalkUpReservationTooFarMessageAccessibility", "walkUpReservationTooFarMessageAccessibility", "getWalkUpReservationUnavailableMessage", "walkUpReservationUnavailableMessage", "getWalkUpReservationUnavailableMessageAccessibility", "walkUpReservationUnavailableMessageAccessibility", "getLocationServicesDisabledScreenTitle", "locationServicesDisabledScreenTitle", "getAccessibilityDollarSignSingular", "accessibilityDollarSignSingular", "getAccessibilityDollarSignPlural", "accessibilityDollarSignPlural", "getWalkUpErrorJoinCapacityErrorTitle", "walkUpErrorJoinCapacityErrorTitle", "getWalkUpErrorJoinCapacityErrorMessage", "walkUpErrorJoinCapacityErrorMessage", "getDefaultPartySize", "defaultPartySize", "getEstimatedWaitTimeNow", "estimatedWaitTimeNow", "getPreCheckInLoadingMessage", "preCheckInLoadingMessage", "getCardCancelWalUpCta", "cardCancelWalUpCta", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineCheckInCopyProviderImpl implements DineCheckInCopyProvider {

    @NotNull
    private static final String CURRENT_PARTY_SIZE_TARGET = "${currentPartySize}";

    @NotNull
    private static final String INCREASE_PARTY_SIZE_TARGET = "${increasePartySizeValue}";

    @NotNull
    private static final String NUM_TARGET = "${num}";

    @NotNull
    private final Context context;

    @Nullable
    private LocationSettingsResponse locationSettings;

    @NotNull
    private final DineCheckInCopyRepository repository;

    /* JADX INFO: renamed from: screens$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy screens;

    @NotNull
    private final com.disney.wdpro.commons.x time;

    @Nullable
    private WaitTimesResponse waitTimesResponse;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProviderImpl$Companion;", "", "<init>", "()V", "CURRENT_PARTY_SIZE_TARGET", "", "INCREASE_PARTY_SIZE_TARGET", "NUM_TARGET", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Inject
    public DineCheckInCopyProviderImpl(@NotNull DineCheckInCopyRepository dineCheckInCopyRepository, @NotNull Context context, @NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(dineCheckInCopyRepository, "repository");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.repository = dineCheckInCopyRepository;
        this.context = context;
        this.time = xVar;
        this.screens = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.n3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl.screens_delegate$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_alreadyOnTheListMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_already_on_the_list_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_alreadyOnTheListTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_already_on_the_list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_availableToJoinSectionHeader_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_list_available_to_join);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_cardCancelWalUpCta_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_cancel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkInConfirmationMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_checked_in_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkInConfirmationScreenHeader_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_confirmation_screen_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkInErrorMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_submit_error_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkInErrorTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_submit_error_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkInLoadingText_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_submit_loading_description);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkInLocationPermissionDisabledMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_location_services_sub_header);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkInReservationTimeSubtitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_confirmation_reservation_time_subitlte);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkInScreenTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_check_in_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkInTimeSubtitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_questionnaire_check_in_time_subtitle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkInUnavailable_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_error_sub_header);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_close_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_close_cta);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationSubHeader_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_confirmation_sub_header);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_conflictScreenSeparator_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_conflict_separator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_conflictScreenSubtitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_conflict_subtitle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_conflictScreenTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_conflict_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_contactSectionFirstName_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_contact_first_name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_contactSectionHeader_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_contact_header);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_contactSectionLastName_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_contact_last_name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_contactTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_contact_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_continueCta_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_continue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_defaultGratuityWarning_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_default_gratuity_warning_text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_detailBaseParty_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_list_party_mix_disclaimer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_doneButtonText_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_done);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_edit_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_edit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_errorTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_error_screen_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_estimatedWaitTimeNow_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_list_estimated_wait_now);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_getCheckInSubmitErrorMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_error_sub_header);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_getCheckInSubmitErrorTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_error_screen_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_getGenericSubmitErrorMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_submit_generic_error_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_getGenericSubmitErrorTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_submit_generic_error_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_getLocationClosedSubmitErrorMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_error_location_closed_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_getLocationClosedSubmitErrorTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_error_location_closed_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_increasePartySizeSingularDisclaimerText_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_increase_party_size_singular_guest_singular_additional_disclaimer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationPermissionDeniedMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.permission_denied_location_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationPermissionDeniedSettingsDialogMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_list_location_services_disabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationPermissionDeniedSettingsDialogTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_location_services_disabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationPermissionDeniedSettingsNegativeButton_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dialog_cancel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationPermissionDeniedSettingsPositiveButton_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.action_settings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationPermissionDeniedTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.permission_denied_location_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationPermissionDisabledHeader_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_location_services_screen_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationServicesDisabledScreenTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_list_location_services_disabled_screen_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationServicesDisabledSubtitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_list_location_services_disabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationServicesDisabledTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_error_header);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_maxWaitTimeErrorText_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.wait_time_max_part_alert);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_nearMeLocationsSectionHeader_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_list_near_me_locations);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_next_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_next);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_noNearRestaurants_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_no_near_walk_up_restaurants);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_noOtherRestaurants_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_no_other_walk_up_restaurants);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_noPrefix_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.no_prefix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_noTextOrNotificationWarning_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_summary_no_text_or_notification_warning);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_notificationWarning_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_summary_notification_warning);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_notificationsModuleNotificationsEnabledIcon_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_questionnaire_notifications_module_notifications_enabled_icon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_notificationsModuleNotificationsEnabledReminder_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_questionnaire_notifications_module_notifications_enabled_reminder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_notificationsModulePrivacyRights_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_questionnaire_notifications_module_privacy_rights);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_notificationsModuleSmsDisclaimer_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_questionnaire_notifications_module_sms_disclaimer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_notificationsModuleSmsIcon_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_questionnaire_notifications_module_sms_icon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_notificationsModuleSmsReminder_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_questionnaire_notifications_module_sms_reminder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_notificationsModuleTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_questionnaire_notifications_module_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_otherLocationsSectionHeader_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_list_other_locations);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_preCheckInLoadingMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_loading_description);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_preciseLocationRequiredCta_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_location_services_enable_precise_location_services);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_preciseLocationRequiredHeader_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_precise_location_services_required);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_preciseLocationRequiredSubTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_precise_location_services_required_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_preciseLocationRequiredTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_precise_location_services_screen_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_removeFromListButtonText_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_confirmation_remove_from_list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_restaurantNotOperatingText_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_restaurant_no_longer_offering);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_resultTitleWalkUpList_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_search_result_title_walk_up_list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_skip_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_skip);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_startCheckInCTA_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_start_button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_submitButtonText_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_submit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_submitHalfStackCancelCTA_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_questionnaire_submit_half_stack_cancel_cta);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_submitHalfStackConfirmCTA_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_questionnaire_submit_half_stack_confirm_cta);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_submitHalfStackMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_questionnaire_submit_half_stack_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_textAndNotificationWarning_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_summary_text_and_notification_warning);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_textMessageWarning_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_summary_text_message_warning);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_tooFarAwaySectionHeader_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_list_too_far_away);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_unavailableSectionHeader_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_list_unavailable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_viewMenuCta_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_confirmation_view_menu);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_viewMoreRestaurants_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_error_view_more_restaurants);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_view_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_viewedStatus_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_questionnaire_standalone_message_viewed_status);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_waitTimeContinueCTA_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_cta);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_waitTimeErrorCloseCTA_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_close_cta);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_waitTimeErrorViewMoreRestaurantsCTA_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_error_view_more_restaurants);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_waitTimeEstimatedText_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_wait_time_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_waitTimeEstimatedUnit_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_wait_time_minutes_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_waitTimeJoinTheWalkUpListSubTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_wait_subtitle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_waitTimeJoinTheWalkUpListTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_wait_time_heading);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_waitTimeNoteLabel_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_wait_time_note_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_waitTimeNoteText_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_wait_time_note);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_waitTimeStepperPartySizeMaxWarning_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_party_size_stepper_max_warning);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_waitTimeStepperSubTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_wait_time_party_size_stepper_subtitle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_waitTimeStepperTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_wait_time_party_size_stepper_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_waitTimesIconClock_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_confirmation_wait_times_clock_icon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_waitTimesIconDining_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_confirmation_wait_times_dining_icon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpCancelAlertMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_cancel_alert_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpCancelAlertNegativeOption_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_cancel_alert_negative_option);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpCancelAlertPositiveOption_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_cancel_alert_positive_option);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpCancelAlertTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_cancel_alert_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpCancelErrorBannerMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_cancel_error_banner_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpCancelErrorBannerTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_cancel_error_banner_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpConfirmationMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_confirmation_header);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpConfirmationScreenHeader_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_confirmation_screen_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpErrorCapacityErrorMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_error_capacity_error_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpErrorCapacityErrorTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_error_capacity_error_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpErrorDisabledMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_error_walk_up_disabled_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpErrorDisabledTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_error_walk_up_disabled_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpErrorGenericMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_error_generic_error_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpErrorGenericTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_error_generic_error_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpErrorJoinCapacityErrorMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_error_join_capacity_error_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpErrorJoinCapacityErrorTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_error_join_capacity_error_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpErrorLocationClosedMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_error_location_closed_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpErrorLocationClosedTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_error_location_closed_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpErrorMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_error_banner_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpErrorTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_error_screen_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpListFooterDisclaimer_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_list_disclaimer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpListLoadingMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_list_loading);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpListScreenHeader_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_list_screen_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpListScreenTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_walk_up_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpListUnavailableMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_list_unavailable_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpListUnavailableTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_list_unavailable_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpMealPeriodWarning_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_walk_up_meal_period_warning);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpReservationRequiredAffiliationButton_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_required_affiliation_button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpReservationTooFarAlertButton_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_too_far_alert_button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpReservationTooFarAlertMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_too_far_alert_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpReservationTooFarAlertTitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_too_far_alert_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpReservationTooFarMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_too_far_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpReservationUnavailableMessage_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_unavailable_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_walkUpTimeSubtitle_$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_questionnaire_walk_up_time_subtitle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cardReservationCreatedDateTime$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_reservation_format_creation_date_time);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cardReservationWaitTime$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_reservation_format_wait_time);
    }

    private final int getInteger(int resId) {
        return this.context.getResources().getInteger(resId);
    }

    private final DineCheckInCopy.Screens getScreens() {
        return (DineCheckInCopy.Screens) this.screens.getValue();
    }

    private final String getString(int id) {
        String string = this.context.getString(id);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getWaitTimeDecrease$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_wait_time_decrease_format);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getWaitTimeIncrease$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_wait_time_increase_format);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String increasePartySizeDefaultDisclaimerText$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_increase_party_size_plural_guest_plural_additional_guests_disclaimer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String increasePartySizeDisclaimerText$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_increase_party_size_singular_guest_plural_additional_guests_disclaimer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String increasePartySizeOneGuestDisclaimerText$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_increase_party_size_plural_guest_singular_additional_guests_disclaimer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DineCheckInCopy.Screens screens_delegate$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        DineCheckInCopy remoteCopy = dineCheckInCopyProviderImpl.repository.getRemoteCopy();
        if (remoteCopy != null) {
            return remoteCopy.getScreens();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String walkUpReservationRequiredAffiliationMessage$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_required_affiliation_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String walkUpReservationRequiredAffiliationTitle$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_walk_up_required_affiliation_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String walkupPartyMixAddGuestsDisclaimer$lambda$0(DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return dineCheckInCopyProviderImpl.getString(R.string.dine_check_in_party_limit_text);
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String cardReservationCreatedDateTime(@NotNull String dateTime) {
        DineCheckInCopy.DashBoardCard dashboardCard;
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        Date date = TimeFormatUtility.parse(this.time.m(), dateTime);
        SimpleDateFormat shortTimeFormatterBasedOnSystemSettings = TimeFormatUtility.getShortTimeFormatterBasedOnSystemSettings(this.context, this.time);
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (dashboardCard = screens.getDashboardCard()) == null) ? null : dashboardCard.getJoinedTime(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.d0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl.cardReservationCreatedDateTime$lambda$0(this.a);
            }
        }) + " " + shortTimeFormatterBasedOnSystemSettings.format(date);
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String cardReservationWaitTime(int waitTime) {
        DineCheckInCopy.DashBoardCard dashboardCard;
        DineCheckInCopy.Screens screens = getScreens();
        return waitTime + " " + com.disney.wdpro.fnb.commons.util.y.f((screens == null || (dashboardCard = screens.getDashboardCard()) == null) ? null : dashboardCard.getWaitTime(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.e3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl.cardReservationWaitTime$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String confirmationWaitTimeString(int waitTime) {
        DineCheckInCopy.ConfirmationCopy confirmation;
        DineCheckInCopy.Screens screens = getScreens();
        String waitTimeFormat = (screens == null || (confirmation = screens.getConfirmation()) == null) ? null : confirmation.getWaitTimeFormat();
        if (waitTimeFormat == null || StringsKt.isBlank(waitTimeFormat)) {
            String string = this.context.getResources().getString(R.string.dine_check_in_wait_time_format, Integer.valueOf(waitTime));
            Intrinsics.checkNotNull(string);
            return string;
        }
        return waitTime + " " + waitTimeFormat;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String formatBasedOnPartySize(int partySize) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(getString(R.string.dine_check_in_based_on_a_party_format), Arrays.copyOf(new Object[]{Integer.valueOf(partySize)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String formatMin(@NotNull String time) {
        Intrinsics.checkNotNullParameter(time, "time");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(getFormatMin(), Arrays.copyOf(new Object[]{time}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getAccessibilityDollarSignPlural() {
        return getString(R.string.dine_walk_up_dollar_sign_plural);
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getAccessibilityDollarSignSingular() {
        return getString(R.string.dine_walk_up_dollar_sign_singular);
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getAccessibilityFormatAlert() {
        return getString(R.string.dine_accessibility_format_alert);
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getAccessibilityFormatHeading() {
        return getString(R.string.dine_accessibility_format_heading);
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getAlreadyOnTheListMessage() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getQrCodeGuestAlreadyOnListMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.h2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_alreadyOnTheListMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getAlreadyOnTheListTitle() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getQrCodeGuestAlreadyOnListTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.b0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_alreadyOnTheListTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getAvailableToJoinSectionHeader() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (walkUpList = screens.getWalkUpList()) == null) ? null : walkUpList.getAvailableToJoinSectionHeader(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.d2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_availableToJoinSectionHeader_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getCardCancelWalUpCta() {
        DineCheckInCopy.DashBoardCard dashboardCard;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (dashboardCard = screens.getDashboardCard()) == null) ? null : dashboardCard.getCancelCta(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.c2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_cardCancelWalUpCta_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getCheckInConfirmationMessage() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getConfirmationTitleText(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.b2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_checkInConfirmationMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getCheckInConfirmationScreenHeader() {
        DineCheckInCopy.ConfirmationCopy confirmation;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (confirmation = screens.getConfirmation()) == null) ? null : confirmation.getCheckInConfirmationHeader(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.c3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_checkInConfirmationScreenHeader_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getCheckInErrorMessage() {
        DineCheckInCopy.Commons commons;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (commons = screens.getCommons()) == null) ? null : commons.getCheckInErrorMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.m2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_checkInErrorMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getCheckInErrorTitle() {
        DineCheckInCopy.Commons commons;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (commons = screens.getCommons()) == null) ? null : commons.getCheckInErrorTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.n
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_checkInErrorTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getCheckInLoadingText() {
        DineCheckInCopy.ConfirmationCopy confirmation;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (confirmation = screens.getConfirmation()) == null) ? null : confirmation.getCheckInLoadingText(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.l
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_checkInLoadingText_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getCheckInLocationPermissionDisabledMessage() {
        DineCheckInCopy.Geolocation geolocation;
        DineCheckInCopy.PermissionDisabled permissionDisabled;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (geolocation = screens.getGeolocation()) == null || (permissionDisabled = geolocation.getPermissionDisabled()) == null) ? null : permissionDisabled.getMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.o0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_checkInLocationPermissionDisabledMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getCheckInNotAllowedAlertMessage() {
        return getString(R.string.dine_check_in_too_far_dialog_message);
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getCheckInNotAllowedAlertTitle() {
        return getString(R.string.dine_check_in_too_far_dialog_title);
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getCheckInReservationTimeSubtitle() {
        DineCheckInCopy.ConfirmationCopy confirmation;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (confirmation = screens.getConfirmation()) == null) ? null : confirmation.getCheckInReservationTimeSubtitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.r2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_checkInReservationTimeSubtitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getCheckInScreenTitle() {
        DineCheckInCopy.QuestionnaireCopy questionnaire;
        DineCheckInCopy.QuestionnaireHeaderCopy header;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (questionnaire = screens.getQuestionnaire()) == null || (header = questionnaire.getHeader()) == null) ? null : header.getCheckInScreenTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.g0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_checkInScreenTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getCheckInTimeSubtitle() {
        DineCheckInCopy.QuestionnaireCopy questionnaire;
        DineCheckInCopy.QuestionnaireHeaderCopy header;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (questionnaire = screens.getQuestionnaire()) == null || (header = questionnaire.getHeader()) == null) ? null : header.getCheckInTimeSubtitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.u2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_checkInTimeSubtitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getCheckInUnavailable() {
        DineCheckInCopy.Commons commons;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (commons = screens.getCommons()) == null) ? null : commons.getCheckInUnavailable(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.f2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_checkInUnavailable_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getClose() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (walkUpList = screens.getWalkUpList()) == null) ? null : walkUpList.getCloseCta(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.n2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_close_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getConfirmationSubHeader() {
        DineCheckInCopy.ConfirmationCopy confirmation;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (confirmation = screens.getConfirmation()) == null) ? null : confirmation.getConfirmationSubHeader(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.z2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_confirmationSubHeader_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getConflictScreenSeparator() {
        DineCheckInCopy.WaitTime waitTime;
        DineCheckInCopy.WaitTime.WaitTimeError waitTimesError;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (waitTime = screens.getWaitTime()) == null || (waitTimesError = waitTime.getWaitTimesError()) == null) ? null : waitTimesError.getConflictWalkUpSeparator(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.n1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_conflictScreenSeparator_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getConflictScreenSubtitle() {
        DineCheckInCopy.WaitTime waitTime;
        DineCheckInCopy.WaitTime.WaitTimeError waitTimesError;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (waitTime = screens.getWaitTime()) == null || (waitTimesError = waitTime.getWaitTimesError()) == null) ? null : waitTimesError.getConflictWalkUpSubtitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.k
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_conflictScreenSubtitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getConflictScreenTitle() {
        DineCheckInCopy.WaitTime waitTime;
        DineCheckInCopy.WaitTime.WaitTimeError waitTimesError;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (waitTime = screens.getWaitTime()) == null || (waitTimesError = waitTime.getWaitTimesError()) == null) ? null : waitTimesError.getConflictWalkUpTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.k3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_conflictScreenTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getContactSectionFirstName() {
        DineCheckInCopy.QuestionnaireCopy questionnaire;
        DineCheckInCopy.ContactSectionCopy contactSection;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (questionnaire = screens.getQuestionnaire()) == null || (contactSection = questionnaire.getContactSection()) == null) ? null : contactSection.getFirstNameHint(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.e2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_contactSectionFirstName_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getContactSectionHeader() {
        DineCheckInCopy.QuestionnaireCopy questionnaire;
        DineCheckInCopy.ContactSectionCopy contactSection;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (questionnaire = screens.getQuestionnaire()) == null || (contactSection = questionnaire.getContactSection()) == null) ? null : contactSection.getTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.a3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_contactSectionHeader_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getContactSectionLastName() {
        DineCheckInCopy.QuestionnaireCopy questionnaire;
        DineCheckInCopy.ContactSectionCopy contactSection;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (questionnaire = screens.getQuestionnaire()) == null || (contactSection = questionnaire.getContactSection()) == null) ? null : contactSection.getLastNameHint(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.y3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_contactSectionLastName_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getContactTitle() {
        DineCheckInCopy.QuestionnaireCopy questionnaire;
        DineCheckInCopy.ContactSectionCopy contactSection;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (questionnaire = screens.getQuestionnaire()) == null || (contactSection = questionnaire.getContactSection()) == null) ? null : contactSection.getHeader(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.i
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_contactTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getContinueCta() {
        DineCheckInCopy.QuestionnaireCopy questionnaire;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (questionnaire = screens.getQuestionnaire()) == null) ? null : questionnaire.getContinueCta(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.j0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_continueCta_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getDefaultGratuityWarning() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getDefaultGratuityIncludedDisclaimerText(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.z1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_defaultGratuityWarning_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    public int getDefaultPartySize() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        Integer defaultPartySize;
        DineCheckInCopy.Screens screens = getScreens();
        return (screens == null || (walkUpList = screens.getWalkUpList()) == null || (defaultPartySize = walkUpList.getDefaultPartySize()) == null) ? getInteger(R.integer.walk_up_default_party_size) : defaultPartySize.intValue();
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getDetailBaseParty() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (walkUpList = screens.getWalkUpList()) == null) ? null : walkUpList.getDetailBaseParty(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.k1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_detailBaseParty_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getDoneButtonText() {
        DineCheckInCopy.ConfirmationCopy confirmation;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (confirmation = screens.getConfirmation()) == null) ? null : confirmation.getDoneCta(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.u0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_doneButtonText_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getEdit() {
        DineCheckInCopy.QuestionnaireCopy questionnaire;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (questionnaire = screens.getQuestionnaire()) == null) ? null : questionnaire.getEditCta(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.l0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_edit_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getEditCtaAccessibility() {
        String string = this.context.getResources().getString(R.string.dine_check_in_questionnaire_edit_button_content_description, getEdit());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getErrorTitle() {
        DineCheckInCopy.Commons commons;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (commons = screens.getCommons()) == null) ? null : commons.getSomethingWentWrong(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.a1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_errorTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getEstimatedWaitTimeNow() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (walkUpList = screens.getWalkUpList()) == null) ? null : walkUpList.getEstimatedWaitTimeNow(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.r
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_estimatedWaitTimeNow_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getFormatMin() {
        return getString(R.string.dine_format_min);
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getGetCheckInSubmitErrorMessage() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getCheckinDisabledText(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.s0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_getCheckInSubmitErrorMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getGetCheckInSubmitErrorTitle() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getCheckinDisabledTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.c4
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_getCheckInSubmitErrorTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getGetGenericSubmitErrorMessage() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWalkupListGenericErrorMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.t1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_getGenericSubmitErrorMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getGetGenericSubmitErrorTitle() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWalkupListGenericErrorTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.m4
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_getGenericSubmitErrorTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getGetLocationClosedSubmitErrorMessage() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWaitTimesErrorMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.u3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_getLocationClosedSubmitErrorMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getGetLocationClosedSubmitErrorTitle() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWaitTimesErrorTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.f0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_getLocationClosedSubmitErrorTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getGratuityWarning(int gratuityLimit) {
        DynamicContent dynamicContent;
        String gratuityIncludedDisclaimerText;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return (locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null || (gratuityIncludedDisclaimerText = dynamicContent.getGratuityIncludedDisclaimerText()) == null) ? getString(R.string.dine_check_in_gratuity_warning_text) : StringsKt.replace$default(gratuityIncludedDisclaimerText, "%d", String.valueOf(gratuityLimit), false, 4, (Object) null);
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getIncreasePartySizeSingularDisclaimerText() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getIncreasePartySizeSingularDisclaimerText(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.o
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_increasePartySizeSingularDisclaimerText_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getInvalidPhoneNumberErrorMessage() {
        return getString(R.string.dine_check_in_summary_phone_number_error);
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getLocationPermissionDeniedMessage() {
        DineCheckInCopy.Geolocation geolocation;
        DineCheckInCopy.PermissionDenied permissionDenied;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (geolocation = screens.getGeolocation()) == null || (permissionDenied = geolocation.getPermissionDenied()) == null) ? null : permissionDenied.getMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.m1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_locationPermissionDeniedMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getLocationPermissionDeniedSettingsDialogMessage() {
        DineCheckInCopy.Geolocation geolocation;
        DineCheckInCopy.PermissionDenied permissionDenied;
        DineCheckInCopy.PermissionDeniedSettingsDialog settingsDialog;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (geolocation = screens.getGeolocation()) == null || (permissionDenied = geolocation.getPermissionDenied()) == null || (settingsDialog = permissionDenied.getSettingsDialog()) == null) ? null : settingsDialog.getMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.q0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_locationPermissionDeniedSettingsDialogMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getLocationPermissionDeniedSettingsDialogTitle() {
        DineCheckInCopy.Geolocation geolocation;
        DineCheckInCopy.PermissionDenied permissionDenied;
        DineCheckInCopy.PermissionDeniedSettingsDialog settingsDialog;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (geolocation = screens.getGeolocation()) == null || (permissionDenied = geolocation.getPermissionDenied()) == null || (settingsDialog = permissionDenied.getSettingsDialog()) == null) ? null : settingsDialog.getTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.m3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_locationPermissionDeniedSettingsDialogTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getLocationPermissionDeniedSettingsNegativeButton() {
        DineCheckInCopy.Geolocation geolocation;
        DineCheckInCopy.PermissionDenied permissionDenied;
        DineCheckInCopy.PermissionDeniedSettingsDialog settingsDialog;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (geolocation = screens.getGeolocation()) == null || (permissionDenied = geolocation.getPermissionDenied()) == null || (settingsDialog = permissionDenied.getSettingsDialog()) == null) ? null : settingsDialog.getNegativeButton(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.m0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_locationPermissionDeniedSettingsNegativeButton_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getLocationPermissionDeniedSettingsPositiveButton() {
        DineCheckInCopy.Geolocation geolocation;
        DineCheckInCopy.PermissionDenied permissionDenied;
        DineCheckInCopy.PermissionDeniedSettingsDialog settingsDialog;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (geolocation = screens.getGeolocation()) == null || (permissionDenied = geolocation.getPermissionDenied()) == null || (settingsDialog = permissionDenied.getSettingsDialog()) == null) ? null : settingsDialog.getPositiveButton(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.e
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_locationPermissionDeniedSettingsPositiveButton_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getLocationPermissionDeniedTitle() {
        DineCheckInCopy.Geolocation geolocation;
        DineCheckInCopy.PermissionDenied permissionDenied;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (geolocation = screens.getGeolocation()) == null || (permissionDenied = geolocation.getPermissionDenied()) == null) ? null : permissionDenied.getTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.q1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_locationPermissionDeniedTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getLocationPermissionDisabledHeader() {
        DineCheckInCopy.Geolocation geolocation;
        DineCheckInCopy.PermissionDisabled permissionDisabled;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (geolocation = screens.getGeolocation()) == null || (permissionDisabled = geolocation.getPermissionDisabled()) == null) ? null : permissionDisabled.getHeader(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.q3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_locationPermissionDisabledHeader_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getLocationServicesDisabledScreenTitle() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getLocationServicesTurnedOffSectionTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.x3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_locationServicesDisabledScreenTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getLocationServicesDisabledSubtitle() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getLocationServicesTurnedOffText(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.l2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_locationServicesDisabledSubtitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getLocationServicesDisabledTitle() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getLocationServicesTurnedOffTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.d
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_locationServicesDisabledTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @Nullable
    public LocationSettingsResponse getLocationSettings() {
        return this.locationSettings;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    public int getMaxDistanceInMeters() {
        WalkUpSettings walkupSettings;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return (locationSettings == null || (walkupSettings = locationSettings.getWalkupSettings()) == null) ? CheckInConstantsKt.MAX_DISTANCE_METERS : walkupSettings.getDistanceInMeters();
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    public int getMaxPartySize(@Nullable WaitTimesResponse waitTimesResponse) {
        WaitTimesSettings settings;
        return (waitTimesResponse == null || (settings = waitTimesResponse.getSettings()) == null) ? getInteger(R.integer.walk_up_max_party_size) : settings.getMaxPartySizeLimit();
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getMaxWaitTimeErrorText() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWaitTimesErrorDueToPartySizeAndCapacityMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.i1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_maxWaitTimeErrorText_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    public int getMaxWaitTimeInMinutes() {
        WalkUpSettings walkupSettings;
        LocationSettingsResponse locationSettings = getLocationSettings();
        if (locationSettings == null || (walkupSettings = locationSettings.getWalkupSettings()) == null) {
            return 60;
        }
        return walkupSettings.getWaitTimeMaxPeriodInMinutes();
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getNearMeLocationsSectionHeader() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (walkUpList = screens.getWalkUpList()) == null) ? null : walkUpList.getNearMeSectionHeader(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.r3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_nearMeLocationsSectionHeader_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getNext() {
        DineCheckInCopy.QuestionnaireCopy questionnaire;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (questionnaire = screens.getQuestionnaire()) == null) ? null : questionnaire.getNextCta(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.n4
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_next_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getNoNearRestaurants() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (walkUpList = screens.getWalkUpList()) == null) ? null : walkUpList.getNoNearRestaurants(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.i4
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_noNearRestaurants_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getNoOtherRestaurants() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (walkUpList = screens.getWalkUpList()) == null) ? null : walkUpList.getNoOtherRestaurants(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.g4
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_noOtherRestaurants_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getNoPrefix() {
        DineCheckInCopy.QuestionnaireCopy questionnaire;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (questionnaire = screens.getQuestionnaire()) == null) ? null : questionnaire.getNoPrefix(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.e0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_noPrefix_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getNoTextOrNotificationWarning() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getConfirmationNoSMSNoPushNotificationEnabledText(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.r0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_noTextOrNotificationWarning_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getNotificationWarning() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getConfirmationPushNotificationOnlyEnabledText(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.p
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_notificationWarning_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getNotificationsModuleNotificationsEnabledIcon() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getNotificationsModuleNotificationsEnabledIcon(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.l4
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_notificationsModuleNotificationsEnabledIcon_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getNotificationsModuleNotificationsEnabledReminder() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getNotificationsModuleNotificationsEnabledReminder(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.w3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_notificationsModuleNotificationsEnabledReminder_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getNotificationsModulePrivacyRights() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getNotificationsModulePrivacyRights(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.a4
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_notificationsModulePrivacyRights_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getNotificationsModuleSmsDisclaimer() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getNotificationsModuleSmsDisclaimer(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.p3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_notificationsModuleSmsDisclaimer_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getNotificationsModuleSmsIcon() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getNotificationsModuleSmsIcon(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.g
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_notificationsModuleSmsIcon_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getNotificationsModuleSmsReminder() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getNotificationsModuleSmsReminder(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.b
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_notificationsModuleSmsReminder_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getNotificationsModuleTitle() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getNotificationsModuleTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.h4
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_notificationsModuleTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getOtherLocationsSectionHeader() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (walkUpList = screens.getWalkUpList()) == null) ? null : walkUpList.getOtherSectionHeader(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.y
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_otherLocationsSectionHeader_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getPartyMaxErrorTextAccessibility(@NotNull String partyMaxErrorText) {
        Intrinsics.checkNotNullParameter(partyMaxErrorText, "partyMaxErrorText");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(getString(R.string.dine_accessibility_format_alert), Arrays.copyOf(new Object[]{partyMaxErrorText}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getPreCheckInLoadingMessage() {
        DineCheckInCopy.PreCheckInCopy preCheckIn;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (preCheckIn = screens.getPreCheckIn()) == null) ? null : preCheckIn.getLoadingMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.r1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_preCheckInLoadingMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getPreciseLocationRequiredCta() {
        DineCheckInCopy.Geolocation geolocation;
        DineCheckInCopy.PreciseLocation preciseLocation;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (geolocation = screens.getGeolocation()) == null || (preciseLocation = geolocation.getPreciseLocation()) == null) ? null : preciseLocation.getCta(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.w
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_preciseLocationRequiredCta_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getPreciseLocationRequiredHeader() {
        DineCheckInCopy.Geolocation geolocation;
        DineCheckInCopy.PreciseLocation preciseLocation;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (geolocation = screens.getGeolocation()) == null || (preciseLocation = geolocation.getPreciseLocation()) == null) ? null : preciseLocation.getHeader(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.c
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_preciseLocationRequiredHeader_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getPreciseLocationRequiredSubTitle() {
        DineCheckInCopy.Geolocation geolocation;
        DineCheckInCopy.PreciseLocation preciseLocation;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (geolocation = screens.getGeolocation()) == null || (preciseLocation = geolocation.getPreciseLocation()) == null) ? null : preciseLocation.getSubTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.w1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_preciseLocationRequiredSubTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getPreciseLocationRequiredTitle() {
        DineCheckInCopy.Geolocation geolocation;
        DineCheckInCopy.PreciseLocation preciseLocation;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (geolocation = screens.getGeolocation()) == null || (preciseLocation = geolocation.getPreciseLocation()) == null) ? null : preciseLocation.getTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.j2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_preciseLocationRequiredTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getRegexUSPhone() {
        return getString(R.string.regex_us_ca_phone);
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getRemoveFromListButtonText() {
        DineCheckInCopy.ConfirmationCopy confirmation;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (confirmation = screens.getConfirmation()) == null) ? null : confirmation.getRemoveFromListCta(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.x0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_removeFromListButtonText_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getRestaurantNotOperatingText() {
        DineCheckInCopy.WaitTime waitTime;
        DineCheckInCopy.WaitTime.WaitTimeError waitTimesError;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (waitTime = screens.getWaitTime()) == null || (waitTimesError = waitTime.getWaitTimesError()) == null) ? null : waitTimesError.getRestaurantNoLongerOffering(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.g2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_restaurantNotOperatingText_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getResultTitleWalkUpList() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (walkUpList = screens.getWalkUpList()) == null) ? null : walkUpList.getResultTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.o2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_resultTitleWalkUpList_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getSkip() {
        DineCheckInCopy.QuestionnaireCopy questionnaire;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (questionnaire = screens.getQuestionnaire()) == null) ? null : questionnaire.getSkipCta(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.x1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_skip_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getStartCheckInCTA() {
        DineCheckInCopy.ReservationDetails reservationDetails;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (reservationDetails = screens.getReservationDetails()) == null) ? null : reservationDetails.getStartCheckInCTA(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.f4
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_startCheckInCTA_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getSubmitButtonText() {
        DineCheckInCopy.QuestionnaireCopy questionnaire;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (questionnaire = screens.getQuestionnaire()) == null) ? null : questionnaire.getSubmitCta(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.w2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_submitButtonText_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getSubmitHalfStackCancelCTA() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getSubmitHalfStackCancelCTA(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.p0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_submitHalfStackCancelCTA_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getSubmitHalfStackConfirmCTA() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getSubmitHalfStackConfirmCTA(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.j4
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_submitHalfStackConfirmCTA_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getSubmitHalfStackMessage() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getSubmitHalfStackMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.k2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_submitHalfStackMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getTextAndNotificationWarning() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getConfirmationSMSAndPushNotificationEnabledText(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.j
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_textAndNotificationWarning_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getTextMessageWarning() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getConfirmationWithPhoneNumberFullText(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.f1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_textMessageWarning_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getTooFarAwaySectionHeader() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (walkUpList = screens.getWalkUpList()) == null) ? null : walkUpList.getTooFarAwaySectionHeader(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.u
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_tooFarAwaySectionHeader_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getUnavailableSectionHeader() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (walkUpList = screens.getWalkUpList()) == null) ? null : walkUpList.getUnavailableSectionHeader(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.h0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_unavailableSectionHeader_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getView() {
        DineCheckInCopy.QuestionnaireCopy questionnaire;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (questionnaire = screens.getQuestionnaire()) == null) ? null : questionnaire.getViewCta(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.y1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_view_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getViewMenuCta() {
        DineCheckInCopy.ConfirmationCopy confirmation;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (confirmation = screens.getConfirmation()) == null) ? null : confirmation.getViewMenuCta(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.n0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_viewMenuCta_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getViewMenuCtaAccessibility() {
        return getString(R.string.dine_check_in_confirmation_view_menu_accessibility);
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getViewMoreRestaurants() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (walkUpList = screens.getWalkUpList()) == null) ? null : walkUpList.getViewMore(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.f
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_viewMoreRestaurants_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getViewedStatus() {
        DineCheckInCopy.QuestionnaireCopy questionnaire;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (questionnaire = screens.getQuestionnaire()) == null) ? null : questionnaire.getViewedStatus(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.t3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_viewedStatus_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWaitTimeContinueCTA() {
        DineCheckInCopy.WaitTime waitTime;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (waitTime = screens.getWaitTime()) == null) ? null : waitTime.getContinueCTA(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.b4
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_waitTimeContinueCTA_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWaitTimeDecrease(int waitTimeDecrease) {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        String strF = com.disney.wdpro.fnb.commons.util.y.f(StringExtKt.replaceDynamicArgument((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWalkupConfirmationWaitTimeDecreasedDisclaimer(), NUM_TARGET, ArgumentFormat.INTEGER), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.v3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl.getWaitTimeDecrease$lambda$0(this.a);
            }
        });
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(strF, Arrays.copyOf(new Object[]{Integer.valueOf(waitTimeDecrease)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    public int getWaitTimeDefaultPartySize() {
        DineCheckInCopy.WaitTime waitTime;
        Integer defaultPartySize;
        DineCheckInCopy.Screens screens = getScreens();
        return (screens == null || (waitTime = screens.getWaitTime()) == null || (defaultPartySize = waitTime.getDefaultPartySize()) == null) ? getInteger(R.integer.walk_up_default_party_size) : defaultPartySize.intValue();
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWaitTimeErrorCloseCTA() {
        DineCheckInCopy.WaitTime waitTime;
        DineCheckInCopy.WaitTime.WaitTimeError waitTimesError;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (waitTime = screens.getWaitTime()) == null || (waitTimesError = waitTime.getWaitTimesError()) == null) ? null : waitTimesError.getCloseCTA(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.b3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_waitTimeErrorCloseCTA_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWaitTimeErrorViewMoreRestaurantsCTA() {
        DineCheckInCopy.WaitTime waitTime;
        DineCheckInCopy.WaitTime.WaitTimeError waitTimesError;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (waitTime = screens.getWaitTime()) == null || (waitTimesError = waitTime.getWaitTimesError()) == null) ? null : waitTimesError.getViewMoreRestaurantsCTA(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.w0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_waitTimeErrorViewMoreRestaurantsCTA_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWaitTimeEstimatedText() {
        DineCheckInCopy.WaitTime waitTime;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (waitTime = screens.getWaitTime()) == null) ? null : waitTime.getEstimatedWaitTimeText(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.a2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_waitTimeEstimatedText_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWaitTimeEstimatedUnit() {
        DineCheckInCopy.WaitTime waitTime;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (waitTime = screens.getWaitTime()) == null) ? null : waitTime.getEstimatedWaitTimeUnit(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.d1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_waitTimeEstimatedUnit_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    public int getWaitTimeIdleTimeInMinutes() {
        LocationSettingsResponse locationSettings = getLocationSettings();
        if (locationSettings != null) {
            return locationSettings.getWaitTimesIdleTimeInMinutes();
        }
        return 15;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWaitTimeIncrease(int waitTimeIncrease) {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        String strF = com.disney.wdpro.fnb.commons.util.y.f(StringExtKt.replaceDynamicArgument((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWalkupConfirmationWaitTimeIncreasedDisclaimer(), NUM_TARGET, ArgumentFormat.INTEGER), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.a0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl.getWaitTimeIncrease$lambda$0(this.a);
            }
        });
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(strF, Arrays.copyOf(new Object[]{Integer.valueOf(waitTimeIncrease)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWaitTimeJoinTheWalkUpListSubTitle() {
        DineCheckInCopy.WaitTime waitTime;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (waitTime = screens.getWaitTime()) == null) ? null : waitTime.getJoinTheWalkUpListSubTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.v1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_waitTimeJoinTheWalkUpListSubTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWaitTimeJoinTheWalkUpListTitle() {
        DineCheckInCopy.WaitTime waitTime;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (waitTime = screens.getWaitTime()) == null) ? null : waitTime.getJoinTheWalkUpListTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.j1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_waitTimeJoinTheWalkUpListTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWaitTimeNoteLabel() {
        DineCheckInCopy.WaitTime waitTime;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (waitTime = screens.getWaitTime()) == null) ? null : waitTime.getNoteLabel(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.g1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_waitTimeNoteLabel_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWaitTimeNoteText() {
        DineCheckInCopy.WaitTime waitTime;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (waitTime = screens.getWaitTime()) == null) ? null : waitTime.getNoteText(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.x
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_waitTimeNoteText_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWaitTimeStepperPartySizeMaxWarning() {
        DineCheckInCopy.WaitTime waitTime;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (waitTime = screens.getWaitTime()) == null) ? null : waitTime.getStepperPartySizeMaxWarning(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.s3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_waitTimeStepperPartySizeMaxWarning_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWaitTimeStepperSubTitle() {
        DineCheckInCopy.WaitTime waitTime;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (waitTime = screens.getWaitTime()) == null) ? null : waitTime.getStepperSubTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.a
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_waitTimeStepperSubTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWaitTimeStepperTitle() {
        DineCheckInCopy.WaitTime waitTime;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (waitTime = screens.getWaitTime()) == null) ? null : waitTime.getStepperTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.p1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_waitTimeStepperTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWaitTimeString(int waitTime) {
        DineCheckInCopy.QuestionnaireCopy questionnaire;
        DineCheckInCopy.QuestionnaireHeaderCopy header;
        DineCheckInCopy.Screens screens = getScreens();
        String waitTimeFormat = (screens == null || (questionnaire = screens.getQuestionnaire()) == null || (header = questionnaire.getHeader()) == null) ? null : header.getWaitTimeFormat();
        if (waitTimeFormat == null || StringsKt.isBlank(waitTimeFormat)) {
            String string = this.context.getResources().getString(R.string.dine_check_in_wait_time_format, Integer.valueOf(waitTime));
            Intrinsics.checkNotNull(string);
            return string;
        }
        return waitTime + " " + waitTimeFormat;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWaitTimesIconClock() {
        DineCheckInCopy.ConfirmationCopy confirmation;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (confirmation = screens.getConfirmation()) == null) ? null : confirmation.getWaitTimesIconClock(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.o3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_waitTimesIconClock_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWaitTimesIconDining() {
        DineCheckInCopy.ConfirmationCopy confirmation;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (confirmation = screens.getConfirmation()) == null) ? null : confirmation.getWaitTimesIconDining(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.c0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_waitTimesIconDining_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @Nullable
    public WaitTimesResponse getWaitTimesResponse() {
        return this.waitTimesResponse;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpCancelAlertMessage() {
        DineCheckInCopy.CancelWalkUpDialog cancelWalkUpDialog;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (cancelWalkUpDialog = screens.getCancelWalkUpDialog()) == null) ? null : cancelWalkUpDialog.getAlertMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.v0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpCancelAlertMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpCancelAlertNegativeOption() {
        DineCheckInCopy.CancelWalkUpDialog cancelWalkUpDialog;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (cancelWalkUpDialog = screens.getCancelWalkUpDialog()) == null) ? null : cancelWalkUpDialog.getAlertNegativeOption(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.l1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpCancelAlertNegativeOption_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpCancelAlertNegativeOptionAccessibility() {
        String string = this.context.getResources().getString(R.string.dine_accessibility_format_1_of_2, getWalkUpCancelAlertNegativeOption());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpCancelAlertPositiveOption() {
        DineCheckInCopy.CancelWalkUpDialog cancelWalkUpDialog;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (cancelWalkUpDialog = screens.getCancelWalkUpDialog()) == null) ? null : cancelWalkUpDialog.getAlertPositiveOption(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.o1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpCancelAlertPositiveOption_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpCancelAlertPositiveOptionAccessibility() {
        String string = this.context.getResources().getString(R.string.dine_accessibility_format_2_of_2, getWalkUpCancelAlertPositiveOption());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpCancelAlertTitle() {
        DineCheckInCopy.CancelWalkUpDialog cancelWalkUpDialog;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (cancelWalkUpDialog = screens.getCancelWalkUpDialog()) == null) ? null : cancelWalkUpDialog.getAlertTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.h3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpCancelAlertTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpCancelErrorBannerMessage() {
        DineCheckInCopy.CancelWalkUpDialog cancelWalkUpDialog;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (cancelWalkUpDialog = screens.getCancelWalkUpDialog()) == null) ? null : cancelWalkUpDialog.getErrorBannerMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.h1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpCancelErrorBannerMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpCancelErrorBannerTitle() {
        DineCheckInCopy.CancelWalkUpDialog cancelWalkUpDialog;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (cancelWalkUpDialog = screens.getCancelWalkUpDialog()) == null) ? null : cancelWalkUpDialog.getErrorBannerTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.e4
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpCancelErrorBannerTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpConfirmationMessage() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWalkupConfirmationTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.s
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpConfirmationMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpConfirmationScreenHeader() {
        DineCheckInCopy.ConfirmationCopy confirmation;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (confirmation = screens.getConfirmation()) == null) ? null : confirmation.getWalkUpConfirmationHeader(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.j3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpConfirmationScreenHeader_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpErrorCapacityErrorMessage() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWaitTimesErrorDueToPartySizeAndCapacityMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.y0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpErrorCapacityErrorMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpErrorCapacityErrorTitle() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWaitTimesErrorDueToPartySizeAndCapacityTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.i3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpErrorCapacityErrorTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpErrorDisabledMessage() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWaitTimesErrorDueToWalkupDisabledMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.y2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpErrorDisabledMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpErrorDisabledTitle() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWaitTimesErrorDueToWalkupDisabledTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.x2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpErrorDisabledTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpErrorGenericMessage() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWalkupListGenericErrorMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.h
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpErrorGenericMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpErrorGenericTitle() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWalkupListGenericErrorTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.k4
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpErrorGenericTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpErrorJoinCapacityErrorMessage() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getJoinWalkupListAtCapacityMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.l3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpErrorJoinCapacityErrorMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpErrorJoinCapacityErrorTitle() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getJoinWalkupListAtCapacityTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.i0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpErrorJoinCapacityErrorTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpErrorLocationClosedMessage() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWaitTimesErrorDueToLocationClosedMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.s1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpErrorLocationClosedMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpErrorLocationClosedTitle() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWaitTimesErrorDueToLocationClosedTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.i2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpErrorLocationClosedTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpErrorMessage() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (walkUpList = screens.getWalkUpList()) == null) ? null : walkUpList.getErrorMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.z3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpErrorMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpErrorTitle() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (walkUpList = screens.getWalkUpList()) == null) ? null : walkUpList.getErrorTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.p2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpErrorTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpListFooterDisclaimer() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWalkupListLocationsNotAcceptingWalkupsDisclaimer(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.c1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpListFooterDisclaimer_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpListLoadingMessage() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (walkUpList = screens.getWalkUpList()) == null) ? null : walkUpList.getLoadingMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.b1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpListLoadingMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpListScreenHeader() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (walkUpList = screens.getWalkUpList()) == null) ? null : walkUpList.getScreenHeader(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.q
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpListScreenHeader_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpListScreenTitle() {
        DineCheckInCopy.QuestionnaireCopy questionnaire;
        DineCheckInCopy.QuestionnaireHeaderCopy header;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (questionnaire = screens.getQuestionnaire()) == null || (header = questionnaire.getHeader()) == null) ? null : header.getWalkUpListScreenTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.u1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpListScreenTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpListUnavailableMessage() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (walkUpList = screens.getWalkUpList()) == null) ? null : walkUpList.getUnavailableMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.t2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpListUnavailableMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpListUnavailableTitle() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (walkUpList = screens.getWalkUpList()) == null) ? null : walkUpList.getUnavailableTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.t
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpListUnavailableTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpMealPeriodWarning() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWalkupConfirmationWaitTimesChangedMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.d4
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpMealPeriodWarning_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpReservationRequiredAffiliationButton() {
        DineCheckInCopy.GatedByAffiliation gatedByAffiliation;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (gatedByAffiliation = screens.getGatedByAffiliation()) == null) ? null : gatedByAffiliation.getCta(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.v
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpReservationRequiredAffiliationButton_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpReservationRequiredAffiliationMessage() {
        return getString(R.string.dine_walk_up_required_affiliation_message);
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpReservationRequiredAffiliationTitle() {
        return getString(R.string.dine_walk_up_required_affiliation_title);
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpReservationTooFarAlertButton() {
        DineCheckInCopy.WalkUpListCopy walkUpList;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (walkUpList = screens.getWalkUpList()) == null) ? null : walkUpList.getCloseCta(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.z
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpReservationTooFarAlertButton_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpReservationTooFarAlertMessage() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWalkupReservationTooFarAlertMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.k0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpReservationTooFarAlertMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpReservationTooFarAlertTitle() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWalkupReservationTooFarAlertTitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.g3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpReservationTooFarAlertTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpReservationTooFarMessage() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWalkupListMoveCloserMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.v2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpReservationTooFarMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpReservationTooFarMessageAccessibility() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(getString(R.string.dine_accessibility_format_alert), Arrays.copyOf(new Object[]{getWalkUpReservationTooFarMessage()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpReservationUnavailableMessage() {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWalkupListCapacityMessage(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.f3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpReservationUnavailableMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpReservationUnavailableMessageAccessibility() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(getString(R.string.dine_accessibility_format_alert), Arrays.copyOf(new Object[]{getWalkUpReservationUnavailableMessage()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String getWalkUpTimeSubtitle() {
        DineCheckInCopy.QuestionnaireCopy questionnaire;
        DineCheckInCopy.QuestionnaireHeaderCopy header;
        DineCheckInCopy.Screens screens = getScreens();
        return com.disney.wdpro.fnb.commons.util.y.f((screens == null || (questionnaire = screens.getQuestionnaire()) == null || (header = questionnaire.getHeader()) == null) ? null : header.getWalkUpListSubtitle(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.s2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl._get_walkUpTimeSubtitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String increasePartySizeDefaultDisclaimerText(int originalPartySize, int additionalGuest) {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return StringsKt.replace$default(StringsKt.replace$default(com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getIncreasePartySizeMultipleGuestsDisclaimerText(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.q2
            public final Object invoke() {
                return DineCheckInCopyProviderImpl.increasePartySizeDefaultDisclaimerText$lambda$0(this.a);
            }
        }), CURRENT_PARTY_SIZE_TARGET, String.valueOf(originalPartySize), false, 4, (Object) null), INCREASE_PARTY_SIZE_TARGET, String.valueOf(additionalGuest), false, 4, (Object) null);
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String increasePartySizeDisclaimerText(int additionalGuest) {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return StringsKt.replace$default(com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getIncreasePartySizeDisclaimerText(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.t0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl.increasePartySizeDisclaimerText$lambda$0(this.a);
            }
        }), INCREASE_PARTY_SIZE_TARGET, String.valueOf(additionalGuest), false, 4, (Object) null);
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String increasePartySizeOneGuestDisclaimerText(int originalPartySize) {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        return StringsKt.replace$default(com.disney.wdpro.fnb.commons.util.y.f((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getIncreasePartySizeOneGuestDisclaimerText(), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.e1
            public final Object invoke() {
                return DineCheckInCopyProviderImpl.increasePartySizeOneGuestDisclaimerText$lambda$0(this.a);
            }
        }), CURRENT_PARTY_SIZE_TARGET, String.valueOf(originalPartySize), false, 4, (Object) null);
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    public void setLocationSettings(@Nullable LocationSettingsResponse locationSettingsResponse) {
        this.locationSettings = locationSettingsResponse;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    public void setWaitTimesResponse(@Nullable WaitTimesResponse waitTimesResponse) {
        this.waitTimesResponse = waitTimesResponse;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String viewCtaAccessibility(@NotNull String header) {
        Intrinsics.checkNotNullParameter(header, "header");
        String string = this.context.getResources().getString(R.string.dine_check_in_questionnaire_edit_button_content_description, getView() + " " + header);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String walkUpReservationRequiredAffiliationMessage(@Nullable String message) {
        return com.disney.wdpro.fnb.commons.util.y.f(message, new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.d3
            public final Object invoke() {
                return DineCheckInCopyProviderImpl.walkUpReservationRequiredAffiliationMessage$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String walkUpReservationRequiredAffiliationTitle(@Nullable String title) {
        return com.disney.wdpro.fnb.commons.util.y.f(title, new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.m
            public final Object invoke() {
                return DineCheckInCopyProviderImpl.walkUpReservationRequiredAffiliationTitle$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider
    @NotNull
    public String walkupPartyMixAddGuestsDisclaimer(int maxPartySize) {
        DynamicContent dynamicContent;
        LocationSettingsResponse locationSettings = getLocationSettings();
        String strF = com.disney.wdpro.fnb.commons.util.y.f(StringExtKt.replaceDynamicArgument((locationSettings == null || (dynamicContent = locationSettings.getDynamicContent()) == null) ? null : dynamicContent.getWalkupPartyMixAddGuestsDisclaimer(), NUM_TARGET, ArgumentFormat.INTEGER), new Function0() { // from class: com.disney.wdpro.dinecheckin.common.copy.z0
            public final Object invoke() {
                return DineCheckInCopyProviderImpl.walkupPartyMixAddGuestsDisclaimer$lambda$0(this.a);
            }
        });
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(strF, Arrays.copyOf(new Object[]{Integer.valueOf(maxPartySize)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
