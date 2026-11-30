package com.disney.wdpro.ma.orion.cms.dynamicdata;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\n\u00ad\u0001®\u0001¯\u0001°\u0001±\u0001B\u0087\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010 \u001a\u0004\u0018\u00010!\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010&\u001a\u0004\u0018\u00010'\u0012\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020*\u0018\u00010)\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010-\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u000200\u0018\u00010)\u0012\b\u00101\u001a\u0004\u0018\u00010\u0003\u0012\b\u00102\u001a\u0004\u0018\u00010\u0003\u0012\b\u00103\u001a\u0004\u0018\u00010\u0003\u0012\b\u00104\u001a\u0004\u0018\u00010\u0003\u0012\b\u00105\u001a\u0004\u0018\u00010\u0003\u0012\b\u00106\u001a\u0004\u0018\u00010\u0003\u0012\b\u00107\u001a\u0004\u0018\u00010\u0003\u0012\b\u00108\u001a\u0004\u0018\u00010\u0003\u0012\b\u00109\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b:\u0010;J\b\u0010r\u001a\u00020sH\u0016J\u000b\u0010t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010|\u001a\u00020\u0003HÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010!HÆ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0095\u0001\u001a\u0004\u0018\u00010'HÆ\u0003J\u0018\u0010\u0096\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020*\u0018\u00010)HÆ\u0003J\f\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0018\u0010\u009b\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u000200\u0018\u00010)HÆ\u0003J\f\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010 \u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¡\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¢\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010£\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¤\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jì\u0004\u0010¥\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\u0016\b\u0002\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020*\u0018\u00010)2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u000200\u0018\u00010)2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0017\u0010¦\u0001\u001a\u00030§\u00012\n\u0010¨\u0001\u001a\u0005\u0018\u00010©\u0001HÖ\u0003J\u000b\u0010ª\u0001\u001a\u00030«\u0001HÖ\u0001J\n\u0010¬\u0001\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010=R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010=R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010=R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010=R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010=R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010=R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010=R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010=R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u0010=R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010=R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010=R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010=R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010=R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010=R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u0010=R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u0010=R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bP\u0010=R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010=R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bR\u0010=R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u0010=R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u0010=R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bU\u0010=R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bV\u0010=R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bW\u0010=R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bX\u0010=R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bY\u0010=R\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010=R\u0013\u0010#\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b]\u0010=R\u0013\u0010$\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b^\u0010=R\u0013\u0010%\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b_\u0010=R\u0013\u0010&\u001a\u0004\u0018\u00010'¢\u0006\b\n\u0000\u001a\u0004\b`\u0010aR\u001f\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020*\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\bb\u0010cR\u0013\u0010+\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bd\u0010=R\u0013\u0010,\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\be\u0010=R\u0013\u0010-\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bf\u0010=R\u0013\u0010.\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bg\u0010=R\u001f\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u000200\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\bh\u0010cR\u0013\u00101\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bi\u0010=R\u0013\u00102\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bj\u0010=R\u0013\u00103\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bk\u0010=R\u0013\u00104\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bl\u0010=R\u0013\u00105\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bm\u0010=R\u0013\u00106\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bn\u0010=R\u0013\u00107\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bo\u0010=R\u0013\u00108\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bp\u0010=R\u0013\u00109\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bq\u0010=¨\u0006²\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "pageTitle", "", "pageTitleAccessibility", "loaderText", "loaderTextAccessibility", "selectAllMessage", "selectAllAccessibility", "productDescription", "productDescriptionAccessibility", "selectedPartyTitle", "selectedPartyTitleAccessibility", "nonSelectedPartyTitle", "nonSelectedPartyTitleAccessibility", "emptySelectedPartyTitle", "emptySelectedPartyTitleAccessibility", "continueCTA", "continueCTAAccessibility", "unableToDisplayImg", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$UnableToDisplayAsset;", "unableToDisplayMessage", "unableToDisplayMessageAccessibility", "userIsUnderAgeTitle", "userIsUnderAgeTitleAccessibility", "userIsUnderAgeMessage", "userIsUnderAgeMessageAccessibility", "userIsWrongCountryTitle", "userIsWrongCountryTitleAccessibility", "userIsWrongCountryMessage", "userIsWrongCountryMessageAccessibility", "selectGuestAccessibility", "errorBanners", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$ErrorBanners;", "guestAddedAccessibilityAnnouncement", "guestRemovedAccessibilityAnnouncement", "addGuestCTA", "addGuestCTAAccessibility", "emptyPartySection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$EmptyPartySection;", "admissionTypes", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$AdmissionType;", "ineligibleGuestSectionTitle", "ineligibleGuestSectionTitleAccessibility", "ineligibleGuestSectionDescription", "ineligibleGuestSectionDescriptionAccessibility", "ineligibleReasons", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$IneligibleReason;", "heightRequirementAccessibility", "genieProductText", "genieProductTextAccessibility", "purchaseGenieCtaTitle", "purchaseGenieCtaTitleAccessibility", "needsGeniePlusDescription", "needsGeniePlusDescriptionAccessibility", "needsGeniePlusSectionTitle", "needsGeniePlusSectionTitleAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$UnableToDisplayAsset;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$ErrorBanners;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$EmptyPartySection;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPageTitle", "()Ljava/lang/String;", "getPageTitleAccessibility", "getLoaderText", "getLoaderTextAccessibility", "getSelectAllMessage", "getSelectAllAccessibility", "getProductDescription", "getProductDescriptionAccessibility", "getSelectedPartyTitle", "getSelectedPartyTitleAccessibility", "getNonSelectedPartyTitle", "getNonSelectedPartyTitleAccessibility", "getEmptySelectedPartyTitle", "getEmptySelectedPartyTitleAccessibility", "getContinueCTA", "getContinueCTAAccessibility", "getUnableToDisplayImg", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$UnableToDisplayAsset;", "getUnableToDisplayMessage", "getUnableToDisplayMessageAccessibility", "getUserIsUnderAgeTitle", "getUserIsUnderAgeTitleAccessibility", "getUserIsUnderAgeMessage", "getUserIsUnderAgeMessageAccessibility", "getUserIsWrongCountryTitle", "getUserIsWrongCountryTitleAccessibility", "getUserIsWrongCountryMessage", "getUserIsWrongCountryMessageAccessibility", "getSelectGuestAccessibility", "getErrorBanners", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$ErrorBanners;", "getGuestAddedAccessibilityAnnouncement", "getGuestRemovedAccessibilityAnnouncement", "getAddGuestCTA", "getAddGuestCTAAccessibility", "getEmptyPartySection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$EmptyPartySection;", "getAdmissionTypes", "()Ljava/util/Map;", "getIneligibleGuestSectionTitle", "getIneligibleGuestSectionTitleAccessibility", "getIneligibleGuestSectionDescription", "getIneligibleGuestSectionDescriptionAccessibility", "getIneligibleReasons", "getHeightRequirementAccessibility", "getGenieProductText", "getGenieProductTextAccessibility", "getPurchaseGenieCtaTitle", "getPurchaseGenieCtaTitleAccessibility", "getNeedsGeniePlusDescription", "getNeedsGeniePlusDescriptionAccessibility", "getNeedsGeniePlusSectionTitle", "getNeedsGeniePlusSectionTitleAccessibility", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "copy", "equals", "", "other", "", "hashCode", "", "toString", "UnableToDisplayAsset", "ErrorBanners", "EmptyPartySection", "AdmissionType", "IneligibleReason", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PartySelection implements MagicAccessDocumentValidation {

    @Nullable
    private final String addGuestCTA;

    @Nullable
    private final String addGuestCTAAccessibility;

    @Nullable
    private final Map<String, AdmissionType> admissionTypes;

    @Nullable
    private final String continueCTA;

    @Nullable
    private final String continueCTAAccessibility;

    @Nullable
    private final EmptyPartySection emptyPartySection;

    @Nullable
    private final String emptySelectedPartyTitle;

    @Nullable
    private final String emptySelectedPartyTitleAccessibility;

    @Nullable
    private final ErrorBanners errorBanners;

    @Nullable
    private final String genieProductText;

    @Nullable
    private final String genieProductTextAccessibility;

    @Nullable
    private final String guestAddedAccessibilityAnnouncement;

    @Nullable
    private final String guestRemovedAccessibilityAnnouncement;

    @Nullable
    private final String heightRequirementAccessibility;

    @Nullable
    private final String ineligibleGuestSectionDescription;

    @Nullable
    private final String ineligibleGuestSectionDescriptionAccessibility;

    @Nullable
    private final String ineligibleGuestSectionTitle;

    @Nullable
    private final String ineligibleGuestSectionTitleAccessibility;

    @Nullable
    private final Map<String, IneligibleReason> ineligibleReasons;

    @Nullable
    private final String loaderText;

    @Nullable
    private final String loaderTextAccessibility;

    @Nullable
    private final String needsGeniePlusDescription;

    @Nullable
    private final String needsGeniePlusDescriptionAccessibility;

    @Nullable
    private final String needsGeniePlusSectionTitle;

    @Nullable
    private final String needsGeniePlusSectionTitleAccessibility;

    @Nullable
    private final String nonSelectedPartyTitle;

    @Nullable
    private final String nonSelectedPartyTitleAccessibility;

    @Nullable
    private final String pageTitle;

    @Nullable
    private final String pageTitleAccessibility;

    @Nullable
    private final String productDescription;

    @Nullable
    private final String productDescriptionAccessibility;

    @Nullable
    private final String purchaseGenieCtaTitle;

    @Nullable
    private final String purchaseGenieCtaTitleAccessibility;

    @Nullable
    private final String selectAllAccessibility;

    @Nullable
    private final String selectAllMessage;

    @Nullable
    private final String selectGuestAccessibility;

    @NotNull
    private final String selectedPartyTitle;

    @Nullable
    private final String selectedPartyTitleAccessibility;

    @Nullable
    private final UnableToDisplayAsset unableToDisplayImg;

    @Nullable
    private final String unableToDisplayMessage;

    @Nullable
    private final String unableToDisplayMessageAccessibility;

    @Nullable
    private final String userIsUnderAgeMessage;

    @Nullable
    private final String userIsUnderAgeMessageAccessibility;

    @Nullable
    private final String userIsUnderAgeTitle;

    @Nullable
    private final String userIsUnderAgeTitleAccessibility;

    @Nullable
    private final String userIsWrongCountryMessage;

    @Nullable
    private final String userIsWrongCountryMessageAccessibility;

    @Nullable
    private final String userIsWrongCountryTitle;

    @Nullable
    private final String userIsWrongCountryTitleAccessibility;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$AdmissionType;", "", "message", "", "assetId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getAssetId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AdmissionType {

        @Nullable
        private final String assetId;

        @Nullable
        private final String message;

        public AdmissionType(@Nullable String str, @Nullable String str2) {
            this.message = str;
            this.assetId = str2;
        }

        public static /* synthetic */ AdmissionType copy$default(AdmissionType admissionType, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = admissionType.message;
            }
            if ((i & 2) != 0) {
                str2 = admissionType.assetId;
            }
            return admissionType.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @NotNull
        public final AdmissionType copy(@Nullable String message, @Nullable String assetId) {
            return new AdmissionType(message, assetId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdmissionType)) {
                return false;
            }
            AdmissionType admissionType = (AdmissionType) other;
            return Intrinsics.areEqual(this.message, admissionType.message) && Intrinsics.areEqual(this.assetId, admissionType.assetId);
        }

        @Nullable
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            String str = this.message;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.assetId;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AdmissionType(message=" + this.message + ", assetId=" + this.assetId + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$EmptyPartySection;", "", "body", "", "", "title", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getBody", "()Ljava/util/List;", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EmptyPartySection {

        @Nullable
        private final List<String> body;

        @Nullable
        private final String title;

        public EmptyPartySection(@Nullable List<String> list, @Nullable String str) {
            this.body = list;
            this.title = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EmptyPartySection copy$default(EmptyPartySection emptyPartySection, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = emptyPartySection.body;
            }
            if ((i & 2) != 0) {
                str = emptyPartySection.title;
            }
            return emptyPartySection.copy(list, str);
        }

        @Nullable
        public final List<String> component1() {
            return this.body;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final EmptyPartySection copy(@Nullable List<String> body, @Nullable String title) {
            return new EmptyPartySection(body, title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmptyPartySection)) {
                return false;
            }
            EmptyPartySection emptyPartySection = (EmptyPartySection) other;
            return Intrinsics.areEqual(this.body, emptyPartySection.body) && Intrinsics.areEqual(this.title, emptyPartySection.title);
        }

        @Nullable
        public final List<String> getBody() {
            return this.body;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            List<String> list = this.body;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.title;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EmptyPartySection(body=" + this.body + ", title=" + this.title + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$ErrorBanners;", "", "maxPartySelectedMessage", "", "eligibilityFailureTitle", "eligibilityFailureMessage", "unableToDisplayTitle", "unableToDisplayMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMaxPartySelectedMessage", "()Ljava/lang/String;", "getEligibilityFailureTitle", "getEligibilityFailureMessage", "getUnableToDisplayTitle", "getUnableToDisplayMessage", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ErrorBanners {

        @Nullable
        private final String eligibilityFailureMessage;

        @Nullable
        private final String eligibilityFailureTitle;

        @Nullable
        private final String maxPartySelectedMessage;

        @Nullable
        private final String unableToDisplayMessage;

        @Nullable
        private final String unableToDisplayTitle;

        public ErrorBanners(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.maxPartySelectedMessage = str;
            this.eligibilityFailureTitle = str2;
            this.eligibilityFailureMessage = str3;
            this.unableToDisplayTitle = str4;
            this.unableToDisplayMessage = str5;
        }

        public static /* synthetic */ ErrorBanners copy$default(ErrorBanners errorBanners, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = errorBanners.maxPartySelectedMessage;
            }
            if ((i & 2) != 0) {
                str2 = errorBanners.eligibilityFailureTitle;
            }
            if ((i & 4) != 0) {
                str3 = errorBanners.eligibilityFailureMessage;
            }
            if ((i & 8) != 0) {
                str4 = errorBanners.unableToDisplayTitle;
            }
            if ((i & 16) != 0) {
                str5 = errorBanners.unableToDisplayMessage;
            }
            String str6 = str5;
            String str7 = str3;
            return errorBanners.copy(str, str2, str7, str4, str6);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMaxPartySelectedMessage() {
            return this.maxPartySelectedMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEligibilityFailureTitle() {
            return this.eligibilityFailureTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getEligibilityFailureMessage() {
            return this.eligibilityFailureMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getUnableToDisplayTitle() {
            return this.unableToDisplayTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getUnableToDisplayMessage() {
            return this.unableToDisplayMessage;
        }

        @NotNull
        public final ErrorBanners copy(@Nullable String maxPartySelectedMessage, @Nullable String eligibilityFailureTitle, @Nullable String eligibilityFailureMessage, @Nullable String unableToDisplayTitle, @Nullable String unableToDisplayMessage) {
            return new ErrorBanners(maxPartySelectedMessage, eligibilityFailureTitle, eligibilityFailureMessage, unableToDisplayTitle, unableToDisplayMessage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorBanners)) {
                return false;
            }
            ErrorBanners errorBanners = (ErrorBanners) other;
            return Intrinsics.areEqual(this.maxPartySelectedMessage, errorBanners.maxPartySelectedMessage) && Intrinsics.areEqual(this.eligibilityFailureTitle, errorBanners.eligibilityFailureTitle) && Intrinsics.areEqual(this.eligibilityFailureMessage, errorBanners.eligibilityFailureMessage) && Intrinsics.areEqual(this.unableToDisplayTitle, errorBanners.unableToDisplayTitle) && Intrinsics.areEqual(this.unableToDisplayMessage, errorBanners.unableToDisplayMessage);
        }

        @Nullable
        public final String getEligibilityFailureMessage() {
            return this.eligibilityFailureMessage;
        }

        @Nullable
        public final String getEligibilityFailureTitle() {
            return this.eligibilityFailureTitle;
        }

        @Nullable
        public final String getMaxPartySelectedMessage() {
            return this.maxPartySelectedMessage;
        }

        @Nullable
        public final String getUnableToDisplayMessage() {
            return this.unableToDisplayMessage;
        }

        @Nullable
        public final String getUnableToDisplayTitle() {
            return this.unableToDisplayTitle;
        }

        public int hashCode() {
            String str = this.maxPartySelectedMessage;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.eligibilityFailureTitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.eligibilityFailureMessage;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.unableToDisplayTitle;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.unableToDisplayMessage;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ErrorBanners(maxPartySelectedMessage=" + this.maxPartySelectedMessage + ", eligibilityFailureTitle=" + this.eligibilityFailureTitle + ", eligibilityFailureMessage=" + this.eligibilityFailureMessage + ", unableToDisplayTitle=" + this.unableToDisplayTitle + ", unableToDisplayMessage=" + this.unableToDisplayMessage + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$IneligibleReason;", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "descriptionAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getDescriptionAccessibility", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class IneligibleReason {

        @Nullable
        private final String description;

        @Nullable
        private final String descriptionAccessibility;

        public IneligibleReason(@Nullable String str, @Nullable String str2) {
            this.description = str;
            this.descriptionAccessibility = str2;
        }

        public static /* synthetic */ IneligibleReason copy$default(IneligibleReason ineligibleReason, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = ineligibleReason.description;
            }
            if ((i & 2) != 0) {
                str2 = ineligibleReason.descriptionAccessibility;
            }
            return ineligibleReason.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        @NotNull
        public final IneligibleReason copy(@Nullable String description, @Nullable String descriptionAccessibility) {
            return new IneligibleReason(description, descriptionAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IneligibleReason)) {
                return false;
            }
            IneligibleReason ineligibleReason = (IneligibleReason) other;
            return Intrinsics.areEqual(this.description, ineligibleReason.description) && Intrinsics.areEqual(this.descriptionAccessibility, ineligibleReason.descriptionAccessibility);
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        public int hashCode() {
            String str = this.description;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.descriptionAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "IneligibleReason(description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$UnableToDisplayAsset;", "", "assetId", "", "accessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getAccessibility", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UnableToDisplayAsset {

        @Nullable
        private final String accessibility;

        @Nullable
        private final String assetId;

        public UnableToDisplayAsset(@Nullable String str, @Nullable String str2) {
            this.assetId = str;
            this.accessibility = str2;
        }

        public static /* synthetic */ UnableToDisplayAsset copy$default(UnableToDisplayAsset unableToDisplayAsset, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = unableToDisplayAsset.assetId;
            }
            if ((i & 2) != 0) {
                str2 = unableToDisplayAsset.accessibility;
            }
            return unableToDisplayAsset.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final UnableToDisplayAsset copy(@Nullable String assetId, @Nullable String accessibility) {
            return new UnableToDisplayAsset(assetId, accessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UnableToDisplayAsset)) {
                return false;
            }
            UnableToDisplayAsset unableToDisplayAsset = (UnableToDisplayAsset) other;
            return Intrinsics.areEqual(this.assetId, unableToDisplayAsset.assetId) && Intrinsics.areEqual(this.accessibility, unableToDisplayAsset.accessibility);
        }

        @Nullable
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        public final String getAssetId() {
            return this.assetId;
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.accessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "UnableToDisplayAsset(assetId=" + this.assetId + ", accessibility=" + this.accessibility + ")";
        }
    }

    public PartySelection(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @NotNull String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable UnableToDisplayAsset unableToDisplayAsset, @Nullable String str17, @Nullable String str18, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable String str22, @Nullable String str23, @Nullable String str24, @Nullable String str25, @Nullable String str26, @Nullable String str27, @Nullable ErrorBanners errorBanners, @Nullable String str28, @Nullable String str29, @Nullable String str30, @Nullable String str31, @Nullable EmptyPartySection emptyPartySection, @Nullable Map<String, AdmissionType> map, @Nullable String str32, @Nullable String str33, @Nullable String str34, @Nullable String str35, @Nullable Map<String, IneligibleReason> map2, @Nullable String str36, @Nullable String str37, @Nullable String str38, @Nullable String str39, @Nullable String str40, @Nullable String str41, @Nullable String str42, @Nullable String str43, @Nullable String str44) {
        Intrinsics.checkNotNullParameter(str9, "selectedPartyTitle");
        this.pageTitle = str;
        this.pageTitleAccessibility = str2;
        this.loaderText = str3;
        this.loaderTextAccessibility = str4;
        this.selectAllMessage = str5;
        this.selectAllAccessibility = str6;
        this.productDescription = str7;
        this.productDescriptionAccessibility = str8;
        this.selectedPartyTitle = str9;
        this.selectedPartyTitleAccessibility = str10;
        this.nonSelectedPartyTitle = str11;
        this.nonSelectedPartyTitleAccessibility = str12;
        this.emptySelectedPartyTitle = str13;
        this.emptySelectedPartyTitleAccessibility = str14;
        this.continueCTA = str15;
        this.continueCTAAccessibility = str16;
        this.unableToDisplayImg = unableToDisplayAsset;
        this.unableToDisplayMessage = str17;
        this.unableToDisplayMessageAccessibility = str18;
        this.userIsUnderAgeTitle = str19;
        this.userIsUnderAgeTitleAccessibility = str20;
        this.userIsUnderAgeMessage = str21;
        this.userIsUnderAgeMessageAccessibility = str22;
        this.userIsWrongCountryTitle = str23;
        this.userIsWrongCountryTitleAccessibility = str24;
        this.userIsWrongCountryMessage = str25;
        this.userIsWrongCountryMessageAccessibility = str26;
        this.selectGuestAccessibility = str27;
        this.errorBanners = errorBanners;
        this.guestAddedAccessibilityAnnouncement = str28;
        this.guestRemovedAccessibilityAnnouncement = str29;
        this.addGuestCTA = str30;
        this.addGuestCTAAccessibility = str31;
        this.emptyPartySection = emptyPartySection;
        this.admissionTypes = map;
        this.ineligibleGuestSectionTitle = str32;
        this.ineligibleGuestSectionTitleAccessibility = str33;
        this.ineligibleGuestSectionDescription = str34;
        this.ineligibleGuestSectionDescriptionAccessibility = str35;
        this.ineligibleReasons = map2;
        this.heightRequirementAccessibility = str36;
        this.genieProductText = str37;
        this.genieProductTextAccessibility = str38;
        this.purchaseGenieCtaTitle = str39;
        this.purchaseGenieCtaTitleAccessibility = str40;
        this.needsGeniePlusDescription = str41;
        this.needsGeniePlusDescriptionAccessibility = str42;
        this.needsGeniePlusSectionTitle = str43;
        this.needsGeniePlusSectionTitleAccessibility = str44;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSelectedPartyTitleAccessibility() {
        return this.selectedPartyTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getNonSelectedPartyTitle() {
        return this.nonSelectedPartyTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getNonSelectedPartyTitleAccessibility() {
        return this.nonSelectedPartyTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getEmptySelectedPartyTitle() {
        return this.emptySelectedPartyTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getEmptySelectedPartyTitleAccessibility() {
        return this.emptySelectedPartyTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final UnableToDisplayAsset getUnableToDisplayImg() {
        return this.unableToDisplayImg;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getUnableToDisplayMessage() {
        return this.unableToDisplayMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getUnableToDisplayMessageAccessibility() {
        return this.unableToDisplayMessageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getUserIsUnderAgeTitle() {
        return this.userIsUnderAgeTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getUserIsUnderAgeTitleAccessibility() {
        return this.userIsUnderAgeTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getUserIsUnderAgeMessage() {
        return this.userIsUnderAgeMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getUserIsUnderAgeMessageAccessibility() {
        return this.userIsUnderAgeMessageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getUserIsWrongCountryTitle() {
        return this.userIsWrongCountryTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getUserIsWrongCountryTitleAccessibility() {
        return this.userIsWrongCountryTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getUserIsWrongCountryMessage() {
        return this.userIsWrongCountryMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getUserIsWrongCountryMessageAccessibility() {
        return this.userIsWrongCountryMessageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLoaderText() {
        return this.loaderText;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @Nullable
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @Nullable
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getAddGuestCTA() {
        return this.addGuestCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getAddGuestCTAAccessibility() {
        return this.addGuestCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component34, reason: from getter */
    public final EmptyPartySection getEmptyPartySection() {
        return this.emptyPartySection;
    }

    @Nullable
    public final Map<String, AdmissionType> component35() {
        return this.admissionTypes;
    }

    @Nullable
    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getIneligibleGuestSectionTitle() {
        return this.ineligibleGuestSectionTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getIneligibleGuestSectionTitleAccessibility() {
        return this.ineligibleGuestSectionTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getIneligibleGuestSectionDescription() {
        return this.ineligibleGuestSectionDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component39, reason: from getter */
    public final String getIneligibleGuestSectionDescriptionAccessibility() {
        return this.ineligibleGuestSectionDescriptionAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLoaderTextAccessibility() {
        return this.loaderTextAccessibility;
    }

    @Nullable
    public final Map<String, IneligibleReason> component40() {
        return this.ineligibleReasons;
    }

    @Nullable
    /* JADX INFO: renamed from: component41, reason: from getter */
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component42, reason: from getter */
    public final String getGenieProductText() {
        return this.genieProductText;
    }

    @Nullable
    /* JADX INFO: renamed from: component43, reason: from getter */
    public final String getGenieProductTextAccessibility() {
        return this.genieProductTextAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component44, reason: from getter */
    public final String getPurchaseGenieCtaTitle() {
        return this.purchaseGenieCtaTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component45, reason: from getter */
    public final String getPurchaseGenieCtaTitleAccessibility() {
        return this.purchaseGenieCtaTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component46, reason: from getter */
    public final String getNeedsGeniePlusDescription() {
        return this.needsGeniePlusDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component47, reason: from getter */
    public final String getNeedsGeniePlusDescriptionAccessibility() {
        return this.needsGeniePlusDescriptionAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component48, reason: from getter */
    public final String getNeedsGeniePlusSectionTitle() {
        return this.needsGeniePlusSectionTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component49, reason: from getter */
    public final String getNeedsGeniePlusSectionTitleAccessibility() {
        return this.needsGeniePlusSectionTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSelectAllMessage() {
        return this.selectAllMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSelectAllAccessibility() {
        return this.selectAllAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProductDescription() {
        return this.productDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getProductDescriptionAccessibility() {
        return this.productDescriptionAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    @NotNull
    public final PartySelection copy(@Nullable String pageTitle, @Nullable String pageTitleAccessibility, @Nullable String loaderText, @Nullable String loaderTextAccessibility, @Nullable String selectAllMessage, @Nullable String selectAllAccessibility, @Nullable String productDescription, @Nullable String productDescriptionAccessibility, @NotNull String selectedPartyTitle, @Nullable String selectedPartyTitleAccessibility, @Nullable String nonSelectedPartyTitle, @Nullable String nonSelectedPartyTitleAccessibility, @Nullable String emptySelectedPartyTitle, @Nullable String emptySelectedPartyTitleAccessibility, @Nullable String continueCTA, @Nullable String continueCTAAccessibility, @Nullable UnableToDisplayAsset unableToDisplayImg, @Nullable String unableToDisplayMessage, @Nullable String unableToDisplayMessageAccessibility, @Nullable String userIsUnderAgeTitle, @Nullable String userIsUnderAgeTitleAccessibility, @Nullable String userIsUnderAgeMessage, @Nullable String userIsUnderAgeMessageAccessibility, @Nullable String userIsWrongCountryTitle, @Nullable String userIsWrongCountryTitleAccessibility, @Nullable String userIsWrongCountryMessage, @Nullable String userIsWrongCountryMessageAccessibility, @Nullable String selectGuestAccessibility, @Nullable ErrorBanners errorBanners, @Nullable String guestAddedAccessibilityAnnouncement, @Nullable String guestRemovedAccessibilityAnnouncement, @Nullable String addGuestCTA, @Nullable String addGuestCTAAccessibility, @Nullable EmptyPartySection emptyPartySection, @Nullable Map<String, AdmissionType> admissionTypes, @Nullable String ineligibleGuestSectionTitle, @Nullable String ineligibleGuestSectionTitleAccessibility, @Nullable String ineligibleGuestSectionDescription, @Nullable String ineligibleGuestSectionDescriptionAccessibility, @Nullable Map<String, IneligibleReason> ineligibleReasons, @Nullable String heightRequirementAccessibility, @Nullable String genieProductText, @Nullable String genieProductTextAccessibility, @Nullable String purchaseGenieCtaTitle, @Nullable String purchaseGenieCtaTitleAccessibility, @Nullable String needsGeniePlusDescription, @Nullable String needsGeniePlusDescriptionAccessibility, @Nullable String needsGeniePlusSectionTitle, @Nullable String needsGeniePlusSectionTitleAccessibility) {
        Intrinsics.checkNotNullParameter(selectedPartyTitle, "selectedPartyTitle");
        return new PartySelection(pageTitle, pageTitleAccessibility, loaderText, loaderTextAccessibility, selectAllMessage, selectAllAccessibility, productDescription, productDescriptionAccessibility, selectedPartyTitle, selectedPartyTitleAccessibility, nonSelectedPartyTitle, nonSelectedPartyTitleAccessibility, emptySelectedPartyTitle, emptySelectedPartyTitleAccessibility, continueCTA, continueCTAAccessibility, unableToDisplayImg, unableToDisplayMessage, unableToDisplayMessageAccessibility, userIsUnderAgeTitle, userIsUnderAgeTitleAccessibility, userIsUnderAgeMessage, userIsUnderAgeMessageAccessibility, userIsWrongCountryTitle, userIsWrongCountryTitleAccessibility, userIsWrongCountryMessage, userIsWrongCountryMessageAccessibility, selectGuestAccessibility, errorBanners, guestAddedAccessibilityAnnouncement, guestRemovedAccessibilityAnnouncement, addGuestCTA, addGuestCTAAccessibility, emptyPartySection, admissionTypes, ineligibleGuestSectionTitle, ineligibleGuestSectionTitleAccessibility, ineligibleGuestSectionDescription, ineligibleGuestSectionDescriptionAccessibility, ineligibleReasons, heightRequirementAccessibility, genieProductText, genieProductTextAccessibility, purchaseGenieCtaTitle, purchaseGenieCtaTitleAccessibility, needsGeniePlusDescription, needsGeniePlusDescriptionAccessibility, needsGeniePlusSectionTitle, needsGeniePlusSectionTitleAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartySelection)) {
            return false;
        }
        PartySelection partySelection = (PartySelection) other;
        return Intrinsics.areEqual(this.pageTitle, partySelection.pageTitle) && Intrinsics.areEqual(this.pageTitleAccessibility, partySelection.pageTitleAccessibility) && Intrinsics.areEqual(this.loaderText, partySelection.loaderText) && Intrinsics.areEqual(this.loaderTextAccessibility, partySelection.loaderTextAccessibility) && Intrinsics.areEqual(this.selectAllMessage, partySelection.selectAllMessage) && Intrinsics.areEqual(this.selectAllAccessibility, partySelection.selectAllAccessibility) && Intrinsics.areEqual(this.productDescription, partySelection.productDescription) && Intrinsics.areEqual(this.productDescriptionAccessibility, partySelection.productDescriptionAccessibility) && Intrinsics.areEqual(this.selectedPartyTitle, partySelection.selectedPartyTitle) && Intrinsics.areEqual(this.selectedPartyTitleAccessibility, partySelection.selectedPartyTitleAccessibility) && Intrinsics.areEqual(this.nonSelectedPartyTitle, partySelection.nonSelectedPartyTitle) && Intrinsics.areEqual(this.nonSelectedPartyTitleAccessibility, partySelection.nonSelectedPartyTitleAccessibility) && Intrinsics.areEqual(this.emptySelectedPartyTitle, partySelection.emptySelectedPartyTitle) && Intrinsics.areEqual(this.emptySelectedPartyTitleAccessibility, partySelection.emptySelectedPartyTitleAccessibility) && Intrinsics.areEqual(this.continueCTA, partySelection.continueCTA) && Intrinsics.areEqual(this.continueCTAAccessibility, partySelection.continueCTAAccessibility) && Intrinsics.areEqual(this.unableToDisplayImg, partySelection.unableToDisplayImg) && Intrinsics.areEqual(this.unableToDisplayMessage, partySelection.unableToDisplayMessage) && Intrinsics.areEqual(this.unableToDisplayMessageAccessibility, partySelection.unableToDisplayMessageAccessibility) && Intrinsics.areEqual(this.userIsUnderAgeTitle, partySelection.userIsUnderAgeTitle) && Intrinsics.areEqual(this.userIsUnderAgeTitleAccessibility, partySelection.userIsUnderAgeTitleAccessibility) && Intrinsics.areEqual(this.userIsUnderAgeMessage, partySelection.userIsUnderAgeMessage) && Intrinsics.areEqual(this.userIsUnderAgeMessageAccessibility, partySelection.userIsUnderAgeMessageAccessibility) && Intrinsics.areEqual(this.userIsWrongCountryTitle, partySelection.userIsWrongCountryTitle) && Intrinsics.areEqual(this.userIsWrongCountryTitleAccessibility, partySelection.userIsWrongCountryTitleAccessibility) && Intrinsics.areEqual(this.userIsWrongCountryMessage, partySelection.userIsWrongCountryMessage) && Intrinsics.areEqual(this.userIsWrongCountryMessageAccessibility, partySelection.userIsWrongCountryMessageAccessibility) && Intrinsics.areEqual(this.selectGuestAccessibility, partySelection.selectGuestAccessibility) && Intrinsics.areEqual(this.errorBanners, partySelection.errorBanners) && Intrinsics.areEqual(this.guestAddedAccessibilityAnnouncement, partySelection.guestAddedAccessibilityAnnouncement) && Intrinsics.areEqual(this.guestRemovedAccessibilityAnnouncement, partySelection.guestRemovedAccessibilityAnnouncement) && Intrinsics.areEqual(this.addGuestCTA, partySelection.addGuestCTA) && Intrinsics.areEqual(this.addGuestCTAAccessibility, partySelection.addGuestCTAAccessibility) && Intrinsics.areEqual(this.emptyPartySection, partySelection.emptyPartySection) && Intrinsics.areEqual(this.admissionTypes, partySelection.admissionTypes) && Intrinsics.areEqual(this.ineligibleGuestSectionTitle, partySelection.ineligibleGuestSectionTitle) && Intrinsics.areEqual(this.ineligibleGuestSectionTitleAccessibility, partySelection.ineligibleGuestSectionTitleAccessibility) && Intrinsics.areEqual(this.ineligibleGuestSectionDescription, partySelection.ineligibleGuestSectionDescription) && Intrinsics.areEqual(this.ineligibleGuestSectionDescriptionAccessibility, partySelection.ineligibleGuestSectionDescriptionAccessibility) && Intrinsics.areEqual(this.ineligibleReasons, partySelection.ineligibleReasons) && Intrinsics.areEqual(this.heightRequirementAccessibility, partySelection.heightRequirementAccessibility) && Intrinsics.areEqual(this.genieProductText, partySelection.genieProductText) && Intrinsics.areEqual(this.genieProductTextAccessibility, partySelection.genieProductTextAccessibility) && Intrinsics.areEqual(this.purchaseGenieCtaTitle, partySelection.purchaseGenieCtaTitle) && Intrinsics.areEqual(this.purchaseGenieCtaTitleAccessibility, partySelection.purchaseGenieCtaTitleAccessibility) && Intrinsics.areEqual(this.needsGeniePlusDescription, partySelection.needsGeniePlusDescription) && Intrinsics.areEqual(this.needsGeniePlusDescriptionAccessibility, partySelection.needsGeniePlusDescriptionAccessibility) && Intrinsics.areEqual(this.needsGeniePlusSectionTitle, partySelection.needsGeniePlusSectionTitle) && Intrinsics.areEqual(this.needsGeniePlusSectionTitleAccessibility, partySelection.needsGeniePlusSectionTitleAccessibility);
    }

    @Nullable
    public final String getAddGuestCTA() {
        return this.addGuestCTA;
    }

    @Nullable
    public final String getAddGuestCTAAccessibility() {
        return this.addGuestCTAAccessibility;
    }

    @Nullable
    public final Map<String, AdmissionType> getAdmissionTypes() {
        return this.admissionTypes;
    }

    @Nullable
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @Nullable
    public final EmptyPartySection getEmptyPartySection() {
        return this.emptyPartySection;
    }

    @Nullable
    public final String getEmptySelectedPartyTitle() {
        return this.emptySelectedPartyTitle;
    }

    @Nullable
    public final String getEmptySelectedPartyTitleAccessibility() {
        return this.emptySelectedPartyTitleAccessibility;
    }

    @Nullable
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    public final String getGenieProductText() {
        return this.genieProductText;
    }

    @Nullable
    public final String getGenieProductTextAccessibility() {
        return this.genieProductTextAccessibility;
    }

    @Nullable
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @Nullable
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @Nullable
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @Nullable
    public final String getIneligibleGuestSectionDescription() {
        return this.ineligibleGuestSectionDescription;
    }

    @Nullable
    public final String getIneligibleGuestSectionDescriptionAccessibility() {
        return this.ineligibleGuestSectionDescriptionAccessibility;
    }

    @Nullable
    public final String getIneligibleGuestSectionTitle() {
        return this.ineligibleGuestSectionTitle;
    }

    @Nullable
    public final String getIneligibleGuestSectionTitleAccessibility() {
        return this.ineligibleGuestSectionTitleAccessibility;
    }

    @Nullable
    public final Map<String, IneligibleReason> getIneligibleReasons() {
        return this.ineligibleReasons;
    }

    @Nullable
    public final String getLoaderText() {
        return this.loaderText;
    }

    @Nullable
    public final String getLoaderTextAccessibility() {
        return this.loaderTextAccessibility;
    }

    @Nullable
    public final String getNeedsGeniePlusDescription() {
        return this.needsGeniePlusDescription;
    }

    @Nullable
    public final String getNeedsGeniePlusDescriptionAccessibility() {
        return this.needsGeniePlusDescriptionAccessibility;
    }

    @Nullable
    public final String getNeedsGeniePlusSectionTitle() {
        return this.needsGeniePlusSectionTitle;
    }

    @Nullable
    public final String getNeedsGeniePlusSectionTitleAccessibility() {
        return this.needsGeniePlusSectionTitleAccessibility;
    }

    @Nullable
    public final String getNonSelectedPartyTitle() {
        return this.nonSelectedPartyTitle;
    }

    @Nullable
    public final String getNonSelectedPartyTitleAccessibility() {
        return this.nonSelectedPartyTitleAccessibility;
    }

    @Nullable
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    @Nullable
    public final String getProductDescription() {
        return this.productDescription;
    }

    @Nullable
    public final String getProductDescriptionAccessibility() {
        return this.productDescriptionAccessibility;
    }

    @Nullable
    public final String getPurchaseGenieCtaTitle() {
        return this.purchaseGenieCtaTitle;
    }

    @Nullable
    public final String getPurchaseGenieCtaTitleAccessibility() {
        return this.purchaseGenieCtaTitleAccessibility;
    }

    @Nullable
    public final String getSelectAllAccessibility() {
        return this.selectAllAccessibility;
    }

    @Nullable
    public final String getSelectAllMessage() {
        return this.selectAllMessage;
    }

    @Nullable
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    @NotNull
    public final String getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    @Nullable
    public final String getSelectedPartyTitleAccessibility() {
        return this.selectedPartyTitleAccessibility;
    }

    @Nullable
    public final UnableToDisplayAsset getUnableToDisplayImg() {
        return this.unableToDisplayImg;
    }

    @Nullable
    public final String getUnableToDisplayMessage() {
        return this.unableToDisplayMessage;
    }

    @Nullable
    public final String getUnableToDisplayMessageAccessibility() {
        return this.unableToDisplayMessageAccessibility;
    }

    @Nullable
    public final String getUserIsUnderAgeMessage() {
        return this.userIsUnderAgeMessage;
    }

    @Nullable
    public final String getUserIsUnderAgeMessageAccessibility() {
        return this.userIsUnderAgeMessageAccessibility;
    }

    @Nullable
    public final String getUserIsUnderAgeTitle() {
        return this.userIsUnderAgeTitle;
    }

    @Nullable
    public final String getUserIsUnderAgeTitleAccessibility() {
        return this.userIsUnderAgeTitleAccessibility;
    }

    @Nullable
    public final String getUserIsWrongCountryMessage() {
        return this.userIsWrongCountryMessage;
    }

    @Nullable
    public final String getUserIsWrongCountryMessageAccessibility() {
        return this.userIsWrongCountryMessageAccessibility;
    }

    @Nullable
    public final String getUserIsWrongCountryTitle() {
        return this.userIsWrongCountryTitle;
    }

    @Nullable
    public final String getUserIsWrongCountryTitleAccessibility() {
        return this.userIsWrongCountryTitleAccessibility;
    }

    public int hashCode() {
        String str = this.pageTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageTitleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.loaderText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.loaderTextAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.selectAllMessage;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.selectAllAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.productDescription;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.productDescriptionAccessibility;
        int iHashCode8 = (((iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.selectedPartyTitle.hashCode()) * 31;
        String str9 = this.selectedPartyTitleAccessibility;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.nonSelectedPartyTitle;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.nonSelectedPartyTitleAccessibility;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.emptySelectedPartyTitle;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.emptySelectedPartyTitleAccessibility;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.continueCTA;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.continueCTAAccessibility;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        UnableToDisplayAsset unableToDisplayAsset = this.unableToDisplayImg;
        int iHashCode16 = (iHashCode15 + (unableToDisplayAsset == null ? 0 : unableToDisplayAsset.hashCode())) * 31;
        String str16 = this.unableToDisplayMessage;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.unableToDisplayMessageAccessibility;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.userIsUnderAgeTitle;
        int iHashCode19 = (iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.userIsUnderAgeTitleAccessibility;
        int iHashCode20 = (iHashCode19 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.userIsUnderAgeMessage;
        int iHashCode21 = (iHashCode20 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.userIsUnderAgeMessageAccessibility;
        int iHashCode22 = (iHashCode21 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.userIsWrongCountryTitle;
        int iHashCode23 = (iHashCode22 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.userIsWrongCountryTitleAccessibility;
        int iHashCode24 = (iHashCode23 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.userIsWrongCountryMessage;
        int iHashCode25 = (iHashCode24 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.userIsWrongCountryMessageAccessibility;
        int iHashCode26 = (iHashCode25 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.selectGuestAccessibility;
        int iHashCode27 = (iHashCode26 + (str26 == null ? 0 : str26.hashCode())) * 31;
        ErrorBanners errorBanners = this.errorBanners;
        int iHashCode28 = (iHashCode27 + (errorBanners == null ? 0 : errorBanners.hashCode())) * 31;
        String str27 = this.guestAddedAccessibilityAnnouncement;
        int iHashCode29 = (iHashCode28 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.guestRemovedAccessibilityAnnouncement;
        int iHashCode30 = (iHashCode29 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.addGuestCTA;
        int iHashCode31 = (iHashCode30 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.addGuestCTAAccessibility;
        int iHashCode32 = (iHashCode31 + (str30 == null ? 0 : str30.hashCode())) * 31;
        EmptyPartySection emptyPartySection = this.emptyPartySection;
        int iHashCode33 = (iHashCode32 + (emptyPartySection == null ? 0 : emptyPartySection.hashCode())) * 31;
        Map<String, AdmissionType> map = this.admissionTypes;
        int iHashCode34 = (iHashCode33 + (map == null ? 0 : map.hashCode())) * 31;
        String str31 = this.ineligibleGuestSectionTitle;
        int iHashCode35 = (iHashCode34 + (str31 == null ? 0 : str31.hashCode())) * 31;
        String str32 = this.ineligibleGuestSectionTitleAccessibility;
        int iHashCode36 = (iHashCode35 + (str32 == null ? 0 : str32.hashCode())) * 31;
        String str33 = this.ineligibleGuestSectionDescription;
        int iHashCode37 = (iHashCode36 + (str33 == null ? 0 : str33.hashCode())) * 31;
        String str34 = this.ineligibleGuestSectionDescriptionAccessibility;
        int iHashCode38 = (iHashCode37 + (str34 == null ? 0 : str34.hashCode())) * 31;
        Map<String, IneligibleReason> map2 = this.ineligibleReasons;
        int iHashCode39 = (iHashCode38 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str35 = this.heightRequirementAccessibility;
        int iHashCode40 = (iHashCode39 + (str35 == null ? 0 : str35.hashCode())) * 31;
        String str36 = this.genieProductText;
        int iHashCode41 = (iHashCode40 + (str36 == null ? 0 : str36.hashCode())) * 31;
        String str37 = this.genieProductTextAccessibility;
        int iHashCode42 = (iHashCode41 + (str37 == null ? 0 : str37.hashCode())) * 31;
        String str38 = this.purchaseGenieCtaTitle;
        int iHashCode43 = (iHashCode42 + (str38 == null ? 0 : str38.hashCode())) * 31;
        String str39 = this.purchaseGenieCtaTitleAccessibility;
        int iHashCode44 = (iHashCode43 + (str39 == null ? 0 : str39.hashCode())) * 31;
        String str40 = this.needsGeniePlusDescription;
        int iHashCode45 = (iHashCode44 + (str40 == null ? 0 : str40.hashCode())) * 31;
        String str41 = this.needsGeniePlusDescriptionAccessibility;
        int iHashCode46 = (iHashCode45 + (str41 == null ? 0 : str41.hashCode())) * 31;
        String str42 = this.needsGeniePlusSectionTitle;
        int iHashCode47 = (iHashCode46 + (str42 == null ? 0 : str42.hashCode())) * 31;
        String str43 = this.needsGeniePlusSectionTitleAccessibility;
        return iHashCode47 + (str43 != null ? str43.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        String str = this.pageTitle;
        if (str == null || str.length() == 0) {
            return new MagicAccessDocumentValidation.ValidationResult.Failed("pageTitle");
        }
        String str2 = this.continueCTA;
        return (str2 == null || str2.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("continueCTA") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "PartySelection(pageTitle=" + this.pageTitle + ", pageTitleAccessibility=" + this.pageTitleAccessibility + ", loaderText=" + this.loaderText + ", loaderTextAccessibility=" + this.loaderTextAccessibility + ", selectAllMessage=" + this.selectAllMessage + ", selectAllAccessibility=" + this.selectAllAccessibility + ", productDescription=" + this.productDescription + ", productDescriptionAccessibility=" + this.productDescriptionAccessibility + ", selectedPartyTitle=" + this.selectedPartyTitle + ", selectedPartyTitleAccessibility=" + this.selectedPartyTitleAccessibility + ", nonSelectedPartyTitle=" + this.nonSelectedPartyTitle + ", nonSelectedPartyTitleAccessibility=" + this.nonSelectedPartyTitleAccessibility + ", emptySelectedPartyTitle=" + this.emptySelectedPartyTitle + ", emptySelectedPartyTitleAccessibility=" + this.emptySelectedPartyTitleAccessibility + ", continueCTA=" + this.continueCTA + ", continueCTAAccessibility=" + this.continueCTAAccessibility + ", unableToDisplayImg=" + this.unableToDisplayImg + ", unableToDisplayMessage=" + this.unableToDisplayMessage + ", unableToDisplayMessageAccessibility=" + this.unableToDisplayMessageAccessibility + ", userIsUnderAgeTitle=" + this.userIsUnderAgeTitle + ", userIsUnderAgeTitleAccessibility=" + this.userIsUnderAgeTitleAccessibility + ", userIsUnderAgeMessage=" + this.userIsUnderAgeMessage + ", userIsUnderAgeMessageAccessibility=" + this.userIsUnderAgeMessageAccessibility + ", userIsWrongCountryTitle=" + this.userIsWrongCountryTitle + ", userIsWrongCountryTitleAccessibility=" + this.userIsWrongCountryTitleAccessibility + ", userIsWrongCountryMessage=" + this.userIsWrongCountryMessage + ", userIsWrongCountryMessageAccessibility=" + this.userIsWrongCountryMessageAccessibility + ", selectGuestAccessibility=" + this.selectGuestAccessibility + ", errorBanners=" + this.errorBanners + ", guestAddedAccessibilityAnnouncement=" + this.guestAddedAccessibilityAnnouncement + ", guestRemovedAccessibilityAnnouncement=" + this.guestRemovedAccessibilityAnnouncement + ", addGuestCTA=" + this.addGuestCTA + ", addGuestCTAAccessibility=" + this.addGuestCTAAccessibility + ", emptyPartySection=" + this.emptyPartySection + ", admissionTypes=" + this.admissionTypes + ", ineligibleGuestSectionTitle=" + this.ineligibleGuestSectionTitle + ", ineligibleGuestSectionTitleAccessibility=" + this.ineligibleGuestSectionTitleAccessibility + ", ineligibleGuestSectionDescription=" + this.ineligibleGuestSectionDescription + ", ineligibleGuestSectionDescriptionAccessibility=" + this.ineligibleGuestSectionDescriptionAccessibility + ", ineligibleReasons=" + this.ineligibleReasons + ", heightRequirementAccessibility=" + this.heightRequirementAccessibility + ", genieProductText=" + this.genieProductText + ", genieProductTextAccessibility=" + this.genieProductTextAccessibility + ", purchaseGenieCtaTitle=" + this.purchaseGenieCtaTitle + ", purchaseGenieCtaTitleAccessibility=" + this.purchaseGenieCtaTitleAccessibility + ", needsGeniePlusDescription=" + this.needsGeniePlusDescription + ", needsGeniePlusDescriptionAccessibility=" + this.needsGeniePlusDescriptionAccessibility + ", needsGeniePlusSectionTitle=" + this.needsGeniePlusSectionTitle + ", needsGeniePlusSectionTitleAccessibility=" + this.needsGeniePlusSectionTitleAccessibility + ")";
    }
}
