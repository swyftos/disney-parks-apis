package com.disney.wdpro.support.acp.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.android.games.paddleboat.GameControllerManager;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000'\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0003\b\u008e\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0004\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b1\u00102J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J²\u0004\u0010\u0090\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0017\u0010\u0091\u0001\u001a\u00030\u0092\u00012\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0094\u0001HÖ\u0003J\u000b\u0010\u0095\u0001\u001a\u00030\u0096\u0001HÖ\u0001J\n\u0010\u0097\u0001\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00104R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00104R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00104R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00104R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u00104R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u00104R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u00104R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u00104R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u00104R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u00104R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u00104R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u00104R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u00104R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u00104R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u00104R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u00104R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u00104R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u00104R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u00104R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u00104R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u00104R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u00104R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u00104R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u00104R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u00104R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u00104R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u00104R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u00104R\u0018\u0010 \u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u00104R\u0018\u0010!\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u00104R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u00104R\u0018\u0010#\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u00104R\u0018\u0010$\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u00104R\u0018\u0010%\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u00104R\u0018\u0010&\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u00104R\u0018\u0010'\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u00104R\u0018\u0010(\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u00104R\u0018\u0010)\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bZ\u00104R\u0018\u0010*\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b[\u00104R\u0018\u0010+\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\\\u00104R\u0018\u0010,\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b]\u00104R\u0018\u0010-\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b^\u00104R\u0018\u0010.\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b_\u00104R\u0018\u0010/\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b`\u00104R\u0018\u00100\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\ba\u00104¨\u0006\u0098\u0001"}, d2 = {"Lcom/disney/wdpro/support/acp/model/GlimmerVideoTemplate;", "Ljava/io/Serializable;", "videoTemplateQualifyText", "", "videoTemplateValidDateText", "videoTemplateXMaterialsText", "videoTemplateCreateButtonText", "videoTemplateHowToGetText", "videoTemplateWaitForUnlockButtonText", "videoTemplateExportButtonText", "videoTemplateSelectXMaterialsText", "videoTemplateSetCoverText", "videoTemplateMoveToSelectCoverText", "videoTemplateSaveButtonText", "videoTemplateReplaceButtonText", "videoTemplateCutButtonText", "videoTemplateSelectContentTitle", "videoTemplateTabAllText", "videoTemplateTabVideoText", "videoTemplateTabPhotoText", "videoTemplateDragToSetAreaText", "videoTemplateConfirmButtonText", "videoTemplateInExportingText", "videoTemplateInExportingPromptText", "videoTemplateExportSuccessText", "videoTemplateExportSuccessPromptText", "videoTemplateExportFailText", "videoTemplateExportFailPromptText", "videoTemplateExportMemoryFailPromptText", "videoTemplateCompleteButtonText", "videoTemplateBackToEditButtonText", "videoTemplateErrorTooShortText", "videoTemplateErrorTooLargeText", "videoTemplateErrorTypeCantSupportText", "videoTemplateCancelPopupTilte", "videoTemplateCancelPopupText", "videoTemplateCancelPopupExitButtonText", "videoTemplateCancelPopupContinueButtonText", "videoTemplateBindedText", "videoTemplateGoToBindText", "videoTemplateContentCheckMaxCount", "videoTemplateNextButtonText", "videoTemplateHaveEnteredText", "videoTemplateHaveEnteredHowToGetText", "videoTemplateDownloadingText", "videoMaterialInstallingText", "videoMaterialInstallationFailedText", "videoTemplateBindedHowToGetText", "videoTemplateHaveOpenedText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVideoTemplateQualifyText", "()Ljava/lang/String;", "getVideoTemplateValidDateText", "getVideoTemplateXMaterialsText", "getVideoTemplateCreateButtonText", "getVideoTemplateHowToGetText", "getVideoTemplateWaitForUnlockButtonText", "getVideoTemplateExportButtonText", "getVideoTemplateSelectXMaterialsText", "getVideoTemplateSetCoverText", "getVideoTemplateMoveToSelectCoverText", "getVideoTemplateSaveButtonText", "getVideoTemplateReplaceButtonText", "getVideoTemplateCutButtonText", "getVideoTemplateSelectContentTitle", "getVideoTemplateTabAllText", "getVideoTemplateTabVideoText", "getVideoTemplateTabPhotoText", "getVideoTemplateDragToSetAreaText", "getVideoTemplateConfirmButtonText", "getVideoTemplateInExportingText", "getVideoTemplateInExportingPromptText", "getVideoTemplateExportSuccessText", "getVideoTemplateExportSuccessPromptText", "getVideoTemplateExportFailText", "getVideoTemplateExportFailPromptText", "getVideoTemplateExportMemoryFailPromptText", "getVideoTemplateCompleteButtonText", "getVideoTemplateBackToEditButtonText", "getVideoTemplateErrorTooShortText", "getVideoTemplateErrorTooLargeText", "getVideoTemplateErrorTypeCantSupportText", "getVideoTemplateCancelPopupTilte", "getVideoTemplateCancelPopupText", "getVideoTemplateCancelPopupExitButtonText", "getVideoTemplateCancelPopupContinueButtonText", "getVideoTemplateBindedText", "getVideoTemplateGoToBindText", "getVideoTemplateContentCheckMaxCount", "getVideoTemplateNextButtonText", "getVideoTemplateHaveEnteredText", "getVideoTemplateHaveEnteredHowToGetText", "getVideoTemplateDownloadingText", "getVideoMaterialInstallingText", "getVideoMaterialInstallationFailedText", "getVideoTemplateBindedHowToGetText", "getVideoTemplateHaveOpenedText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GlimmerVideoTemplate implements Serializable {

    @SerializedName("glimmerVideoMaterialInstallationFailedText")
    private final String videoMaterialInstallationFailedText;

    @SerializedName("glimmerVideoMaterialInstallingText")
    private final String videoMaterialInstallingText;

    @SerializedName("glimmerVideoTemplateBackToEditButtonText")
    private final String videoTemplateBackToEditButtonText;

    @SerializedName("glimmerVideoTemplateBindedHowToGetText")
    private final String videoTemplateBindedHowToGetText;

    @SerializedName("glimmerVideoTemplateBindedText")
    private final String videoTemplateBindedText;

    @SerializedName("glimmerVideoTemplateCancelPopupContinueButtonText")
    private final String videoTemplateCancelPopupContinueButtonText;

    @SerializedName("glimmerVideoTemplateCancelPopupExitButtonText")
    private final String videoTemplateCancelPopupExitButtonText;

    @SerializedName("glimmerVideoTemplateCancelPopupText")
    private final String videoTemplateCancelPopupText;

    @SerializedName("glimmerVideoTemplateCancelPopupTilte")
    private final String videoTemplateCancelPopupTilte;

    @SerializedName("glimmerVideoTemplateCompleteButtonText")
    private final String videoTemplateCompleteButtonText;

    @SerializedName("glimmerVideoTemplateConfirmButtonText")
    private final String videoTemplateConfirmButtonText;

    @SerializedName("glimmerVideoTemplateContentCheckMaxCount")
    private final String videoTemplateContentCheckMaxCount;

    @SerializedName("glimmerVideoTemplateCreateButtonText")
    private final String videoTemplateCreateButtonText;

    @SerializedName("glimmerVideoTemplateCutButtonText")
    private final String videoTemplateCutButtonText;

    @SerializedName("glimmerVideoTemplateDownloadingText")
    private final String videoTemplateDownloadingText;

    @SerializedName("glimmerVideoTemplateDragToSetAreaText")
    private final String videoTemplateDragToSetAreaText;

    @SerializedName("glimmerVideoTemplateErrorTooLargeText")
    private final String videoTemplateErrorTooLargeText;

    @SerializedName("glimmerVideoTemplateErrorTooShortText")
    private final String videoTemplateErrorTooShortText;

    @SerializedName("glimmerVideoTemplateErrorTypeCantSupportText")
    private final String videoTemplateErrorTypeCantSupportText;

    @SerializedName("glimmerVideoTemplateExportButtonText")
    private final String videoTemplateExportButtonText;

    @SerializedName("glimmerVideoTemplateExportFailPromptText")
    private final String videoTemplateExportFailPromptText;

    @SerializedName("glimmerVideoTemplateExportFailText")
    private final String videoTemplateExportFailText;

    @SerializedName("glimmerVideoTemplateExportMemoryFailPromptText")
    private final String videoTemplateExportMemoryFailPromptText;

    @SerializedName("glimmerVideoTemplateExportSuccessPromptText")
    private final String videoTemplateExportSuccessPromptText;

    @SerializedName("glimmerVideoTemplateExportSuccessText")
    private final String videoTemplateExportSuccessText;

    @SerializedName("glimmerVideoTemplateGoToBindText")
    private final String videoTemplateGoToBindText;

    @SerializedName("glimmerVideoTemplateHaveEnteredHowToGetText")
    private final String videoTemplateHaveEnteredHowToGetText;

    @SerializedName("glimmerVideoTemplateHaveEnteredText")
    private final String videoTemplateHaveEnteredText;

    @SerializedName("glimmerVideoTemplateHaveOpenedText")
    private final String videoTemplateHaveOpenedText;

    @SerializedName("glimmerVideoTemplateHowToGetText")
    private final String videoTemplateHowToGetText;

    @SerializedName("glimmerVideoTemplateInExportingPromptText")
    private final String videoTemplateInExportingPromptText;

    @SerializedName("glimmerVideoTemplateInExportingText")
    private final String videoTemplateInExportingText;

    @SerializedName("glimmerVideoTemplateMoveToSelectCoverText")
    private final String videoTemplateMoveToSelectCoverText;

    @SerializedName("glimmerVideoTemplateNextButtonText")
    private final String videoTemplateNextButtonText;

    @SerializedName("glimmerVideoTemplateQualifyText")
    private final String videoTemplateQualifyText;

    @SerializedName("glimmerVideoTemplateReplaceButtonText")
    private final String videoTemplateReplaceButtonText;

    @SerializedName("glimmerVideoTemplateSaveButtonText")
    private final String videoTemplateSaveButtonText;

    @SerializedName("glimmerVideoTemplateSelectContentTitle")
    private final String videoTemplateSelectContentTitle;

    @SerializedName("glimmerVideoTemplateSelectXMaterialsText")
    private final String videoTemplateSelectXMaterialsText;

    @SerializedName("glimmerVideoTemplateSetCoverText")
    private final String videoTemplateSetCoverText;

    @SerializedName("glimmerVideoTemplateTabAllText")
    private final String videoTemplateTabAllText;

    @SerializedName("glimmerVideoTemplateTabPhotoText")
    private final String videoTemplateTabPhotoText;

    @SerializedName("glimmerVideoTemplateTabVideoText")
    private final String videoTemplateTabVideoText;

    @SerializedName("glimmerVideoTemplateValidDateText")
    private final String videoTemplateValidDateText;

    @SerializedName("glimmerVideoTemplateWaitForUnlockButtonText")
    private final String videoTemplateWaitForUnlockButtonText;

    @SerializedName("glimmerVideoTemplateXMaterialsText")
    private final String videoTemplateXMaterialsText;

    public GlimmerVideoTemplate() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 16383, null);
    }

    public GlimmerVideoTemplate(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43, String str44, String str45, String str46) {
        this.videoTemplateQualifyText = str;
        this.videoTemplateValidDateText = str2;
        this.videoTemplateXMaterialsText = str3;
        this.videoTemplateCreateButtonText = str4;
        this.videoTemplateHowToGetText = str5;
        this.videoTemplateWaitForUnlockButtonText = str6;
        this.videoTemplateExportButtonText = str7;
        this.videoTemplateSelectXMaterialsText = str8;
        this.videoTemplateSetCoverText = str9;
        this.videoTemplateMoveToSelectCoverText = str10;
        this.videoTemplateSaveButtonText = str11;
        this.videoTemplateReplaceButtonText = str12;
        this.videoTemplateCutButtonText = str13;
        this.videoTemplateSelectContentTitle = str14;
        this.videoTemplateTabAllText = str15;
        this.videoTemplateTabVideoText = str16;
        this.videoTemplateTabPhotoText = str17;
        this.videoTemplateDragToSetAreaText = str18;
        this.videoTemplateConfirmButtonText = str19;
        this.videoTemplateInExportingText = str20;
        this.videoTemplateInExportingPromptText = str21;
        this.videoTemplateExportSuccessText = str22;
        this.videoTemplateExportSuccessPromptText = str23;
        this.videoTemplateExportFailText = str24;
        this.videoTemplateExportFailPromptText = str25;
        this.videoTemplateExportMemoryFailPromptText = str26;
        this.videoTemplateCompleteButtonText = str27;
        this.videoTemplateBackToEditButtonText = str28;
        this.videoTemplateErrorTooShortText = str29;
        this.videoTemplateErrorTooLargeText = str30;
        this.videoTemplateErrorTypeCantSupportText = str31;
        this.videoTemplateCancelPopupTilte = str32;
        this.videoTemplateCancelPopupText = str33;
        this.videoTemplateCancelPopupExitButtonText = str34;
        this.videoTemplateCancelPopupContinueButtonText = str35;
        this.videoTemplateBindedText = str36;
        this.videoTemplateGoToBindText = str37;
        this.videoTemplateContentCheckMaxCount = str38;
        this.videoTemplateNextButtonText = str39;
        this.videoTemplateHaveEnteredText = str40;
        this.videoTemplateHaveEnteredHowToGetText = str41;
        this.videoTemplateDownloadingText = str42;
        this.videoMaterialInstallingText = str43;
        this.videoMaterialInstallationFailedText = str44;
        this.videoTemplateBindedHowToGetText = str45;
        this.videoTemplateHaveOpenedText = str46;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ GlimmerVideoTemplate(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43, String str44, String str45, String str46, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str47 = (i & 1) != 0 ? null : str;
        this(str47, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : str9, (i & 512) != 0 ? null : str10, (i & 1024) != 0 ? null : str11, (i & 2048) != 0 ? null : str12, (i & 4096) != 0 ? null : str13, (i & 8192) != 0 ? null : str14, (i & 16384) != 0 ? null : str15, (i & 32768) != 0 ? null : str16, (i & 65536) != 0 ? null : str17, (i & 131072) != 0 ? null : str18, (i & 262144) != 0 ? null : str19, (i & PKIFailureInfo.signerNotTrusted) != 0 ? null : str20, (i & 1048576) != 0 ? null : str21, (i & 2097152) != 0 ? null : str22, (i & 4194304) != 0 ? null : str23, (i & 8388608) != 0 ? null : str24, (i & GameControllerManager.DEVICEFLAG_LIGHT_PLAYER) != 0 ? null : str25, (i & GameControllerManager.DEVICEFLAG_LIGHT_RGB) != 0 ? null : str26, (i & 67108864) != 0 ? null : str27, (i & 134217728) != 0 ? null : str28, (i & 268435456) != 0 ? null : str29, (i & 536870912) != 0 ? null : str30, (i & 1073741824) != 0 ? null : str31, (i & Integer.MIN_VALUE) != 0 ? null : str32, (i2 & 1) != 0 ? null : str33, (i2 & 2) != 0 ? null : str34, (i2 & 4) != 0 ? null : str35, (i2 & 8) != 0 ? null : str36, (i2 & 16) != 0 ? null : str37, (i2 & 32) != 0 ? null : str38, (i2 & 64) != 0 ? null : str39, (i2 & 128) != 0 ? null : str40, (i2 & 256) != 0 ? null : str41, (i2 & 512) != 0 ? null : str42, (i2 & 1024) != 0 ? null : str43, (i2 & 2048) != 0 ? null : str44, (i2 & 4096) != 0 ? null : str45, (i2 & 8192) != 0 ? null : str46);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVideoTemplateQualifyText() {
        return this.videoTemplateQualifyText;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getVideoTemplateMoveToSelectCoverText() {
        return this.videoTemplateMoveToSelectCoverText;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getVideoTemplateSaveButtonText() {
        return this.videoTemplateSaveButtonText;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getVideoTemplateReplaceButtonText() {
        return this.videoTemplateReplaceButtonText;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getVideoTemplateCutButtonText() {
        return this.videoTemplateCutButtonText;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getVideoTemplateSelectContentTitle() {
        return this.videoTemplateSelectContentTitle;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getVideoTemplateTabAllText() {
        return this.videoTemplateTabAllText;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getVideoTemplateTabVideoText() {
        return this.videoTemplateTabVideoText;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getVideoTemplateTabPhotoText() {
        return this.videoTemplateTabPhotoText;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getVideoTemplateDragToSetAreaText() {
        return this.videoTemplateDragToSetAreaText;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getVideoTemplateConfirmButtonText() {
        return this.videoTemplateConfirmButtonText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVideoTemplateValidDateText() {
        return this.videoTemplateValidDateText;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getVideoTemplateInExportingText() {
        return this.videoTemplateInExportingText;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getVideoTemplateInExportingPromptText() {
        return this.videoTemplateInExportingPromptText;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getVideoTemplateExportSuccessText() {
        return this.videoTemplateExportSuccessText;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getVideoTemplateExportSuccessPromptText() {
        return this.videoTemplateExportSuccessPromptText;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getVideoTemplateExportFailText() {
        return this.videoTemplateExportFailText;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getVideoTemplateExportFailPromptText() {
        return this.videoTemplateExportFailPromptText;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getVideoTemplateExportMemoryFailPromptText() {
        return this.videoTemplateExportMemoryFailPromptText;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getVideoTemplateCompleteButtonText() {
        return this.videoTemplateCompleteButtonText;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getVideoTemplateBackToEditButtonText() {
        return this.videoTemplateBackToEditButtonText;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getVideoTemplateErrorTooShortText() {
        return this.videoTemplateErrorTooShortText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVideoTemplateXMaterialsText() {
        return this.videoTemplateXMaterialsText;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getVideoTemplateErrorTooLargeText() {
        return this.videoTemplateErrorTooLargeText;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getVideoTemplateErrorTypeCantSupportText() {
        return this.videoTemplateErrorTypeCantSupportText;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getVideoTemplateCancelPopupTilte() {
        return this.videoTemplateCancelPopupTilte;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getVideoTemplateCancelPopupText() {
        return this.videoTemplateCancelPopupText;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getVideoTemplateCancelPopupExitButtonText() {
        return this.videoTemplateCancelPopupExitButtonText;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getVideoTemplateCancelPopupContinueButtonText() {
        return this.videoTemplateCancelPopupContinueButtonText;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getVideoTemplateBindedText() {
        return this.videoTemplateBindedText;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getVideoTemplateGoToBindText() {
        return this.videoTemplateGoToBindText;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getVideoTemplateContentCheckMaxCount() {
        return this.videoTemplateContentCheckMaxCount;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final String getVideoTemplateNextButtonText() {
        return this.videoTemplateNextButtonText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVideoTemplateCreateButtonText() {
        return this.videoTemplateCreateButtonText;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getVideoTemplateHaveEnteredText() {
        return this.videoTemplateHaveEnteredText;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final String getVideoTemplateHaveEnteredHowToGetText() {
        return this.videoTemplateHaveEnteredHowToGetText;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final String getVideoTemplateDownloadingText() {
        return this.videoTemplateDownloadingText;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final String getVideoMaterialInstallingText() {
        return this.videoMaterialInstallingText;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final String getVideoMaterialInstallationFailedText() {
        return this.videoMaterialInstallationFailedText;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final String getVideoTemplateBindedHowToGetText() {
        return this.videoTemplateBindedHowToGetText;
    }

    /* JADX INFO: renamed from: component46, reason: from getter */
    public final String getVideoTemplateHaveOpenedText() {
        return this.videoTemplateHaveOpenedText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVideoTemplateHowToGetText() {
        return this.videoTemplateHowToGetText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVideoTemplateWaitForUnlockButtonText() {
        return this.videoTemplateWaitForUnlockButtonText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVideoTemplateExportButtonText() {
        return this.videoTemplateExportButtonText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getVideoTemplateSelectXMaterialsText() {
        return this.videoTemplateSelectXMaterialsText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getVideoTemplateSetCoverText() {
        return this.videoTemplateSetCoverText;
    }

    public final GlimmerVideoTemplate copy(String videoTemplateQualifyText, String videoTemplateValidDateText, String videoTemplateXMaterialsText, String videoTemplateCreateButtonText, String videoTemplateHowToGetText, String videoTemplateWaitForUnlockButtonText, String videoTemplateExportButtonText, String videoTemplateSelectXMaterialsText, String videoTemplateSetCoverText, String videoTemplateMoveToSelectCoverText, String videoTemplateSaveButtonText, String videoTemplateReplaceButtonText, String videoTemplateCutButtonText, String videoTemplateSelectContentTitle, String videoTemplateTabAllText, String videoTemplateTabVideoText, String videoTemplateTabPhotoText, String videoTemplateDragToSetAreaText, String videoTemplateConfirmButtonText, String videoTemplateInExportingText, String videoTemplateInExportingPromptText, String videoTemplateExportSuccessText, String videoTemplateExportSuccessPromptText, String videoTemplateExportFailText, String videoTemplateExportFailPromptText, String videoTemplateExportMemoryFailPromptText, String videoTemplateCompleteButtonText, String videoTemplateBackToEditButtonText, String videoTemplateErrorTooShortText, String videoTemplateErrorTooLargeText, String videoTemplateErrorTypeCantSupportText, String videoTemplateCancelPopupTilte, String videoTemplateCancelPopupText, String videoTemplateCancelPopupExitButtonText, String videoTemplateCancelPopupContinueButtonText, String videoTemplateBindedText, String videoTemplateGoToBindText, String videoTemplateContentCheckMaxCount, String videoTemplateNextButtonText, String videoTemplateHaveEnteredText, String videoTemplateHaveEnteredHowToGetText, String videoTemplateDownloadingText, String videoMaterialInstallingText, String videoMaterialInstallationFailedText, String videoTemplateBindedHowToGetText, String videoTemplateHaveOpenedText) {
        return new GlimmerVideoTemplate(videoTemplateQualifyText, videoTemplateValidDateText, videoTemplateXMaterialsText, videoTemplateCreateButtonText, videoTemplateHowToGetText, videoTemplateWaitForUnlockButtonText, videoTemplateExportButtonText, videoTemplateSelectXMaterialsText, videoTemplateSetCoverText, videoTemplateMoveToSelectCoverText, videoTemplateSaveButtonText, videoTemplateReplaceButtonText, videoTemplateCutButtonText, videoTemplateSelectContentTitle, videoTemplateTabAllText, videoTemplateTabVideoText, videoTemplateTabPhotoText, videoTemplateDragToSetAreaText, videoTemplateConfirmButtonText, videoTemplateInExportingText, videoTemplateInExportingPromptText, videoTemplateExportSuccessText, videoTemplateExportSuccessPromptText, videoTemplateExportFailText, videoTemplateExportFailPromptText, videoTemplateExportMemoryFailPromptText, videoTemplateCompleteButtonText, videoTemplateBackToEditButtonText, videoTemplateErrorTooShortText, videoTemplateErrorTooLargeText, videoTemplateErrorTypeCantSupportText, videoTemplateCancelPopupTilte, videoTemplateCancelPopupText, videoTemplateCancelPopupExitButtonText, videoTemplateCancelPopupContinueButtonText, videoTemplateBindedText, videoTemplateGoToBindText, videoTemplateContentCheckMaxCount, videoTemplateNextButtonText, videoTemplateHaveEnteredText, videoTemplateHaveEnteredHowToGetText, videoTemplateDownloadingText, videoMaterialInstallingText, videoMaterialInstallationFailedText, videoTemplateBindedHowToGetText, videoTemplateHaveOpenedText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlimmerVideoTemplate)) {
            return false;
        }
        GlimmerVideoTemplate glimmerVideoTemplate = (GlimmerVideoTemplate) other;
        return Intrinsics.areEqual(this.videoTemplateQualifyText, glimmerVideoTemplate.videoTemplateQualifyText) && Intrinsics.areEqual(this.videoTemplateValidDateText, glimmerVideoTemplate.videoTemplateValidDateText) && Intrinsics.areEqual(this.videoTemplateXMaterialsText, glimmerVideoTemplate.videoTemplateXMaterialsText) && Intrinsics.areEqual(this.videoTemplateCreateButtonText, glimmerVideoTemplate.videoTemplateCreateButtonText) && Intrinsics.areEqual(this.videoTemplateHowToGetText, glimmerVideoTemplate.videoTemplateHowToGetText) && Intrinsics.areEqual(this.videoTemplateWaitForUnlockButtonText, glimmerVideoTemplate.videoTemplateWaitForUnlockButtonText) && Intrinsics.areEqual(this.videoTemplateExportButtonText, glimmerVideoTemplate.videoTemplateExportButtonText) && Intrinsics.areEqual(this.videoTemplateSelectXMaterialsText, glimmerVideoTemplate.videoTemplateSelectXMaterialsText) && Intrinsics.areEqual(this.videoTemplateSetCoverText, glimmerVideoTemplate.videoTemplateSetCoverText) && Intrinsics.areEqual(this.videoTemplateMoveToSelectCoverText, glimmerVideoTemplate.videoTemplateMoveToSelectCoverText) && Intrinsics.areEqual(this.videoTemplateSaveButtonText, glimmerVideoTemplate.videoTemplateSaveButtonText) && Intrinsics.areEqual(this.videoTemplateReplaceButtonText, glimmerVideoTemplate.videoTemplateReplaceButtonText) && Intrinsics.areEqual(this.videoTemplateCutButtonText, glimmerVideoTemplate.videoTemplateCutButtonText) && Intrinsics.areEqual(this.videoTemplateSelectContentTitle, glimmerVideoTemplate.videoTemplateSelectContentTitle) && Intrinsics.areEqual(this.videoTemplateTabAllText, glimmerVideoTemplate.videoTemplateTabAllText) && Intrinsics.areEqual(this.videoTemplateTabVideoText, glimmerVideoTemplate.videoTemplateTabVideoText) && Intrinsics.areEqual(this.videoTemplateTabPhotoText, glimmerVideoTemplate.videoTemplateTabPhotoText) && Intrinsics.areEqual(this.videoTemplateDragToSetAreaText, glimmerVideoTemplate.videoTemplateDragToSetAreaText) && Intrinsics.areEqual(this.videoTemplateConfirmButtonText, glimmerVideoTemplate.videoTemplateConfirmButtonText) && Intrinsics.areEqual(this.videoTemplateInExportingText, glimmerVideoTemplate.videoTemplateInExportingText) && Intrinsics.areEqual(this.videoTemplateInExportingPromptText, glimmerVideoTemplate.videoTemplateInExportingPromptText) && Intrinsics.areEqual(this.videoTemplateExportSuccessText, glimmerVideoTemplate.videoTemplateExportSuccessText) && Intrinsics.areEqual(this.videoTemplateExportSuccessPromptText, glimmerVideoTemplate.videoTemplateExportSuccessPromptText) && Intrinsics.areEqual(this.videoTemplateExportFailText, glimmerVideoTemplate.videoTemplateExportFailText) && Intrinsics.areEqual(this.videoTemplateExportFailPromptText, glimmerVideoTemplate.videoTemplateExportFailPromptText) && Intrinsics.areEqual(this.videoTemplateExportMemoryFailPromptText, glimmerVideoTemplate.videoTemplateExportMemoryFailPromptText) && Intrinsics.areEqual(this.videoTemplateCompleteButtonText, glimmerVideoTemplate.videoTemplateCompleteButtonText) && Intrinsics.areEqual(this.videoTemplateBackToEditButtonText, glimmerVideoTemplate.videoTemplateBackToEditButtonText) && Intrinsics.areEqual(this.videoTemplateErrorTooShortText, glimmerVideoTemplate.videoTemplateErrorTooShortText) && Intrinsics.areEqual(this.videoTemplateErrorTooLargeText, glimmerVideoTemplate.videoTemplateErrorTooLargeText) && Intrinsics.areEqual(this.videoTemplateErrorTypeCantSupportText, glimmerVideoTemplate.videoTemplateErrorTypeCantSupportText) && Intrinsics.areEqual(this.videoTemplateCancelPopupTilte, glimmerVideoTemplate.videoTemplateCancelPopupTilte) && Intrinsics.areEqual(this.videoTemplateCancelPopupText, glimmerVideoTemplate.videoTemplateCancelPopupText) && Intrinsics.areEqual(this.videoTemplateCancelPopupExitButtonText, glimmerVideoTemplate.videoTemplateCancelPopupExitButtonText) && Intrinsics.areEqual(this.videoTemplateCancelPopupContinueButtonText, glimmerVideoTemplate.videoTemplateCancelPopupContinueButtonText) && Intrinsics.areEqual(this.videoTemplateBindedText, glimmerVideoTemplate.videoTemplateBindedText) && Intrinsics.areEqual(this.videoTemplateGoToBindText, glimmerVideoTemplate.videoTemplateGoToBindText) && Intrinsics.areEqual(this.videoTemplateContentCheckMaxCount, glimmerVideoTemplate.videoTemplateContentCheckMaxCount) && Intrinsics.areEqual(this.videoTemplateNextButtonText, glimmerVideoTemplate.videoTemplateNextButtonText) && Intrinsics.areEqual(this.videoTemplateHaveEnteredText, glimmerVideoTemplate.videoTemplateHaveEnteredText) && Intrinsics.areEqual(this.videoTemplateHaveEnteredHowToGetText, glimmerVideoTemplate.videoTemplateHaveEnteredHowToGetText) && Intrinsics.areEqual(this.videoTemplateDownloadingText, glimmerVideoTemplate.videoTemplateDownloadingText) && Intrinsics.areEqual(this.videoMaterialInstallingText, glimmerVideoTemplate.videoMaterialInstallingText) && Intrinsics.areEqual(this.videoMaterialInstallationFailedText, glimmerVideoTemplate.videoMaterialInstallationFailedText) && Intrinsics.areEqual(this.videoTemplateBindedHowToGetText, glimmerVideoTemplate.videoTemplateBindedHowToGetText) && Intrinsics.areEqual(this.videoTemplateHaveOpenedText, glimmerVideoTemplate.videoTemplateHaveOpenedText);
    }

    public final String getVideoMaterialInstallationFailedText() {
        return this.videoMaterialInstallationFailedText;
    }

    public final String getVideoMaterialInstallingText() {
        return this.videoMaterialInstallingText;
    }

    public final String getVideoTemplateBackToEditButtonText() {
        return this.videoTemplateBackToEditButtonText;
    }

    public final String getVideoTemplateBindedHowToGetText() {
        return this.videoTemplateBindedHowToGetText;
    }

    public final String getVideoTemplateBindedText() {
        return this.videoTemplateBindedText;
    }

    public final String getVideoTemplateCancelPopupContinueButtonText() {
        return this.videoTemplateCancelPopupContinueButtonText;
    }

    public final String getVideoTemplateCancelPopupExitButtonText() {
        return this.videoTemplateCancelPopupExitButtonText;
    }

    public final String getVideoTemplateCancelPopupText() {
        return this.videoTemplateCancelPopupText;
    }

    public final String getVideoTemplateCancelPopupTilte() {
        return this.videoTemplateCancelPopupTilte;
    }

    public final String getVideoTemplateCompleteButtonText() {
        return this.videoTemplateCompleteButtonText;
    }

    public final String getVideoTemplateConfirmButtonText() {
        return this.videoTemplateConfirmButtonText;
    }

    public final String getVideoTemplateContentCheckMaxCount() {
        return this.videoTemplateContentCheckMaxCount;
    }

    public final String getVideoTemplateCreateButtonText() {
        return this.videoTemplateCreateButtonText;
    }

    public final String getVideoTemplateCutButtonText() {
        return this.videoTemplateCutButtonText;
    }

    public final String getVideoTemplateDownloadingText() {
        return this.videoTemplateDownloadingText;
    }

    public final String getVideoTemplateDragToSetAreaText() {
        return this.videoTemplateDragToSetAreaText;
    }

    public final String getVideoTemplateErrorTooLargeText() {
        return this.videoTemplateErrorTooLargeText;
    }

    public final String getVideoTemplateErrorTooShortText() {
        return this.videoTemplateErrorTooShortText;
    }

    public final String getVideoTemplateErrorTypeCantSupportText() {
        return this.videoTemplateErrorTypeCantSupportText;
    }

    public final String getVideoTemplateExportButtonText() {
        return this.videoTemplateExportButtonText;
    }

    public final String getVideoTemplateExportFailPromptText() {
        return this.videoTemplateExportFailPromptText;
    }

    public final String getVideoTemplateExportFailText() {
        return this.videoTemplateExportFailText;
    }

    public final String getVideoTemplateExportMemoryFailPromptText() {
        return this.videoTemplateExportMemoryFailPromptText;
    }

    public final String getVideoTemplateExportSuccessPromptText() {
        return this.videoTemplateExportSuccessPromptText;
    }

    public final String getVideoTemplateExportSuccessText() {
        return this.videoTemplateExportSuccessText;
    }

    public final String getVideoTemplateGoToBindText() {
        return this.videoTemplateGoToBindText;
    }

    public final String getVideoTemplateHaveEnteredHowToGetText() {
        return this.videoTemplateHaveEnteredHowToGetText;
    }

    public final String getVideoTemplateHaveEnteredText() {
        return this.videoTemplateHaveEnteredText;
    }

    public final String getVideoTemplateHaveOpenedText() {
        return this.videoTemplateHaveOpenedText;
    }

    public final String getVideoTemplateHowToGetText() {
        return this.videoTemplateHowToGetText;
    }

    public final String getVideoTemplateInExportingPromptText() {
        return this.videoTemplateInExportingPromptText;
    }

    public final String getVideoTemplateInExportingText() {
        return this.videoTemplateInExportingText;
    }

    public final String getVideoTemplateMoveToSelectCoverText() {
        return this.videoTemplateMoveToSelectCoverText;
    }

    public final String getVideoTemplateNextButtonText() {
        return this.videoTemplateNextButtonText;
    }

    public final String getVideoTemplateQualifyText() {
        return this.videoTemplateQualifyText;
    }

    public final String getVideoTemplateReplaceButtonText() {
        return this.videoTemplateReplaceButtonText;
    }

    public final String getVideoTemplateSaveButtonText() {
        return this.videoTemplateSaveButtonText;
    }

    public final String getVideoTemplateSelectContentTitle() {
        return this.videoTemplateSelectContentTitle;
    }

    public final String getVideoTemplateSelectXMaterialsText() {
        return this.videoTemplateSelectXMaterialsText;
    }

    public final String getVideoTemplateSetCoverText() {
        return this.videoTemplateSetCoverText;
    }

    public final String getVideoTemplateTabAllText() {
        return this.videoTemplateTabAllText;
    }

    public final String getVideoTemplateTabPhotoText() {
        return this.videoTemplateTabPhotoText;
    }

    public final String getVideoTemplateTabVideoText() {
        return this.videoTemplateTabVideoText;
    }

    public final String getVideoTemplateValidDateText() {
        return this.videoTemplateValidDateText;
    }

    public final String getVideoTemplateWaitForUnlockButtonText() {
        return this.videoTemplateWaitForUnlockButtonText;
    }

    public final String getVideoTemplateXMaterialsText() {
        return this.videoTemplateXMaterialsText;
    }

    public int hashCode() {
        String str = this.videoTemplateQualifyText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.videoTemplateValidDateText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.videoTemplateXMaterialsText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.videoTemplateCreateButtonText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.videoTemplateHowToGetText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.videoTemplateWaitForUnlockButtonText;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.videoTemplateExportButtonText;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.videoTemplateSelectXMaterialsText;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.videoTemplateSetCoverText;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.videoTemplateMoveToSelectCoverText;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.videoTemplateSaveButtonText;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.videoTemplateReplaceButtonText;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.videoTemplateCutButtonText;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.videoTemplateSelectContentTitle;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.videoTemplateTabAllText;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.videoTemplateTabVideoText;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.videoTemplateTabPhotoText;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.videoTemplateDragToSetAreaText;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.videoTemplateConfirmButtonText;
        int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.videoTemplateInExportingText;
        int iHashCode20 = (iHashCode19 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.videoTemplateInExportingPromptText;
        int iHashCode21 = (iHashCode20 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.videoTemplateExportSuccessText;
        int iHashCode22 = (iHashCode21 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.videoTemplateExportSuccessPromptText;
        int iHashCode23 = (iHashCode22 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.videoTemplateExportFailText;
        int iHashCode24 = (iHashCode23 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.videoTemplateExportFailPromptText;
        int iHashCode25 = (iHashCode24 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.videoTemplateExportMemoryFailPromptText;
        int iHashCode26 = (iHashCode25 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.videoTemplateCompleteButtonText;
        int iHashCode27 = (iHashCode26 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.videoTemplateBackToEditButtonText;
        int iHashCode28 = (iHashCode27 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.videoTemplateErrorTooShortText;
        int iHashCode29 = (iHashCode28 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.videoTemplateErrorTooLargeText;
        int iHashCode30 = (iHashCode29 + (str30 == null ? 0 : str30.hashCode())) * 31;
        String str31 = this.videoTemplateErrorTypeCantSupportText;
        int iHashCode31 = (iHashCode30 + (str31 == null ? 0 : str31.hashCode())) * 31;
        String str32 = this.videoTemplateCancelPopupTilte;
        int iHashCode32 = (iHashCode31 + (str32 == null ? 0 : str32.hashCode())) * 31;
        String str33 = this.videoTemplateCancelPopupText;
        int iHashCode33 = (iHashCode32 + (str33 == null ? 0 : str33.hashCode())) * 31;
        String str34 = this.videoTemplateCancelPopupExitButtonText;
        int iHashCode34 = (iHashCode33 + (str34 == null ? 0 : str34.hashCode())) * 31;
        String str35 = this.videoTemplateCancelPopupContinueButtonText;
        int iHashCode35 = (iHashCode34 + (str35 == null ? 0 : str35.hashCode())) * 31;
        String str36 = this.videoTemplateBindedText;
        int iHashCode36 = (iHashCode35 + (str36 == null ? 0 : str36.hashCode())) * 31;
        String str37 = this.videoTemplateGoToBindText;
        int iHashCode37 = (iHashCode36 + (str37 == null ? 0 : str37.hashCode())) * 31;
        String str38 = this.videoTemplateContentCheckMaxCount;
        int iHashCode38 = (iHashCode37 + (str38 == null ? 0 : str38.hashCode())) * 31;
        String str39 = this.videoTemplateNextButtonText;
        int iHashCode39 = (iHashCode38 + (str39 == null ? 0 : str39.hashCode())) * 31;
        String str40 = this.videoTemplateHaveEnteredText;
        int iHashCode40 = (iHashCode39 + (str40 == null ? 0 : str40.hashCode())) * 31;
        String str41 = this.videoTemplateHaveEnteredHowToGetText;
        int iHashCode41 = (iHashCode40 + (str41 == null ? 0 : str41.hashCode())) * 31;
        String str42 = this.videoTemplateDownloadingText;
        int iHashCode42 = (iHashCode41 + (str42 == null ? 0 : str42.hashCode())) * 31;
        String str43 = this.videoMaterialInstallingText;
        int iHashCode43 = (iHashCode42 + (str43 == null ? 0 : str43.hashCode())) * 31;
        String str44 = this.videoMaterialInstallationFailedText;
        int iHashCode44 = (iHashCode43 + (str44 == null ? 0 : str44.hashCode())) * 31;
        String str45 = this.videoTemplateBindedHowToGetText;
        int iHashCode45 = (iHashCode44 + (str45 == null ? 0 : str45.hashCode())) * 31;
        String str46 = this.videoTemplateHaveOpenedText;
        return iHashCode45 + (str46 != null ? str46.hashCode() : 0);
    }

    public String toString() {
        return "GlimmerVideoTemplate(videoTemplateQualifyText=" + this.videoTemplateQualifyText + ", videoTemplateValidDateText=" + this.videoTemplateValidDateText + ", videoTemplateXMaterialsText=" + this.videoTemplateXMaterialsText + ", videoTemplateCreateButtonText=" + this.videoTemplateCreateButtonText + ", videoTemplateHowToGetText=" + this.videoTemplateHowToGetText + ", videoTemplateWaitForUnlockButtonText=" + this.videoTemplateWaitForUnlockButtonText + ", videoTemplateExportButtonText=" + this.videoTemplateExportButtonText + ", videoTemplateSelectXMaterialsText=" + this.videoTemplateSelectXMaterialsText + ", videoTemplateSetCoverText=" + this.videoTemplateSetCoverText + ", videoTemplateMoveToSelectCoverText=" + this.videoTemplateMoveToSelectCoverText + ", videoTemplateSaveButtonText=" + this.videoTemplateSaveButtonText + ", videoTemplateReplaceButtonText=" + this.videoTemplateReplaceButtonText + ", videoTemplateCutButtonText=" + this.videoTemplateCutButtonText + ", videoTemplateSelectContentTitle=" + this.videoTemplateSelectContentTitle + ", videoTemplateTabAllText=" + this.videoTemplateTabAllText + ", videoTemplateTabVideoText=" + this.videoTemplateTabVideoText + ", videoTemplateTabPhotoText=" + this.videoTemplateTabPhotoText + ", videoTemplateDragToSetAreaText=" + this.videoTemplateDragToSetAreaText + ", videoTemplateConfirmButtonText=" + this.videoTemplateConfirmButtonText + ", videoTemplateInExportingText=" + this.videoTemplateInExportingText + ", videoTemplateInExportingPromptText=" + this.videoTemplateInExportingPromptText + ", videoTemplateExportSuccessText=" + this.videoTemplateExportSuccessText + ", videoTemplateExportSuccessPromptText=" + this.videoTemplateExportSuccessPromptText + ", videoTemplateExportFailText=" + this.videoTemplateExportFailText + ", videoTemplateExportFailPromptText=" + this.videoTemplateExportFailPromptText + ", videoTemplateExportMemoryFailPromptText=" + this.videoTemplateExportMemoryFailPromptText + ", videoTemplateCompleteButtonText=" + this.videoTemplateCompleteButtonText + ", videoTemplateBackToEditButtonText=" + this.videoTemplateBackToEditButtonText + ", videoTemplateErrorTooShortText=" + this.videoTemplateErrorTooShortText + ", videoTemplateErrorTooLargeText=" + this.videoTemplateErrorTooLargeText + ", videoTemplateErrorTypeCantSupportText=" + this.videoTemplateErrorTypeCantSupportText + ", videoTemplateCancelPopupTilte=" + this.videoTemplateCancelPopupTilte + ", videoTemplateCancelPopupText=" + this.videoTemplateCancelPopupText + ", videoTemplateCancelPopupExitButtonText=" + this.videoTemplateCancelPopupExitButtonText + ", videoTemplateCancelPopupContinueButtonText=" + this.videoTemplateCancelPopupContinueButtonText + ", videoTemplateBindedText=" + this.videoTemplateBindedText + ", videoTemplateGoToBindText=" + this.videoTemplateGoToBindText + ", videoTemplateContentCheckMaxCount=" + this.videoTemplateContentCheckMaxCount + ", videoTemplateNextButtonText=" + this.videoTemplateNextButtonText + ", videoTemplateHaveEnteredText=" + this.videoTemplateHaveEnteredText + ", videoTemplateHaveEnteredHowToGetText=" + this.videoTemplateHaveEnteredHowToGetText + ", videoTemplateDownloadingText=" + this.videoTemplateDownloadingText + ", videoMaterialInstallingText=" + this.videoMaterialInstallingText + ", videoMaterialInstallationFailedText=" + this.videoMaterialInstallationFailedText + ", videoTemplateBindedHowToGetText=" + this.videoTemplateBindedHowToGetText + ", videoTemplateHaveOpenedText=" + this.videoTemplateHaveOpenedText + ")";
    }
}
