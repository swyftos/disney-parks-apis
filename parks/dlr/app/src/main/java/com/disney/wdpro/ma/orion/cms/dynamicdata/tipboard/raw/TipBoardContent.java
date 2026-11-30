package com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.raw;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCmsTextWithIcon;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b>\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001:$²\u0001³\u0001´\u0001µ\u0001¶\u0001·\u0001¸\u0001¹\u0001º\u0001»\u0001¼\u0001½\u0001¾\u0001¿\u0001À\u0001Á\u0001Â\u0001Ã\u0001B«\u0004\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0016\u0012\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 \u0018\u00010\u0003\u0012\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 \u0018\u00010\u0003\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010*\u001a\u0004\u0018\u00010+\u0012\b\u0010,\u001a\u0004\u0018\u00010-\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010/\u001a\u0004\u0018\u00010\u0004\u0012\b\u00100\u001a\u0004\u0018\u000101\u0012\b\u00102\u001a\u0004\u0018\u000101\u0012\b\u00103\u001a\u0004\u0018\u000101\u0012\b\u00104\u001a\u0004\u0018\u000101\u0012$\u00105\u001a \u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u000106\u0018\u00010\u0003\u0018\u00010\u0003\u0012\b\u00107\u001a\u0004\u0018\u000108\u0012\b\u00109\u001a\u0004\u0018\u00010:\u0012\b\u0010;\u001a\u0004\u0018\u00010<\u0012\b\u0010=\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010>\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b?\u0010@J\b\u0010z\u001a\u00020{H\u0016J\u0017\u0010|\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J\u0017\u0010}\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J\u0017\u0010~\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\f\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u0018\u0010\u0092\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 \u0018\u00010\u0003HÆ\u0003J\u0018\u0010\u0093\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 \u0018\u00010\u0003HÆ\u0003J\f\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u009c\u0001\u001a\u0004\u0018\u00010+HÆ\u0003J\f\u0010\u009d\u0001\u001a\u0004\u0018\u00010-HÆ\u0003J\f\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010 \u0001\u001a\u0004\u0018\u000101HÆ\u0003J\f\u0010¡\u0001\u001a\u0004\u0018\u000101HÆ\u0003J\f\u0010¢\u0001\u001a\u0004\u0018\u000101HÆ\u0003J\f\u0010£\u0001\u001a\u0004\u0018\u000101HÆ\u0003J(\u0010¤\u0001\u001a \u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u000106\u0018\u00010\u0003\u0018\u00010\u0003HÆ\u0003J\f\u0010¥\u0001\u001a\u0004\u0018\u000108HÆ\u0003J\f\u0010¦\u0001\u001a\u0004\u0018\u00010:HÆ\u0003J\f\u0010§\u0001\u001a\u0004\u0018\u00010<HÆ\u0003J\f\u0010¨\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010©\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u008a\u0005\u0010ª\u0001\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00162\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 \u0018\u00010\u00032\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 \u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00100\u001a\u0004\u0018\u0001012\n\b\u0002\u00102\u001a\u0004\u0018\u0001012\n\b\u0002\u00103\u001a\u0004\u0018\u0001012\n\b\u0002\u00104\u001a\u0004\u0018\u0001012&\b\u0002\u00105\u001a \u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u000106\u0018\u00010\u0003\u0018\u00010\u00032\n\b\u0002\u00107\u001a\u0004\u0018\u0001082\n\b\u0002\u00109\u001a\u0004\u0018\u00010:2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010<2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0017\u0010«\u0001\u001a\u00030¬\u00012\n\u0010\u00ad\u0001\u001a\u0005\u0018\u00010®\u0001HÖ\u0003J\u000b\u0010¯\u0001\u001a\u00030°\u0001HÖ\u0001J\n\u0010±\u0001\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010BR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010BR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010FR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010FR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010FR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010FR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010FR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010FR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010FR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010FR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010FR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\bV\u0010SR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\bW\u0010SR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\bX\u0010SR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\bY\u0010SR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010SR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b[\u0010SR\u001f\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 \u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010BR\u001f\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 \u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b]\u0010BR\u0013\u0010\"\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b^\u0010FR\u0013\u0010#\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b_\u0010FR\u0013\u0010$\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b`\u0010FR\u0013\u0010%\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\ba\u0010FR\u0013\u0010&\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bb\u0010FR\u0013\u0010'\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bc\u0010FR\u0013\u0010(\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bd\u0010FR\u0013\u0010)\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\be\u0010FR\u0013\u0010*\u001a\u0004\u0018\u00010+¢\u0006\b\n\u0000\u001a\u0004\bf\u0010gR\u0013\u0010,\u001a\u0004\u0018\u00010-¢\u0006\b\n\u0000\u001a\u0004\bh\u0010iR\u0013\u0010.\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bj\u0010FR\u0013\u0010/\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bk\u0010FR\u0013\u00100\u001a\u0004\u0018\u000101¢\u0006\b\n\u0000\u001a\u0004\bl\u0010mR\u0013\u00102\u001a\u0004\u0018\u000101¢\u0006\b\n\u0000\u001a\u0004\bn\u0010mR\u0013\u00103\u001a\u0004\u0018\u000101¢\u0006\b\n\u0000\u001a\u0004\bo\u0010mR\u0013\u00104\u001a\u0004\u0018\u000101¢\u0006\b\n\u0000\u001a\u0004\bp\u0010mR/\u00105\u001a \u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u000106\u0018\u00010\u0003\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bq\u0010BR\u0013\u00107\u001a\u0004\u0018\u000108¢\u0006\b\n\u0000\u001a\u0004\br\u0010sR\u0013\u00109\u001a\u0004\u0018\u00010:¢\u0006\b\n\u0000\u001a\u0004\bt\u0010uR\u0013\u0010;\u001a\u0004\u0018\u00010<¢\u0006\b\n\u0000\u001a\u0004\bv\u0010wR\u0013\u0010=\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bx\u0010FR\u0013\u0010>\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\by\u0010F¨\u0006Ä\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "pullToRefreshStates", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$AccessibleCopy;", "locationStates", "entitlementOfferGroups", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$EntitlementOfferGroup;", "changeLocationCta", "changeLocationCtaAccessibility", "editSelections", "editSelectionsAccessibility", "noPreferredExperiences", "noPreferredExperiencesAccessibility", "itemAccessibility", "loaderAccessibility", "loaderDescription", "loaderDescriptionAccessibility", "onboardingSuggestionBox", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$OnboardingSuggestionBox;", "standByOffer", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$Offer;", "nextShowOffer", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$NextShowOffer;", "virtualQueueOffer", "eaOffer", "flexOffer", "mobileOrderOffer", "walkUpOffer", "reservationOffer", "closedExperienceStates", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;", "entitlements", "moreExperiencesSection", "moreExperiencesSectionAccessibility", "unavailableExperiencesSection", "unavailableExperiencesSectionAccessibility", "noExperiencesAvailableAtLocation", "noExperiencesAvailableAtLocationAccessibility", "legalDisclaimer", "legalDisclaimerAccessibility", "experienceLoadingFailedError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$ExperienceLoadingError;", "backToTopCta", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$BackToTopCta;", "changeLocationModalTitle", "changeLocationModalTitleAccessibility", "staticGeniePlusPurchaseBanner", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$StaticGeniePlusPurchaseBanner;", "bannerGeniePlusNotPurchased", "bannerGeniePlusNotPurchasedWithPrice", "bannerGeniePlusNotPurchasedUnavailable", "tipBoardGeniePlusBannerStates", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$TipBoardBannerStateContentRaw;", "halfStack", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$TipBoardHalfStackContentRaw;", "lightningLaneToggle", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$LightningLaneToggle;", "pamPurchasedHalfStack", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$PamPurchasedHalfStackRaw;", "screenTitle", "screenTitleAccessibility", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$OnboardingSuggestionBox;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$Offer;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$NextShowOffer;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$Offer;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$Offer;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$Offer;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$Offer;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$Offer;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$Offer;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$ExperienceLoadingError;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$BackToTopCta;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$StaticGeniePlusPurchaseBanner;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$StaticGeniePlusPurchaseBanner;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$StaticGeniePlusPurchaseBanner;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$StaticGeniePlusPurchaseBanner;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$TipBoardHalfStackContentRaw;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$LightningLaneToggle;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$PamPurchasedHalfStackRaw;Ljava/lang/String;Ljava/lang/String;)V", "getPullToRefreshStates", "()Ljava/util/Map;", "getLocationStates", "getEntitlementOfferGroups", "getChangeLocationCta", "()Ljava/lang/String;", "getChangeLocationCtaAccessibility", "getEditSelections", "getEditSelectionsAccessibility", "getNoPreferredExperiences", "getNoPreferredExperiencesAccessibility", "getItemAccessibility", "getLoaderAccessibility", "getLoaderDescription", "getLoaderDescriptionAccessibility", "getOnboardingSuggestionBox", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$OnboardingSuggestionBox;", "getStandByOffer", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$Offer;", "getNextShowOffer", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$NextShowOffer;", "getVirtualQueueOffer", "getEaOffer", "getFlexOffer", "getMobileOrderOffer", "getWalkUpOffer", "getReservationOffer", "getClosedExperienceStates", "getEntitlements", "getMoreExperiencesSection", "getMoreExperiencesSectionAccessibility", "getUnavailableExperiencesSection", "getUnavailableExperiencesSectionAccessibility", "getNoExperiencesAvailableAtLocation", "getNoExperiencesAvailableAtLocationAccessibility", "getLegalDisclaimer", "getLegalDisclaimerAccessibility", "getExperienceLoadingFailedError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$ExperienceLoadingError;", "getBackToTopCta", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$BackToTopCta;", "getChangeLocationModalTitle", "getChangeLocationModalTitleAccessibility", "getStaticGeniePlusPurchaseBanner", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$StaticGeniePlusPurchaseBanner;", "getBannerGeniePlusNotPurchased", "getBannerGeniePlusNotPurchasedWithPrice", "getBannerGeniePlusNotPurchasedUnavailable", "getTipBoardGeniePlusBannerStates", "getHalfStack", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$TipBoardHalfStackContentRaw;", "getLightningLaneToggle", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$LightningLaneToggle;", "getPamPurchasedHalfStack", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$PamPurchasedHalfStackRaw;", "getScreenTitle", "getScreenTitleAccessibility", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AccessibleCopy", "OnboardingSuggestionBox", "Offer", "NextShowOffer", "ButtonState", "EntitlementOfferGroups", "EntitlementOfferGroup", "ExperienceLoadingError", "LightningLaneToggle", "BackToTopCta", "StaticGeniePlusPurchaseBanner", "TipBoardBannerStateContentRaw", "TipBoardHalfStackContentRaw", "TipBoardHalfStackProductContentRaw", "TipBoardHalfStackProductCTARaw", "PamPurchasedHalfStackRaw", "BookingGroupTitle", "HalfStackLinkRaw", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TipBoardContent implements MagicAccessDocumentValidation {

    @Nullable
    private final BackToTopCta backToTopCta;

    @Nullable
    private final StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchased;

    @Nullable
    private final StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchasedUnavailable;

    @Nullable
    private final StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchasedWithPrice;

    @Nullable
    private final String changeLocationCta;

    @Nullable
    private final String changeLocationCtaAccessibility;

    @Nullable
    private final String changeLocationModalTitle;

    @Nullable
    private final String changeLocationModalTitleAccessibility;

    @Nullable
    private final Map<String, OrionCmsTextWithIcon> closedExperienceStates;

    @Nullable
    private final Offer eaOffer;

    @Nullable
    private final String editSelections;

    @Nullable
    private final String editSelectionsAccessibility;

    @Nullable
    private final Map<String, EntitlementOfferGroup> entitlementOfferGroups;

    @Nullable
    private final Map<String, OrionCmsTextWithIcon> entitlements;

    @Nullable
    private final ExperienceLoadingError experienceLoadingFailedError;

    @Nullable
    private final Offer flexOffer;

    @Nullable
    private final TipBoardHalfStackContentRaw halfStack;

    @Nullable
    private final String itemAccessibility;

    @Nullable
    private final String legalDisclaimer;

    @Nullable
    private final String legalDisclaimerAccessibility;

    @Nullable
    private final LightningLaneToggle lightningLaneToggle;

    @Nullable
    private final String loaderAccessibility;

    @Nullable
    private final String loaderDescription;

    @Nullable
    private final String loaderDescriptionAccessibility;

    @Nullable
    private final Map<String, AccessibleCopy> locationStates;

    @Nullable
    private final Offer mobileOrderOffer;

    @Nullable
    private final String moreExperiencesSection;

    @Nullable
    private final String moreExperiencesSectionAccessibility;

    @Nullable
    private final NextShowOffer nextShowOffer;

    @Nullable
    private final String noExperiencesAvailableAtLocation;

    @Nullable
    private final String noExperiencesAvailableAtLocationAccessibility;

    @Nullable
    private final String noPreferredExperiences;

    @Nullable
    private final String noPreferredExperiencesAccessibility;

    @Nullable
    private final OnboardingSuggestionBox onboardingSuggestionBox;

    @Nullable
    private final PamPurchasedHalfStackRaw pamPurchasedHalfStack;

    @Nullable
    private final Map<String, AccessibleCopy> pullToRefreshStates;

    @Nullable
    private final Offer reservationOffer;

    @Nullable
    private final String screenTitle;

    @Nullable
    private final String screenTitleAccessibility;

    @Nullable
    private final Offer standByOffer;

    @Nullable
    private final StaticGeniePlusPurchaseBanner staticGeniePlusPurchaseBanner;

    @Nullable
    private final Map<String, Map<String, TipBoardBannerStateContentRaw>> tipBoardGeniePlusBannerStates;

    @Nullable
    private final String unavailableExperiencesSection;

    @Nullable
    private final String unavailableExperiencesSectionAccessibility;

    @Nullable
    private final Offer virtualQueueOffer;

    @Nullable
    private final Offer walkUpOffer;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$AccessibleCopy;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "accessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getAccessibility", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AccessibleCopy {

        @Nullable
        private final String accessibility;

        @Nullable
        private final String text;

        public AccessibleCopy(@Nullable String str, @Nullable String str2) {
            this.text = str;
            this.accessibility = str2;
        }

        public static /* synthetic */ AccessibleCopy copy$default(AccessibleCopy accessibleCopy, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = accessibleCopy.text;
            }
            if ((i & 2) != 0) {
                str2 = accessibleCopy.accessibility;
            }
            return accessibleCopy.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final AccessibleCopy copy(@Nullable String text, @Nullable String accessibility) {
            return new AccessibleCopy(text, accessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccessibleCopy)) {
                return false;
            }
            AccessibleCopy accessibleCopy = (AccessibleCopy) other;
            return Intrinsics.areEqual(this.text, accessibleCopy.text) && Intrinsics.areEqual(this.accessibility, accessibleCopy.accessibility);
        }

        @Nullable
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.accessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AccessibleCopy(text=" + this.text + ", accessibility=" + this.accessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$BackToTopCta;", "", "accessibility", "", "assetId", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getAssetId", "getDescription", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BackToTopCta {

        @Nullable
        private final String accessibility;

        @Nullable
        private final String assetId;

        @Nullable
        private final String description;

        public BackToTopCta(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.accessibility = str;
            this.assetId = str2;
            this.description = str3;
        }

        public static /* synthetic */ BackToTopCta copy$default(BackToTopCta backToTopCta, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = backToTopCta.accessibility;
            }
            if ((i & 2) != 0) {
                str2 = backToTopCta.assetId;
            }
            if ((i & 4) != 0) {
                str3 = backToTopCta.description;
            }
            return backToTopCta.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final BackToTopCta copy(@Nullable String accessibility, @Nullable String assetId, @Nullable String description) {
            return new BackToTopCta(accessibility, assetId, description);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BackToTopCta)) {
                return false;
            }
            BackToTopCta backToTopCta = (BackToTopCta) other;
            return Intrinsics.areEqual(this.accessibility, backToTopCta.accessibility) && Intrinsics.areEqual(this.assetId, backToTopCta.assetId) && Intrinsics.areEqual(this.description, backToTopCta.description);
        }

        @Nullable
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.assetId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.description;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BackToTopCta(accessibility=" + this.accessibility + ", assetId=" + this.assetId + ", description=" + this.description + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$BookingGroupTitle;", "", "title", "", "titleAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BookingGroupTitle {

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        public BookingGroupTitle(@Nullable String str, @Nullable String str2) {
            this.title = str;
            this.titleAccessibility = str2;
        }

        public static /* synthetic */ BookingGroupTitle copy$default(BookingGroupTitle bookingGroupTitle, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bookingGroupTitle.title;
            }
            if ((i & 2) != 0) {
                str2 = bookingGroupTitle.titleAccessibility;
            }
            return bookingGroupTitle.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @NotNull
        public final BookingGroupTitle copy(@Nullable String title, @Nullable String titleAccessibility) {
            return new BookingGroupTitle(title, titleAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BookingGroupTitle)) {
                return false;
            }
            BookingGroupTitle bookingGroupTitle = (BookingGroupTitle) other;
            return Intrinsics.areEqual(this.title, bookingGroupTitle.title) && Intrinsics.areEqual(this.titleAccessibility, bookingGroupTitle.titleAccessibility);
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.titleAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BookingGroupTitle(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$ButtonState;", "", "linkText", "", "stateText", "accessibility", "enhancedStateText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLinkText", "()Ljava/lang/String;", "getStateText", "getAccessibility", "getEnhancedStateText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ButtonState {

        @Nullable
        private final String accessibility;

        @Nullable
        private final String enhancedStateText;

        @Nullable
        private final String linkText;

        @Nullable
        private final String stateText;

        public ButtonState(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.linkText = str;
            this.stateText = str2;
            this.accessibility = str3;
            this.enhancedStateText = str4;
        }

        public static /* synthetic */ ButtonState copy$default(ButtonState buttonState, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = buttonState.linkText;
            }
            if ((i & 2) != 0) {
                str2 = buttonState.stateText;
            }
            if ((i & 4) != 0) {
                str3 = buttonState.accessibility;
            }
            if ((i & 8) != 0) {
                str4 = buttonState.enhancedStateText;
            }
            return buttonState.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLinkText() {
            return this.linkText;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStateText() {
            return this.stateText;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getEnhancedStateText() {
            return this.enhancedStateText;
        }

        @NotNull
        public final ButtonState copy(@Nullable String linkText, @Nullable String stateText, @Nullable String accessibility, @Nullable String enhancedStateText) {
            return new ButtonState(linkText, stateText, accessibility, enhancedStateText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ButtonState)) {
                return false;
            }
            ButtonState buttonState = (ButtonState) other;
            return Intrinsics.areEqual(this.linkText, buttonState.linkText) && Intrinsics.areEqual(this.stateText, buttonState.stateText) && Intrinsics.areEqual(this.accessibility, buttonState.accessibility) && Intrinsics.areEqual(this.enhancedStateText, buttonState.enhancedStateText);
        }

        @Nullable
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        public final String getEnhancedStateText() {
            return this.enhancedStateText;
        }

        @Nullable
        public final String getLinkText() {
            return this.linkText;
        }

        @Nullable
        public final String getStateText() {
            return this.stateText;
        }

        public int hashCode() {
            String str = this.linkText;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.stateText;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.accessibility;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.enhancedStateText;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ButtonState(linkText=" + this.linkText + ", stateText=" + this.stateText + ", accessibility=" + this.accessibility + ", enhancedStateText=" + this.enhancedStateText + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$EntitlementOfferGroup;", "", "tabTitle", "", "tabTitleAccessibility", "preferredSectionHeader", "preferredSectionHeaderAccessibility", "moreSectionHeader", "moreSectionHeaderAccessibility", "unavailableSectionHeader", "unavailableSectionHeaderAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTabTitle", "()Ljava/lang/String;", "getTabTitleAccessibility", "getPreferredSectionHeader", "getPreferredSectionHeaderAccessibility", "getMoreSectionHeader", "getMoreSectionHeaderAccessibility", "getUnavailableSectionHeader", "getUnavailableSectionHeaderAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EntitlementOfferGroup {

        @Nullable
        private final String moreSectionHeader;

        @Nullable
        private final String moreSectionHeaderAccessibility;

        @Nullable
        private final String preferredSectionHeader;

        @Nullable
        private final String preferredSectionHeaderAccessibility;

        @Nullable
        private final String tabTitle;

        @Nullable
        private final String tabTitleAccessibility;

        @Nullable
        private final String unavailableSectionHeader;

        @Nullable
        private final String unavailableSectionHeaderAccessibility;

        public EntitlementOfferGroup(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
            this.tabTitle = str;
            this.tabTitleAccessibility = str2;
            this.preferredSectionHeader = str3;
            this.preferredSectionHeaderAccessibility = str4;
            this.moreSectionHeader = str5;
            this.moreSectionHeaderAccessibility = str6;
            this.unavailableSectionHeader = str7;
            this.unavailableSectionHeaderAccessibility = str8;
        }

        public static /* synthetic */ EntitlementOfferGroup copy$default(EntitlementOfferGroup entitlementOfferGroup, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
            if ((i & 1) != 0) {
                str = entitlementOfferGroup.tabTitle;
            }
            if ((i & 2) != 0) {
                str2 = entitlementOfferGroup.tabTitleAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = entitlementOfferGroup.preferredSectionHeader;
            }
            if ((i & 8) != 0) {
                str4 = entitlementOfferGroup.preferredSectionHeaderAccessibility;
            }
            if ((i & 16) != 0) {
                str5 = entitlementOfferGroup.moreSectionHeader;
            }
            if ((i & 32) != 0) {
                str6 = entitlementOfferGroup.moreSectionHeaderAccessibility;
            }
            if ((i & 64) != 0) {
                str7 = entitlementOfferGroup.unavailableSectionHeader;
            }
            if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
                str8 = entitlementOfferGroup.unavailableSectionHeaderAccessibility;
            }
            String str9 = str7;
            String str10 = str8;
            String str11 = str5;
            String str12 = str6;
            return entitlementOfferGroup.copy(str, str2, str3, str4, str11, str12, str9, str10);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTabTitle() {
            return this.tabTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTabTitleAccessibility() {
            return this.tabTitleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPreferredSectionHeader() {
            return this.preferredSectionHeader;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPreferredSectionHeaderAccessibility() {
            return this.preferredSectionHeaderAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getMoreSectionHeader() {
            return this.moreSectionHeader;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getMoreSectionHeaderAccessibility() {
            return this.moreSectionHeaderAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getUnavailableSectionHeader() {
            return this.unavailableSectionHeader;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getUnavailableSectionHeaderAccessibility() {
            return this.unavailableSectionHeaderAccessibility;
        }

        @NotNull
        public final EntitlementOfferGroup copy(@Nullable String tabTitle, @Nullable String tabTitleAccessibility, @Nullable String preferredSectionHeader, @Nullable String preferredSectionHeaderAccessibility, @Nullable String moreSectionHeader, @Nullable String moreSectionHeaderAccessibility, @Nullable String unavailableSectionHeader, @Nullable String unavailableSectionHeaderAccessibility) {
            return new EntitlementOfferGroup(tabTitle, tabTitleAccessibility, preferredSectionHeader, preferredSectionHeaderAccessibility, moreSectionHeader, moreSectionHeaderAccessibility, unavailableSectionHeader, unavailableSectionHeaderAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EntitlementOfferGroup)) {
                return false;
            }
            EntitlementOfferGroup entitlementOfferGroup = (EntitlementOfferGroup) other;
            return Intrinsics.areEqual(this.tabTitle, entitlementOfferGroup.tabTitle) && Intrinsics.areEqual(this.tabTitleAccessibility, entitlementOfferGroup.tabTitleAccessibility) && Intrinsics.areEqual(this.preferredSectionHeader, entitlementOfferGroup.preferredSectionHeader) && Intrinsics.areEqual(this.preferredSectionHeaderAccessibility, entitlementOfferGroup.preferredSectionHeaderAccessibility) && Intrinsics.areEqual(this.moreSectionHeader, entitlementOfferGroup.moreSectionHeader) && Intrinsics.areEqual(this.moreSectionHeaderAccessibility, entitlementOfferGroup.moreSectionHeaderAccessibility) && Intrinsics.areEqual(this.unavailableSectionHeader, entitlementOfferGroup.unavailableSectionHeader) && Intrinsics.areEqual(this.unavailableSectionHeaderAccessibility, entitlementOfferGroup.unavailableSectionHeaderAccessibility);
        }

        @Nullable
        public final String getMoreSectionHeader() {
            return this.moreSectionHeader;
        }

        @Nullable
        public final String getMoreSectionHeaderAccessibility() {
            return this.moreSectionHeaderAccessibility;
        }

        @Nullable
        public final String getPreferredSectionHeader() {
            return this.preferredSectionHeader;
        }

        @Nullable
        public final String getPreferredSectionHeaderAccessibility() {
            return this.preferredSectionHeaderAccessibility;
        }

        @Nullable
        public final String getTabTitle() {
            return this.tabTitle;
        }

        @Nullable
        public final String getTabTitleAccessibility() {
            return this.tabTitleAccessibility;
        }

        @Nullable
        public final String getUnavailableSectionHeader() {
            return this.unavailableSectionHeader;
        }

        @Nullable
        public final String getUnavailableSectionHeaderAccessibility() {
            return this.unavailableSectionHeaderAccessibility;
        }

        public int hashCode() {
            String str = this.tabTitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.tabTitleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.preferredSectionHeader;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.preferredSectionHeaderAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.moreSectionHeader;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.moreSectionHeaderAccessibility;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.unavailableSectionHeader;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.unavailableSectionHeaderAccessibility;
            return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EntitlementOfferGroup(tabTitle=" + this.tabTitle + ", tabTitleAccessibility=" + this.tabTitleAccessibility + ", preferredSectionHeader=" + this.preferredSectionHeader + ", preferredSectionHeaderAccessibility=" + this.preferredSectionHeaderAccessibility + ", moreSectionHeader=" + this.moreSectionHeader + ", moreSectionHeaderAccessibility=" + this.moreSectionHeaderAccessibility + ", unavailableSectionHeader=" + this.unavailableSectionHeader + ", unavailableSectionHeaderAccessibility=" + this.unavailableSectionHeaderAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$EntitlementOfferGroups;", "", "experiences", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$EntitlementOfferGroup;", "dining", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$EntitlementOfferGroup;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$EntitlementOfferGroup;)V", "getExperiences", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$EntitlementOfferGroup;", "getDining", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EntitlementOfferGroups {

        @Nullable
        private final EntitlementOfferGroup dining;

        @Nullable
        private final EntitlementOfferGroup experiences;

        public EntitlementOfferGroups(@Nullable EntitlementOfferGroup entitlementOfferGroup, @Nullable EntitlementOfferGroup entitlementOfferGroup2) {
            this.experiences = entitlementOfferGroup;
            this.dining = entitlementOfferGroup2;
        }

        public static /* synthetic */ EntitlementOfferGroups copy$default(EntitlementOfferGroups entitlementOfferGroups, EntitlementOfferGroup entitlementOfferGroup, EntitlementOfferGroup entitlementOfferGroup2, int i, Object obj) {
            if ((i & 1) != 0) {
                entitlementOfferGroup = entitlementOfferGroups.experiences;
            }
            if ((i & 2) != 0) {
                entitlementOfferGroup2 = entitlementOfferGroups.dining;
            }
            return entitlementOfferGroups.copy(entitlementOfferGroup, entitlementOfferGroup2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final EntitlementOfferGroup getExperiences() {
            return this.experiences;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final EntitlementOfferGroup getDining() {
            return this.dining;
        }

        @NotNull
        public final EntitlementOfferGroups copy(@Nullable EntitlementOfferGroup experiences, @Nullable EntitlementOfferGroup dining) {
            return new EntitlementOfferGroups(experiences, dining);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EntitlementOfferGroups)) {
                return false;
            }
            EntitlementOfferGroups entitlementOfferGroups = (EntitlementOfferGroups) other;
            return Intrinsics.areEqual(this.experiences, entitlementOfferGroups.experiences) && Intrinsics.areEqual(this.dining, entitlementOfferGroups.dining);
        }

        @Nullable
        public final EntitlementOfferGroup getDining() {
            return this.dining;
        }

        @Nullable
        public final EntitlementOfferGroup getExperiences() {
            return this.experiences;
        }

        public int hashCode() {
            EntitlementOfferGroup entitlementOfferGroup = this.experiences;
            int iHashCode = (entitlementOfferGroup == null ? 0 : entitlementOfferGroup.hashCode()) * 31;
            EntitlementOfferGroup entitlementOfferGroup2 = this.dining;
            return iHashCode + (entitlementOfferGroup2 != null ? entitlementOfferGroup2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EntitlementOfferGroups(experiences=" + this.experiences + ", dining=" + this.dining + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$ExperienceLoadingError;", "", "assetId", "", "title", "titleAccessibility", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "descriptionAccessibility", "retryLinkText", "retryLinkAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getTitle", "getTitleAccessibility", "getDescription", "getDescriptionAccessibility", "getRetryLinkText", "getRetryLinkAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ExperienceLoadingError {

        @Nullable
        private final String assetId;

        @Nullable
        private final String description;

        @Nullable
        private final String descriptionAccessibility;

        @Nullable
        private final String retryLinkAccessibility;

        @Nullable
        private final String retryLinkText;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        public ExperienceLoadingError(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
            this.assetId = str;
            this.title = str2;
            this.titleAccessibility = str3;
            this.description = str4;
            this.descriptionAccessibility = str5;
            this.retryLinkText = str6;
            this.retryLinkAccessibility = str7;
        }

        public static /* synthetic */ ExperienceLoadingError copy$default(ExperienceLoadingError experienceLoadingError, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
            if ((i & 1) != 0) {
                str = experienceLoadingError.assetId;
            }
            if ((i & 2) != 0) {
                str2 = experienceLoadingError.title;
            }
            if ((i & 4) != 0) {
                str3 = experienceLoadingError.titleAccessibility;
            }
            if ((i & 8) != 0) {
                str4 = experienceLoadingError.description;
            }
            if ((i & 16) != 0) {
                str5 = experienceLoadingError.descriptionAccessibility;
            }
            if ((i & 32) != 0) {
                str6 = experienceLoadingError.retryLinkText;
            }
            if ((i & 64) != 0) {
                str7 = experienceLoadingError.retryLinkAccessibility;
            }
            String str8 = str6;
            String str9 = str7;
            String str10 = str5;
            String str11 = str3;
            return experienceLoadingError.copy(str, str2, str11, str4, str10, str8, str9);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getRetryLinkText() {
            return this.retryLinkText;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getRetryLinkAccessibility() {
            return this.retryLinkAccessibility;
        }

        @NotNull
        public final ExperienceLoadingError copy(@Nullable String assetId, @Nullable String title, @Nullable String titleAccessibility, @Nullable String description, @Nullable String descriptionAccessibility, @Nullable String retryLinkText, @Nullable String retryLinkAccessibility) {
            return new ExperienceLoadingError(assetId, title, titleAccessibility, description, descriptionAccessibility, retryLinkText, retryLinkAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExperienceLoadingError)) {
                return false;
            }
            ExperienceLoadingError experienceLoadingError = (ExperienceLoadingError) other;
            return Intrinsics.areEqual(this.assetId, experienceLoadingError.assetId) && Intrinsics.areEqual(this.title, experienceLoadingError.title) && Intrinsics.areEqual(this.titleAccessibility, experienceLoadingError.titleAccessibility) && Intrinsics.areEqual(this.description, experienceLoadingError.description) && Intrinsics.areEqual(this.descriptionAccessibility, experienceLoadingError.descriptionAccessibility) && Intrinsics.areEqual(this.retryLinkText, experienceLoadingError.retryLinkText) && Intrinsics.areEqual(this.retryLinkAccessibility, experienceLoadingError.retryLinkAccessibility);
        }

        @Nullable
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        @Nullable
        public final String getRetryLinkAccessibility() {
            return this.retryLinkAccessibility;
        }

        @Nullable
        public final String getRetryLinkText() {
            return this.retryLinkText;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.titleAccessibility;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.description;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.descriptionAccessibility;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.retryLinkText;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.retryLinkAccessibility;
            return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ExperienceLoadingError(assetId=" + this.assetId + ", title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", retryLinkText=" + this.retryLinkText + ", retryLinkAccessibility=" + this.retryLinkAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$HalfStackLinkRaw;", "", "assetId", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "textAccessibility", "deepLinkUri", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getText", "getTextAccessibility", "getDeepLinkUri", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HalfStackLinkRaw {

        @Nullable
        private final String assetId;

        @Nullable
        private final String deepLinkUri;

        @Nullable
        private final String text;

        @Nullable
        private final String textAccessibility;

        public HalfStackLinkRaw(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.assetId = str;
            this.text = str2;
            this.textAccessibility = str3;
            this.deepLinkUri = str4;
        }

        public static /* synthetic */ HalfStackLinkRaw copy$default(HalfStackLinkRaw halfStackLinkRaw, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = halfStackLinkRaw.assetId;
            }
            if ((i & 2) != 0) {
                str2 = halfStackLinkRaw.text;
            }
            if ((i & 4) != 0) {
                str3 = halfStackLinkRaw.textAccessibility;
            }
            if ((i & 8) != 0) {
                str4 = halfStackLinkRaw.deepLinkUri;
            }
            return halfStackLinkRaw.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDeepLinkUri() {
            return this.deepLinkUri;
        }

        @NotNull
        public final HalfStackLinkRaw copy(@Nullable String assetId, @Nullable String text, @Nullable String textAccessibility, @Nullable String deepLinkUri) {
            return new HalfStackLinkRaw(assetId, text, textAccessibility, deepLinkUri);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HalfStackLinkRaw)) {
                return false;
            }
            HalfStackLinkRaw halfStackLinkRaw = (HalfStackLinkRaw) other;
            return Intrinsics.areEqual(this.assetId, halfStackLinkRaw.assetId) && Intrinsics.areEqual(this.text, halfStackLinkRaw.text) && Intrinsics.areEqual(this.textAccessibility, halfStackLinkRaw.textAccessibility) && Intrinsics.areEqual(this.deepLinkUri, halfStackLinkRaw.deepLinkUri);
        }

        @Nullable
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        public final String getDeepLinkUri() {
            return this.deepLinkUri;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        @Nullable
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.text;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.textAccessibility;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.deepLinkUri;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HalfStackLinkRaw(assetId=" + this.assetId + ", text=" + this.text + ", textAccessibility=" + this.textAccessibility + ", deepLinkUri=" + this.deepLinkUri + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$LightningLaneToggle;", "", "assetId", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "textAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getText", "getTextAccessibility", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LightningLaneToggle {

        @Nullable
        private final String assetId;

        @Nullable
        private final String text;

        @Nullable
        private final String textAccessibility;

        public LightningLaneToggle(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.assetId = str;
            this.text = str2;
            this.textAccessibility = str3;
        }

        public static /* synthetic */ LightningLaneToggle copy$default(LightningLaneToggle lightningLaneToggle, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = lightningLaneToggle.assetId;
            }
            if ((i & 2) != 0) {
                str2 = lightningLaneToggle.text;
            }
            if ((i & 4) != 0) {
                str3 = lightningLaneToggle.textAccessibility;
            }
            return lightningLaneToggle.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        @NotNull
        public final LightningLaneToggle copy(@Nullable String assetId, @Nullable String text, @Nullable String textAccessibility) {
            return new LightningLaneToggle(assetId, text, textAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LightningLaneToggle)) {
                return false;
            }
            LightningLaneToggle lightningLaneToggle = (LightningLaneToggle) other;
            return Intrinsics.areEqual(this.assetId, lightningLaneToggle.assetId) && Intrinsics.areEqual(this.text, lightningLaneToggle.text) && Intrinsics.areEqual(this.textAccessibility, lightningLaneToggle.textAccessibility);
        }

        @Nullable
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        @Nullable
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.text;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.textAccessibility;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LightningLaneToggle(assetId=" + this.assetId + ", text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$NextShowOffer;", "", "title", "", "productTypeAssetId", "states", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$ButtonState;", "secondaryHeader", "secondaryHeaderNegative", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getProductTypeAssetId", "getStates", "()Ljava/util/Map;", "getSecondaryHeader", "getSecondaryHeaderNegative", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NextShowOffer {

        @Nullable
        private final String productTypeAssetId;

        @Nullable
        private final String secondaryHeader;

        @Nullable
        private final String secondaryHeaderNegative;

        @Nullable
        private final Map<String, ButtonState> states;

        @Nullable
        private final String title;

        public NextShowOffer(@Nullable String str, @Nullable String str2, @Nullable Map<String, ButtonState> map, @Nullable String str3, @Nullable String str4) {
            this.title = str;
            this.productTypeAssetId = str2;
            this.states = map;
            this.secondaryHeader = str3;
            this.secondaryHeaderNegative = str4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NextShowOffer copy$default(NextShowOffer nextShowOffer, String str, String str2, Map map, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = nextShowOffer.title;
            }
            if ((i & 2) != 0) {
                str2 = nextShowOffer.productTypeAssetId;
            }
            if ((i & 4) != 0) {
                map = nextShowOffer.states;
            }
            if ((i & 8) != 0) {
                str3 = nextShowOffer.secondaryHeader;
            }
            if ((i & 16) != 0) {
                str4 = nextShowOffer.secondaryHeaderNegative;
            }
            String str5 = str4;
            Map map2 = map;
            return nextShowOffer.copy(str, str2, map2, str3, str5);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductTypeAssetId() {
            return this.productTypeAssetId;
        }

        @Nullable
        public final Map<String, ButtonState> component3() {
            return this.states;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSecondaryHeader() {
            return this.secondaryHeader;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getSecondaryHeaderNegative() {
            return this.secondaryHeaderNegative;
        }

        @NotNull
        public final NextShowOffer copy(@Nullable String title, @Nullable String productTypeAssetId, @Nullable Map<String, ButtonState> states, @Nullable String secondaryHeader, @Nullable String secondaryHeaderNegative) {
            return new NextShowOffer(title, productTypeAssetId, states, secondaryHeader, secondaryHeaderNegative);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NextShowOffer)) {
                return false;
            }
            NextShowOffer nextShowOffer = (NextShowOffer) other;
            return Intrinsics.areEqual(this.title, nextShowOffer.title) && Intrinsics.areEqual(this.productTypeAssetId, nextShowOffer.productTypeAssetId) && Intrinsics.areEqual(this.states, nextShowOffer.states) && Intrinsics.areEqual(this.secondaryHeader, nextShowOffer.secondaryHeader) && Intrinsics.areEqual(this.secondaryHeaderNegative, nextShowOffer.secondaryHeaderNegative);
        }

        @Nullable
        public final String getProductTypeAssetId() {
            return this.productTypeAssetId;
        }

        @Nullable
        public final String getSecondaryHeader() {
            return this.secondaryHeader;
        }

        @Nullable
        public final String getSecondaryHeaderNegative() {
            return this.secondaryHeaderNegative;
        }

        @Nullable
        public final Map<String, ButtonState> getStates() {
            return this.states;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.productTypeAssetId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Map<String, ButtonState> map = this.states;
            int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
            String str3 = this.secondaryHeader;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.secondaryHeaderNegative;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NextShowOffer(title=" + this.title + ", productTypeAssetId=" + this.productTypeAssetId + ", states=" + this.states + ", secondaryHeader=" + this.secondaryHeader + ", secondaryHeaderNegative=" + this.secondaryHeaderNegative + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$Offer;", "", "title", "", "productTypeAssetId", "states", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$ButtonState;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getTitle", "()Ljava/lang/String;", "getProductTypeAssetId", "getStates", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Offer {

        @Nullable
        private final String productTypeAssetId;

        @Nullable
        private final Map<String, ButtonState> states;

        @Nullable
        private final String title;

        public Offer(@Nullable String str, @Nullable String str2, @Nullable Map<String, ButtonState> map) {
            this.title = str;
            this.productTypeAssetId = str2;
            this.states = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Offer copy$default(Offer offer, String str, String str2, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = offer.title;
            }
            if ((i & 2) != 0) {
                str2 = offer.productTypeAssetId;
            }
            if ((i & 4) != 0) {
                map = offer.states;
            }
            return offer.copy(str, str2, map);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductTypeAssetId() {
            return this.productTypeAssetId;
        }

        @Nullable
        public final Map<String, ButtonState> component3() {
            return this.states;
        }

        @NotNull
        public final Offer copy(@Nullable String title, @Nullable String productTypeAssetId, @Nullable Map<String, ButtonState> states) {
            return new Offer(title, productTypeAssetId, states);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Offer)) {
                return false;
            }
            Offer offer = (Offer) other;
            return Intrinsics.areEqual(this.title, offer.title) && Intrinsics.areEqual(this.productTypeAssetId, offer.productTypeAssetId) && Intrinsics.areEqual(this.states, offer.states);
        }

        @Nullable
        public final String getProductTypeAssetId() {
            return this.productTypeAssetId;
        }

        @Nullable
        public final Map<String, ButtonState> getStates() {
            return this.states;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.productTypeAssetId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Map<String, ButtonState> map = this.states;
            return iHashCode2 + (map != null ? map.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Offer(title=" + this.title + ", productTypeAssetId=" + this.productTypeAssetId + ", states=" + this.states + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$OnboardingSuggestionBox;", "", "title", "", "linkText", "boxAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getLinkText", "getBoxAccessibility", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnboardingSuggestionBox {

        @Nullable
        private final String boxAccessibility;

        @Nullable
        private final String linkText;

        @Nullable
        private final String title;

        public OnboardingSuggestionBox(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.title = str;
            this.linkText = str2;
            this.boxAccessibility = str3;
        }

        public static /* synthetic */ OnboardingSuggestionBox copy$default(OnboardingSuggestionBox onboardingSuggestionBox, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = onboardingSuggestionBox.title;
            }
            if ((i & 2) != 0) {
                str2 = onboardingSuggestionBox.linkText;
            }
            if ((i & 4) != 0) {
                str3 = onboardingSuggestionBox.boxAccessibility;
            }
            return onboardingSuggestionBox.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLinkText() {
            return this.linkText;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBoxAccessibility() {
            return this.boxAccessibility;
        }

        @NotNull
        public final OnboardingSuggestionBox copy(@Nullable String title, @Nullable String linkText, @Nullable String boxAccessibility) {
            return new OnboardingSuggestionBox(title, linkText, boxAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnboardingSuggestionBox)) {
                return false;
            }
            OnboardingSuggestionBox onboardingSuggestionBox = (OnboardingSuggestionBox) other;
            return Intrinsics.areEqual(this.title, onboardingSuggestionBox.title) && Intrinsics.areEqual(this.linkText, onboardingSuggestionBox.linkText) && Intrinsics.areEqual(this.boxAccessibility, onboardingSuggestionBox.boxAccessibility);
        }

        @Nullable
        public final String getBoxAccessibility() {
            return this.boxAccessibility;
        }

        @Nullable
        public final String getLinkText() {
            return this.linkText;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.linkText;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.boxAccessibility;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnboardingSuggestionBox(title=" + this.title + ", linkText=" + this.linkText + ", boxAccessibility=" + this.boxAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003J\u0019\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006HÆ\u0003JU\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR!\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R!\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$PamPurchasedHalfStackRaw;", "", "title", "", "titleAccessibility", "bookingGroupContent", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$BookingGroupTitle;", "links", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$HalfStackLinkRaw;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getBookingGroupContent", "()Ljava/util/Map;", "getLinks", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PamPurchasedHalfStackRaw {

        @Nullable
        private final Map<String, BookingGroupTitle> bookingGroupContent;

        @Nullable
        private final Map<String, HalfStackLinkRaw> links;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        public PamPurchasedHalfStackRaw(@Nullable String str, @Nullable String str2, @Nullable Map<String, BookingGroupTitle> map, @Nullable Map<String, HalfStackLinkRaw> map2) {
            this.title = str;
            this.titleAccessibility = str2;
            this.bookingGroupContent = map;
            this.links = map2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PamPurchasedHalfStackRaw copy$default(PamPurchasedHalfStackRaw pamPurchasedHalfStackRaw, String str, String str2, Map map, Map map2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pamPurchasedHalfStackRaw.title;
            }
            if ((i & 2) != 0) {
                str2 = pamPurchasedHalfStackRaw.titleAccessibility;
            }
            if ((i & 4) != 0) {
                map = pamPurchasedHalfStackRaw.bookingGroupContent;
            }
            if ((i & 8) != 0) {
                map2 = pamPurchasedHalfStackRaw.links;
            }
            return pamPurchasedHalfStackRaw.copy(str, str2, map, map2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @Nullable
        public final Map<String, BookingGroupTitle> component3() {
            return this.bookingGroupContent;
        }

        @Nullable
        public final Map<String, HalfStackLinkRaw> component4() {
            return this.links;
        }

        @NotNull
        public final PamPurchasedHalfStackRaw copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable Map<String, BookingGroupTitle> bookingGroupContent, @Nullable Map<String, HalfStackLinkRaw> links) {
            return new PamPurchasedHalfStackRaw(title, titleAccessibility, bookingGroupContent, links);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PamPurchasedHalfStackRaw)) {
                return false;
            }
            PamPurchasedHalfStackRaw pamPurchasedHalfStackRaw = (PamPurchasedHalfStackRaw) other;
            return Intrinsics.areEqual(this.title, pamPurchasedHalfStackRaw.title) && Intrinsics.areEqual(this.titleAccessibility, pamPurchasedHalfStackRaw.titleAccessibility) && Intrinsics.areEqual(this.bookingGroupContent, pamPurchasedHalfStackRaw.bookingGroupContent) && Intrinsics.areEqual(this.links, pamPurchasedHalfStackRaw.links);
        }

        @Nullable
        public final Map<String, BookingGroupTitle> getBookingGroupContent() {
            return this.bookingGroupContent;
        }

        @Nullable
        public final Map<String, HalfStackLinkRaw> getLinks() {
            return this.links;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.titleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Map<String, BookingGroupTitle> map = this.bookingGroupContent;
            int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
            Map<String, HalfStackLinkRaw> map2 = this.links;
            return iHashCode3 + (map2 != null ? map2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PamPurchasedHalfStackRaw(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", bookingGroupContent=" + this.bookingGroupContent + ", links=" + this.links + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0002\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$StaticGeniePlusPurchaseBanner;", "", "copy", "", "copyAccessibility", "copyColor", "geniePlusAssetId", "rightCaretAssetId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCopy", "()Ljava/lang/String;", "getCopyAccessibility", "getCopyColor", "getGeniePlusAssetId", "getRightCaretAssetId", "component1", "component2", "component3", "component4", "component5", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class StaticGeniePlusPurchaseBanner {

        @Nullable
        private final String copy;

        @Nullable
        private final String copyAccessibility;

        @Nullable
        private final String copyColor;

        @Nullable
        private final String geniePlusAssetId;

        @Nullable
        private final String rightCaretAssetId;

        public StaticGeniePlusPurchaseBanner(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.copy = str;
            this.copyAccessibility = str2;
            this.copyColor = str3;
            this.geniePlusAssetId = str4;
            this.rightCaretAssetId = str5;
        }

        public static /* synthetic */ StaticGeniePlusPurchaseBanner copy$default(StaticGeniePlusPurchaseBanner staticGeniePlusPurchaseBanner, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = staticGeniePlusPurchaseBanner.copy;
            }
            if ((i & 2) != 0) {
                str2 = staticGeniePlusPurchaseBanner.copyAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = staticGeniePlusPurchaseBanner.copyColor;
            }
            if ((i & 8) != 0) {
                str4 = staticGeniePlusPurchaseBanner.geniePlusAssetId;
            }
            if ((i & 16) != 0) {
                str5 = staticGeniePlusPurchaseBanner.rightCaretAssetId;
            }
            String str6 = str5;
            String str7 = str3;
            return staticGeniePlusPurchaseBanner.copy(str, str2, str7, str4, str6);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCopy() {
            return this.copy;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCopyAccessibility() {
            return this.copyAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCopyColor() {
            return this.copyColor;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getGeniePlusAssetId() {
            return this.geniePlusAssetId;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getRightCaretAssetId() {
            return this.rightCaretAssetId;
        }

        @NotNull
        public final StaticGeniePlusPurchaseBanner copy(@Nullable String copy, @Nullable String copyAccessibility, @Nullable String copyColor, @Nullable String geniePlusAssetId, @Nullable String rightCaretAssetId) {
            return new StaticGeniePlusPurchaseBanner(copy, copyAccessibility, copyColor, geniePlusAssetId, rightCaretAssetId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StaticGeniePlusPurchaseBanner)) {
                return false;
            }
            StaticGeniePlusPurchaseBanner staticGeniePlusPurchaseBanner = (StaticGeniePlusPurchaseBanner) other;
            return Intrinsics.areEqual(this.copy, staticGeniePlusPurchaseBanner.copy) && Intrinsics.areEqual(this.copyAccessibility, staticGeniePlusPurchaseBanner.copyAccessibility) && Intrinsics.areEqual(this.copyColor, staticGeniePlusPurchaseBanner.copyColor) && Intrinsics.areEqual(this.geniePlusAssetId, staticGeniePlusPurchaseBanner.geniePlusAssetId) && Intrinsics.areEqual(this.rightCaretAssetId, staticGeniePlusPurchaseBanner.rightCaretAssetId);
        }

        @Nullable
        public final String getCopy() {
            return this.copy;
        }

        @Nullable
        public final String getCopyAccessibility() {
            return this.copyAccessibility;
        }

        @Nullable
        public final String getCopyColor() {
            return this.copyColor;
        }

        @Nullable
        public final String getGeniePlusAssetId() {
            return this.geniePlusAssetId;
        }

        @Nullable
        public final String getRightCaretAssetId() {
            return this.rightCaretAssetId;
        }

        public int hashCode() {
            String str = this.copy;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.copyAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.copyColor;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.geniePlusAssetId;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.rightCaretAssetId;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "StaticGeniePlusPurchaseBanner(copy=" + this.copy + ", copyAccessibility=" + this.copyAccessibility + ", copyColor=" + this.copyColor + ", geniePlusAssetId=" + this.geniePlusAssetId + ", rightCaretAssetId=" + this.rightCaretAssetId + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J±\u0001\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u00067"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$TipBoardBannerStateContentRaw;", "", "geniePlusAssetId", "", "bannerCopy", "bannerCopyAccessibility", "bannerCopyColor", "drawerCopyMajor", "drawerCopyMajorAccessibility", "drawerCopyMinor", "drawerCopyMinorAccessibility", "ctaCopy", "ctaCopyAccessibility", "v2CtaCopy", "v2CtaCopyAccessibility", "ctaCopyColor", "rightCaretAssetId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGeniePlusAssetId", "()Ljava/lang/String;", "getBannerCopy", "getBannerCopyAccessibility", "getBannerCopyColor", "getDrawerCopyMajor", "getDrawerCopyMajorAccessibility", "getDrawerCopyMinor", "getDrawerCopyMinorAccessibility", "getCtaCopy", "getCtaCopyAccessibility", "getV2CtaCopy", "getV2CtaCopyAccessibility", "getCtaCopyColor", "getRightCaretAssetId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TipBoardBannerStateContentRaw {

        @Nullable
        private final String bannerCopy;

        @Nullable
        private final String bannerCopyAccessibility;

        @Nullable
        private final String bannerCopyColor;

        @Nullable
        private final String ctaCopy;

        @Nullable
        private final String ctaCopyAccessibility;

        @Nullable
        private final String ctaCopyColor;

        @Nullable
        private final String drawerCopyMajor;

        @Nullable
        private final String drawerCopyMajorAccessibility;

        @Nullable
        private final String drawerCopyMinor;

        @Nullable
        private final String drawerCopyMinorAccessibility;

        @Nullable
        private final String geniePlusAssetId;

        @Nullable
        private final String rightCaretAssetId;

        @Nullable
        private final String v2CtaCopy;

        @Nullable
        private final String v2CtaCopyAccessibility;

        public TipBoardBannerStateContentRaw(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14) {
            this.geniePlusAssetId = str;
            this.bannerCopy = str2;
            this.bannerCopyAccessibility = str3;
            this.bannerCopyColor = str4;
            this.drawerCopyMajor = str5;
            this.drawerCopyMajorAccessibility = str6;
            this.drawerCopyMinor = str7;
            this.drawerCopyMinorAccessibility = str8;
            this.ctaCopy = str9;
            this.ctaCopyAccessibility = str10;
            this.v2CtaCopy = str11;
            this.v2CtaCopyAccessibility = str12;
            this.ctaCopyColor = str13;
            this.rightCaretAssetId = str14;
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGeniePlusAssetId() {
            return this.geniePlusAssetId;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getCtaCopyAccessibility() {
            return this.ctaCopyAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getV2CtaCopy() {
            return this.v2CtaCopy;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getV2CtaCopyAccessibility() {
            return this.v2CtaCopyAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getCtaCopyColor() {
            return this.ctaCopyColor;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getRightCaretAssetId() {
            return this.rightCaretAssetId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBannerCopy() {
            return this.bannerCopy;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBannerCopyAccessibility() {
            return this.bannerCopyAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBannerCopyColor() {
            return this.bannerCopyColor;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDrawerCopyMajor() {
            return this.drawerCopyMajor;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getDrawerCopyMajorAccessibility() {
            return this.drawerCopyMajorAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getDrawerCopyMinor() {
            return this.drawerCopyMinor;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getDrawerCopyMinorAccessibility() {
            return this.drawerCopyMinorAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getCtaCopy() {
            return this.ctaCopy;
        }

        @NotNull
        public final TipBoardBannerStateContentRaw copy(@Nullable String geniePlusAssetId, @Nullable String bannerCopy, @Nullable String bannerCopyAccessibility, @Nullable String bannerCopyColor, @Nullable String drawerCopyMajor, @Nullable String drawerCopyMajorAccessibility, @Nullable String drawerCopyMinor, @Nullable String drawerCopyMinorAccessibility, @Nullable String ctaCopy, @Nullable String ctaCopyAccessibility, @Nullable String v2CtaCopy, @Nullable String v2CtaCopyAccessibility, @Nullable String ctaCopyColor, @Nullable String rightCaretAssetId) {
            return new TipBoardBannerStateContentRaw(geniePlusAssetId, bannerCopy, bannerCopyAccessibility, bannerCopyColor, drawerCopyMajor, drawerCopyMajorAccessibility, drawerCopyMinor, drawerCopyMinorAccessibility, ctaCopy, ctaCopyAccessibility, v2CtaCopy, v2CtaCopyAccessibility, ctaCopyColor, rightCaretAssetId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TipBoardBannerStateContentRaw)) {
                return false;
            }
            TipBoardBannerStateContentRaw tipBoardBannerStateContentRaw = (TipBoardBannerStateContentRaw) other;
            return Intrinsics.areEqual(this.geniePlusAssetId, tipBoardBannerStateContentRaw.geniePlusAssetId) && Intrinsics.areEqual(this.bannerCopy, tipBoardBannerStateContentRaw.bannerCopy) && Intrinsics.areEqual(this.bannerCopyAccessibility, tipBoardBannerStateContentRaw.bannerCopyAccessibility) && Intrinsics.areEqual(this.bannerCopyColor, tipBoardBannerStateContentRaw.bannerCopyColor) && Intrinsics.areEqual(this.drawerCopyMajor, tipBoardBannerStateContentRaw.drawerCopyMajor) && Intrinsics.areEqual(this.drawerCopyMajorAccessibility, tipBoardBannerStateContentRaw.drawerCopyMajorAccessibility) && Intrinsics.areEqual(this.drawerCopyMinor, tipBoardBannerStateContentRaw.drawerCopyMinor) && Intrinsics.areEqual(this.drawerCopyMinorAccessibility, tipBoardBannerStateContentRaw.drawerCopyMinorAccessibility) && Intrinsics.areEqual(this.ctaCopy, tipBoardBannerStateContentRaw.ctaCopy) && Intrinsics.areEqual(this.ctaCopyAccessibility, tipBoardBannerStateContentRaw.ctaCopyAccessibility) && Intrinsics.areEqual(this.v2CtaCopy, tipBoardBannerStateContentRaw.v2CtaCopy) && Intrinsics.areEqual(this.v2CtaCopyAccessibility, tipBoardBannerStateContentRaw.v2CtaCopyAccessibility) && Intrinsics.areEqual(this.ctaCopyColor, tipBoardBannerStateContentRaw.ctaCopyColor) && Intrinsics.areEqual(this.rightCaretAssetId, tipBoardBannerStateContentRaw.rightCaretAssetId);
        }

        @Nullable
        public final String getBannerCopy() {
            return this.bannerCopy;
        }

        @Nullable
        public final String getBannerCopyAccessibility() {
            return this.bannerCopyAccessibility;
        }

        @Nullable
        public final String getBannerCopyColor() {
            return this.bannerCopyColor;
        }

        @Nullable
        public final String getCtaCopy() {
            return this.ctaCopy;
        }

        @Nullable
        public final String getCtaCopyAccessibility() {
            return this.ctaCopyAccessibility;
        }

        @Nullable
        public final String getCtaCopyColor() {
            return this.ctaCopyColor;
        }

        @Nullable
        public final String getDrawerCopyMajor() {
            return this.drawerCopyMajor;
        }

        @Nullable
        public final String getDrawerCopyMajorAccessibility() {
            return this.drawerCopyMajorAccessibility;
        }

        @Nullable
        public final String getDrawerCopyMinor() {
            return this.drawerCopyMinor;
        }

        @Nullable
        public final String getDrawerCopyMinorAccessibility() {
            return this.drawerCopyMinorAccessibility;
        }

        @Nullable
        public final String getGeniePlusAssetId() {
            return this.geniePlusAssetId;
        }

        @Nullable
        public final String getRightCaretAssetId() {
            return this.rightCaretAssetId;
        }

        @Nullable
        public final String getV2CtaCopy() {
            return this.v2CtaCopy;
        }

        @Nullable
        public final String getV2CtaCopyAccessibility() {
            return this.v2CtaCopyAccessibility;
        }

        public int hashCode() {
            String str = this.geniePlusAssetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.bannerCopy;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.bannerCopyAccessibility;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.bannerCopyColor;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.drawerCopyMajor;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.drawerCopyMajorAccessibility;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.drawerCopyMinor;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.drawerCopyMinorAccessibility;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.ctaCopy;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.ctaCopyAccessibility;
            int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.v2CtaCopy;
            int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.v2CtaCopyAccessibility;
            int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
            String str13 = this.ctaCopyColor;
            int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
            String str14 = this.rightCaretAssetId;
            return iHashCode13 + (str14 != null ? str14.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TipBoardBannerStateContentRaw(geniePlusAssetId=" + this.geniePlusAssetId + ", bannerCopy=" + this.bannerCopy + ", bannerCopyAccessibility=" + this.bannerCopyAccessibility + ", bannerCopyColor=" + this.bannerCopyColor + ", drawerCopyMajor=" + this.drawerCopyMajor + ", drawerCopyMajorAccessibility=" + this.drawerCopyMajorAccessibility + ", drawerCopyMinor=" + this.drawerCopyMinor + ", drawerCopyMinorAccessibility=" + this.drawerCopyMinorAccessibility + ", ctaCopy=" + this.ctaCopy + ", ctaCopyAccessibility=" + this.ctaCopyAccessibility + ", v2CtaCopy=" + this.v2CtaCopy + ", v2CtaCopyAccessibility=" + this.v2CtaCopyAccessibility + ", ctaCopyColor=" + this.ctaCopyColor + ", rightCaretAssetId=" + this.rightCaretAssetId + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$TipBoardHalfStackContentRaw;", "", "flex", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$TipBoardHalfStackProductContentRaw;", "individual", "virtualQueue", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$TipBoardHalfStackProductContentRaw;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$TipBoardHalfStackProductContentRaw;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$TipBoardHalfStackProductContentRaw;)V", "getFlex", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$TipBoardHalfStackProductContentRaw;", "getIndividual", "getVirtualQueue", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TipBoardHalfStackContentRaw {

        @Nullable
        private final TipBoardHalfStackProductContentRaw flex;

        @Nullable
        private final TipBoardHalfStackProductContentRaw individual;

        @Nullable
        private final TipBoardHalfStackProductContentRaw virtualQueue;

        public TipBoardHalfStackContentRaw(@Nullable TipBoardHalfStackProductContentRaw tipBoardHalfStackProductContentRaw, @Nullable TipBoardHalfStackProductContentRaw tipBoardHalfStackProductContentRaw2, @Nullable TipBoardHalfStackProductContentRaw tipBoardHalfStackProductContentRaw3) {
            this.flex = tipBoardHalfStackProductContentRaw;
            this.individual = tipBoardHalfStackProductContentRaw2;
            this.virtualQueue = tipBoardHalfStackProductContentRaw3;
        }

        public static /* synthetic */ TipBoardHalfStackContentRaw copy$default(TipBoardHalfStackContentRaw tipBoardHalfStackContentRaw, TipBoardHalfStackProductContentRaw tipBoardHalfStackProductContentRaw, TipBoardHalfStackProductContentRaw tipBoardHalfStackProductContentRaw2, TipBoardHalfStackProductContentRaw tipBoardHalfStackProductContentRaw3, int i, Object obj) {
            if ((i & 1) != 0) {
                tipBoardHalfStackProductContentRaw = tipBoardHalfStackContentRaw.flex;
            }
            if ((i & 2) != 0) {
                tipBoardHalfStackProductContentRaw2 = tipBoardHalfStackContentRaw.individual;
            }
            if ((i & 4) != 0) {
                tipBoardHalfStackProductContentRaw3 = tipBoardHalfStackContentRaw.virtualQueue;
            }
            return tipBoardHalfStackContentRaw.copy(tipBoardHalfStackProductContentRaw, tipBoardHalfStackProductContentRaw2, tipBoardHalfStackProductContentRaw3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TipBoardHalfStackProductContentRaw getFlex() {
            return this.flex;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TipBoardHalfStackProductContentRaw getIndividual() {
            return this.individual;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TipBoardHalfStackProductContentRaw getVirtualQueue() {
            return this.virtualQueue;
        }

        @NotNull
        public final TipBoardHalfStackContentRaw copy(@Nullable TipBoardHalfStackProductContentRaw flex, @Nullable TipBoardHalfStackProductContentRaw individual, @Nullable TipBoardHalfStackProductContentRaw virtualQueue) {
            return new TipBoardHalfStackContentRaw(flex, individual, virtualQueue);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TipBoardHalfStackContentRaw)) {
                return false;
            }
            TipBoardHalfStackContentRaw tipBoardHalfStackContentRaw = (TipBoardHalfStackContentRaw) other;
            return Intrinsics.areEqual(this.flex, tipBoardHalfStackContentRaw.flex) && Intrinsics.areEqual(this.individual, tipBoardHalfStackContentRaw.individual) && Intrinsics.areEqual(this.virtualQueue, tipBoardHalfStackContentRaw.virtualQueue);
        }

        @Nullable
        public final TipBoardHalfStackProductContentRaw getFlex() {
            return this.flex;
        }

        @Nullable
        public final TipBoardHalfStackProductContentRaw getIndividual() {
            return this.individual;
        }

        @Nullable
        public final TipBoardHalfStackProductContentRaw getVirtualQueue() {
            return this.virtualQueue;
        }

        public int hashCode() {
            TipBoardHalfStackProductContentRaw tipBoardHalfStackProductContentRaw = this.flex;
            int iHashCode = (tipBoardHalfStackProductContentRaw == null ? 0 : tipBoardHalfStackProductContentRaw.hashCode()) * 31;
            TipBoardHalfStackProductContentRaw tipBoardHalfStackProductContentRaw2 = this.individual;
            int iHashCode2 = (iHashCode + (tipBoardHalfStackProductContentRaw2 == null ? 0 : tipBoardHalfStackProductContentRaw2.hashCode())) * 31;
            TipBoardHalfStackProductContentRaw tipBoardHalfStackProductContentRaw3 = this.virtualQueue;
            return iHashCode2 + (tipBoardHalfStackProductContentRaw3 != null ? tipBoardHalfStackProductContentRaw3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TipBoardHalfStackContentRaw(flex=" + this.flex + ", individual=" + this.individual + ", virtualQueue=" + this.virtualQueue + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$TipBoardHalfStackProductCTARaw;", "", "assetId", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "textAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getText", "getTextAccessibility", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TipBoardHalfStackProductCTARaw {

        @Nullable
        private final String assetId;

        @Nullable
        private final String text;

        @Nullable
        private final String textAccessibility;

        public TipBoardHalfStackProductCTARaw(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.assetId = str;
            this.text = str2;
            this.textAccessibility = str3;
        }

        public static /* synthetic */ TipBoardHalfStackProductCTARaw copy$default(TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = tipBoardHalfStackProductCTARaw.assetId;
            }
            if ((i & 2) != 0) {
                str2 = tipBoardHalfStackProductCTARaw.text;
            }
            if ((i & 4) != 0) {
                str3 = tipBoardHalfStackProductCTARaw.textAccessibility;
            }
            return tipBoardHalfStackProductCTARaw.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        @NotNull
        public final TipBoardHalfStackProductCTARaw copy(@Nullable String assetId, @Nullable String text, @Nullable String textAccessibility) {
            return new TipBoardHalfStackProductCTARaw(assetId, text, textAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TipBoardHalfStackProductCTARaw)) {
                return false;
            }
            TipBoardHalfStackProductCTARaw tipBoardHalfStackProductCTARaw = (TipBoardHalfStackProductCTARaw) other;
            return Intrinsics.areEqual(this.assetId, tipBoardHalfStackProductCTARaw.assetId) && Intrinsics.areEqual(this.text, tipBoardHalfStackProductCTARaw.text) && Intrinsics.areEqual(this.textAccessibility, tipBoardHalfStackProductCTARaw.textAccessibility);
        }

        @Nullable
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        @Nullable
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.text;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.textAccessibility;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TipBoardHalfStackProductCTARaw(assetId=" + this.assetId + ", text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÆ\u0003J#\u0010\u000b\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$TipBoardHalfStackProductContentRaw;", "", "states", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$TipBoardHalfStackProductCTARaw;", "<init>", "(Ljava/util/Map;)V", "getStates", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TipBoardHalfStackProductContentRaw {

        @Nullable
        private final Map<String, TipBoardHalfStackProductCTARaw> states;

        public TipBoardHalfStackProductContentRaw(@Nullable Map<String, TipBoardHalfStackProductCTARaw> map) {
            this.states = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TipBoardHalfStackProductContentRaw copy$default(TipBoardHalfStackProductContentRaw tipBoardHalfStackProductContentRaw, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = tipBoardHalfStackProductContentRaw.states;
            }
            return tipBoardHalfStackProductContentRaw.copy(map);
        }

        @Nullable
        public final Map<String, TipBoardHalfStackProductCTARaw> component1() {
            return this.states;
        }

        @NotNull
        public final TipBoardHalfStackProductContentRaw copy(@Nullable Map<String, TipBoardHalfStackProductCTARaw> states) {
            return new TipBoardHalfStackProductContentRaw(states);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TipBoardHalfStackProductContentRaw) && Intrinsics.areEqual(this.states, ((TipBoardHalfStackProductContentRaw) other).states);
        }

        @Nullable
        public final Map<String, TipBoardHalfStackProductCTARaw> getStates() {
            return this.states;
        }

        public int hashCode() {
            Map<String, TipBoardHalfStackProductCTARaw> map = this.states;
            if (map == null) {
                return 0;
            }
            return map.hashCode();
        }

        @NotNull
        public String toString() {
            return "TipBoardHalfStackProductContentRaw(states=" + this.states + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TipBoardContent(@Nullable Map<String, AccessibleCopy> map, @Nullable Map<String, AccessibleCopy> map2, @Nullable Map<String, EntitlementOfferGroup> map3, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable OnboardingSuggestionBox onboardingSuggestionBox, @Nullable Offer offer, @Nullable NextShowOffer nextShowOffer, @Nullable Offer offer2, @Nullable Offer offer3, @Nullable Offer offer4, @Nullable Offer offer5, @Nullable Offer offer6, @Nullable Offer offer7, @Nullable Map<String, OrionCmsTextWithIcon> map4, @Nullable Map<String, OrionCmsTextWithIcon> map5, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable ExperienceLoadingError experienceLoadingError, @Nullable BackToTopCta backToTopCta, @Nullable String str19, @Nullable String str20, @Nullable StaticGeniePlusPurchaseBanner staticGeniePlusPurchaseBanner, @Nullable StaticGeniePlusPurchaseBanner staticGeniePlusPurchaseBanner2, @Nullable StaticGeniePlusPurchaseBanner staticGeniePlusPurchaseBanner3, @Nullable StaticGeniePlusPurchaseBanner staticGeniePlusPurchaseBanner4, @Nullable Map<String, ? extends Map<String, TipBoardBannerStateContentRaw>> map6, @Nullable TipBoardHalfStackContentRaw tipBoardHalfStackContentRaw, @Nullable LightningLaneToggle lightningLaneToggle, @Nullable PamPurchasedHalfStackRaw pamPurchasedHalfStackRaw, @Nullable String str21, @Nullable String str22) {
        this.pullToRefreshStates = map;
        this.locationStates = map2;
        this.entitlementOfferGroups = map3;
        this.changeLocationCta = str;
        this.changeLocationCtaAccessibility = str2;
        this.editSelections = str3;
        this.editSelectionsAccessibility = str4;
        this.noPreferredExperiences = str5;
        this.noPreferredExperiencesAccessibility = str6;
        this.itemAccessibility = str7;
        this.loaderAccessibility = str8;
        this.loaderDescription = str9;
        this.loaderDescriptionAccessibility = str10;
        this.onboardingSuggestionBox = onboardingSuggestionBox;
        this.standByOffer = offer;
        this.nextShowOffer = nextShowOffer;
        this.virtualQueueOffer = offer2;
        this.eaOffer = offer3;
        this.flexOffer = offer4;
        this.mobileOrderOffer = offer5;
        this.walkUpOffer = offer6;
        this.reservationOffer = offer7;
        this.closedExperienceStates = map4;
        this.entitlements = map5;
        this.moreExperiencesSection = str11;
        this.moreExperiencesSectionAccessibility = str12;
        this.unavailableExperiencesSection = str13;
        this.unavailableExperiencesSectionAccessibility = str14;
        this.noExperiencesAvailableAtLocation = str15;
        this.noExperiencesAvailableAtLocationAccessibility = str16;
        this.legalDisclaimer = str17;
        this.legalDisclaimerAccessibility = str18;
        this.experienceLoadingFailedError = experienceLoadingError;
        this.backToTopCta = backToTopCta;
        this.changeLocationModalTitle = str19;
        this.changeLocationModalTitleAccessibility = str20;
        this.staticGeniePlusPurchaseBanner = staticGeniePlusPurchaseBanner;
        this.bannerGeniePlusNotPurchased = staticGeniePlusPurchaseBanner2;
        this.bannerGeniePlusNotPurchasedWithPrice = staticGeniePlusPurchaseBanner3;
        this.bannerGeniePlusNotPurchasedUnavailable = staticGeniePlusPurchaseBanner4;
        this.tipBoardGeniePlusBannerStates = map6;
        this.halfStack = tipBoardHalfStackContentRaw;
        this.lightningLaneToggle = lightningLaneToggle;
        this.pamPurchasedHalfStack = pamPurchasedHalfStackRaw;
        this.screenTitle = str21;
        this.screenTitleAccessibility = str22;
    }

    @Nullable
    public final Map<String, AccessibleCopy> component1() {
        return this.pullToRefreshStates;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getItemAccessibility() {
        return this.itemAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getLoaderAccessibility() {
        return this.loaderAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLoaderDescription() {
        return this.loaderDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getLoaderDescriptionAccessibility() {
        return this.loaderDescriptionAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final OnboardingSuggestionBox getOnboardingSuggestionBox() {
        return this.onboardingSuggestionBox;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Offer getStandByOffer() {
        return this.standByOffer;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final NextShowOffer getNextShowOffer() {
        return this.nextShowOffer;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Offer getVirtualQueueOffer() {
        return this.virtualQueueOffer;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Offer getEaOffer() {
        return this.eaOffer;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Offer getFlexOffer() {
        return this.flexOffer;
    }

    @Nullable
    public final Map<String, AccessibleCopy> component2() {
        return this.locationStates;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Offer getMobileOrderOffer() {
        return this.mobileOrderOffer;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Offer getWalkUpOffer() {
        return this.walkUpOffer;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Offer getReservationOffer() {
        return this.reservationOffer;
    }

    @Nullable
    public final Map<String, OrionCmsTextWithIcon> component23() {
        return this.closedExperienceStates;
    }

    @Nullable
    public final Map<String, OrionCmsTextWithIcon> component24() {
        return this.entitlements;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getMoreExperiencesSection() {
        return this.moreExperiencesSection;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getMoreExperiencesSectionAccessibility() {
        return this.moreExperiencesSectionAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getUnavailableExperiencesSection() {
        return this.unavailableExperiencesSection;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getUnavailableExperiencesSectionAccessibility() {
        return this.unavailableExperiencesSectionAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getNoExperiencesAvailableAtLocation() {
        return this.noExperiencesAvailableAtLocation;
    }

    @Nullable
    public final Map<String, EntitlementOfferGroup> component3() {
        return this.entitlementOfferGroups;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getNoExperiencesAvailableAtLocationAccessibility() {
        return this.noExperiencesAvailableAtLocationAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    @Nullable
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getLegalDisclaimerAccessibility() {
        return this.legalDisclaimerAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component33, reason: from getter */
    public final ExperienceLoadingError getExperienceLoadingFailedError() {
        return this.experienceLoadingFailedError;
    }

    @Nullable
    /* JADX INFO: renamed from: component34, reason: from getter */
    public final BackToTopCta getBackToTopCta() {
        return this.backToTopCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getChangeLocationModalTitle() {
        return this.changeLocationModalTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getChangeLocationModalTitleAccessibility() {
        return this.changeLocationModalTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component37, reason: from getter */
    public final StaticGeniePlusPurchaseBanner getStaticGeniePlusPurchaseBanner() {
        return this.staticGeniePlusPurchaseBanner;
    }

    @Nullable
    /* JADX INFO: renamed from: component38, reason: from getter */
    public final StaticGeniePlusPurchaseBanner getBannerGeniePlusNotPurchased() {
        return this.bannerGeniePlusNotPurchased;
    }

    @Nullable
    /* JADX INFO: renamed from: component39, reason: from getter */
    public final StaticGeniePlusPurchaseBanner getBannerGeniePlusNotPurchasedWithPrice() {
        return this.bannerGeniePlusNotPurchasedWithPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getChangeLocationCta() {
        return this.changeLocationCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component40, reason: from getter */
    public final StaticGeniePlusPurchaseBanner getBannerGeniePlusNotPurchasedUnavailable() {
        return this.bannerGeniePlusNotPurchasedUnavailable;
    }

    @Nullable
    public final Map<String, Map<String, TipBoardBannerStateContentRaw>> component41() {
        return this.tipBoardGeniePlusBannerStates;
    }

    @Nullable
    /* JADX INFO: renamed from: component42, reason: from getter */
    public final TipBoardHalfStackContentRaw getHalfStack() {
        return this.halfStack;
    }

    @Nullable
    /* JADX INFO: renamed from: component43, reason: from getter */
    public final LightningLaneToggle getLightningLaneToggle() {
        return this.lightningLaneToggle;
    }

    @Nullable
    /* JADX INFO: renamed from: component44, reason: from getter */
    public final PamPurchasedHalfStackRaw getPamPurchasedHalfStack() {
        return this.pamPurchasedHalfStack;
    }

    @Nullable
    /* JADX INFO: renamed from: component45, reason: from getter */
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component46, reason: from getter */
    public final String getScreenTitleAccessibility() {
        return this.screenTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getChangeLocationCtaAccessibility() {
        return this.changeLocationCtaAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEditSelections() {
        return this.editSelections;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEditSelectionsAccessibility() {
        return this.editSelectionsAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNoPreferredExperiences() {
        return this.noPreferredExperiences;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNoPreferredExperiencesAccessibility() {
        return this.noPreferredExperiencesAccessibility;
    }

    @NotNull
    public final TipBoardContent copy(@Nullable Map<String, AccessibleCopy> pullToRefreshStates, @Nullable Map<String, AccessibleCopy> locationStates, @Nullable Map<String, EntitlementOfferGroup> entitlementOfferGroups, @Nullable String changeLocationCta, @Nullable String changeLocationCtaAccessibility, @Nullable String editSelections, @Nullable String editSelectionsAccessibility, @Nullable String noPreferredExperiences, @Nullable String noPreferredExperiencesAccessibility, @Nullable String itemAccessibility, @Nullable String loaderAccessibility, @Nullable String loaderDescription, @Nullable String loaderDescriptionAccessibility, @Nullable OnboardingSuggestionBox onboardingSuggestionBox, @Nullable Offer standByOffer, @Nullable NextShowOffer nextShowOffer, @Nullable Offer virtualQueueOffer, @Nullable Offer eaOffer, @Nullable Offer flexOffer, @Nullable Offer mobileOrderOffer, @Nullable Offer walkUpOffer, @Nullable Offer reservationOffer, @Nullable Map<String, OrionCmsTextWithIcon> closedExperienceStates, @Nullable Map<String, OrionCmsTextWithIcon> entitlements, @Nullable String moreExperiencesSection, @Nullable String moreExperiencesSectionAccessibility, @Nullable String unavailableExperiencesSection, @Nullable String unavailableExperiencesSectionAccessibility, @Nullable String noExperiencesAvailableAtLocation, @Nullable String noExperiencesAvailableAtLocationAccessibility, @Nullable String legalDisclaimer, @Nullable String legalDisclaimerAccessibility, @Nullable ExperienceLoadingError experienceLoadingFailedError, @Nullable BackToTopCta backToTopCta, @Nullable String changeLocationModalTitle, @Nullable String changeLocationModalTitleAccessibility, @Nullable StaticGeniePlusPurchaseBanner staticGeniePlusPurchaseBanner, @Nullable StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchased, @Nullable StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchasedWithPrice, @Nullable StaticGeniePlusPurchaseBanner bannerGeniePlusNotPurchasedUnavailable, @Nullable Map<String, ? extends Map<String, TipBoardBannerStateContentRaw>> tipBoardGeniePlusBannerStates, @Nullable TipBoardHalfStackContentRaw halfStack, @Nullable LightningLaneToggle lightningLaneToggle, @Nullable PamPurchasedHalfStackRaw pamPurchasedHalfStack, @Nullable String screenTitle, @Nullable String screenTitleAccessibility) {
        return new TipBoardContent(pullToRefreshStates, locationStates, entitlementOfferGroups, changeLocationCta, changeLocationCtaAccessibility, editSelections, editSelectionsAccessibility, noPreferredExperiences, noPreferredExperiencesAccessibility, itemAccessibility, loaderAccessibility, loaderDescription, loaderDescriptionAccessibility, onboardingSuggestionBox, standByOffer, nextShowOffer, virtualQueueOffer, eaOffer, flexOffer, mobileOrderOffer, walkUpOffer, reservationOffer, closedExperienceStates, entitlements, moreExperiencesSection, moreExperiencesSectionAccessibility, unavailableExperiencesSection, unavailableExperiencesSectionAccessibility, noExperiencesAvailableAtLocation, noExperiencesAvailableAtLocationAccessibility, legalDisclaimer, legalDisclaimerAccessibility, experienceLoadingFailedError, backToTopCta, changeLocationModalTitle, changeLocationModalTitleAccessibility, staticGeniePlusPurchaseBanner, bannerGeniePlusNotPurchased, bannerGeniePlusNotPurchasedWithPrice, bannerGeniePlusNotPurchasedUnavailable, tipBoardGeniePlusBannerStates, halfStack, lightningLaneToggle, pamPurchasedHalfStack, screenTitle, screenTitleAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TipBoardContent)) {
            return false;
        }
        TipBoardContent tipBoardContent = (TipBoardContent) other;
        return Intrinsics.areEqual(this.pullToRefreshStates, tipBoardContent.pullToRefreshStates) && Intrinsics.areEqual(this.locationStates, tipBoardContent.locationStates) && Intrinsics.areEqual(this.entitlementOfferGroups, tipBoardContent.entitlementOfferGroups) && Intrinsics.areEqual(this.changeLocationCta, tipBoardContent.changeLocationCta) && Intrinsics.areEqual(this.changeLocationCtaAccessibility, tipBoardContent.changeLocationCtaAccessibility) && Intrinsics.areEqual(this.editSelections, tipBoardContent.editSelections) && Intrinsics.areEqual(this.editSelectionsAccessibility, tipBoardContent.editSelectionsAccessibility) && Intrinsics.areEqual(this.noPreferredExperiences, tipBoardContent.noPreferredExperiences) && Intrinsics.areEqual(this.noPreferredExperiencesAccessibility, tipBoardContent.noPreferredExperiencesAccessibility) && Intrinsics.areEqual(this.itemAccessibility, tipBoardContent.itemAccessibility) && Intrinsics.areEqual(this.loaderAccessibility, tipBoardContent.loaderAccessibility) && Intrinsics.areEqual(this.loaderDescription, tipBoardContent.loaderDescription) && Intrinsics.areEqual(this.loaderDescriptionAccessibility, tipBoardContent.loaderDescriptionAccessibility) && Intrinsics.areEqual(this.onboardingSuggestionBox, tipBoardContent.onboardingSuggestionBox) && Intrinsics.areEqual(this.standByOffer, tipBoardContent.standByOffer) && Intrinsics.areEqual(this.nextShowOffer, tipBoardContent.nextShowOffer) && Intrinsics.areEqual(this.virtualQueueOffer, tipBoardContent.virtualQueueOffer) && Intrinsics.areEqual(this.eaOffer, tipBoardContent.eaOffer) && Intrinsics.areEqual(this.flexOffer, tipBoardContent.flexOffer) && Intrinsics.areEqual(this.mobileOrderOffer, tipBoardContent.mobileOrderOffer) && Intrinsics.areEqual(this.walkUpOffer, tipBoardContent.walkUpOffer) && Intrinsics.areEqual(this.reservationOffer, tipBoardContent.reservationOffer) && Intrinsics.areEqual(this.closedExperienceStates, tipBoardContent.closedExperienceStates) && Intrinsics.areEqual(this.entitlements, tipBoardContent.entitlements) && Intrinsics.areEqual(this.moreExperiencesSection, tipBoardContent.moreExperiencesSection) && Intrinsics.areEqual(this.moreExperiencesSectionAccessibility, tipBoardContent.moreExperiencesSectionAccessibility) && Intrinsics.areEqual(this.unavailableExperiencesSection, tipBoardContent.unavailableExperiencesSection) && Intrinsics.areEqual(this.unavailableExperiencesSectionAccessibility, tipBoardContent.unavailableExperiencesSectionAccessibility) && Intrinsics.areEqual(this.noExperiencesAvailableAtLocation, tipBoardContent.noExperiencesAvailableAtLocation) && Intrinsics.areEqual(this.noExperiencesAvailableAtLocationAccessibility, tipBoardContent.noExperiencesAvailableAtLocationAccessibility) && Intrinsics.areEqual(this.legalDisclaimer, tipBoardContent.legalDisclaimer) && Intrinsics.areEqual(this.legalDisclaimerAccessibility, tipBoardContent.legalDisclaimerAccessibility) && Intrinsics.areEqual(this.experienceLoadingFailedError, tipBoardContent.experienceLoadingFailedError) && Intrinsics.areEqual(this.backToTopCta, tipBoardContent.backToTopCta) && Intrinsics.areEqual(this.changeLocationModalTitle, tipBoardContent.changeLocationModalTitle) && Intrinsics.areEqual(this.changeLocationModalTitleAccessibility, tipBoardContent.changeLocationModalTitleAccessibility) && Intrinsics.areEqual(this.staticGeniePlusPurchaseBanner, tipBoardContent.staticGeniePlusPurchaseBanner) && Intrinsics.areEqual(this.bannerGeniePlusNotPurchased, tipBoardContent.bannerGeniePlusNotPurchased) && Intrinsics.areEqual(this.bannerGeniePlusNotPurchasedWithPrice, tipBoardContent.bannerGeniePlusNotPurchasedWithPrice) && Intrinsics.areEqual(this.bannerGeniePlusNotPurchasedUnavailable, tipBoardContent.bannerGeniePlusNotPurchasedUnavailable) && Intrinsics.areEqual(this.tipBoardGeniePlusBannerStates, tipBoardContent.tipBoardGeniePlusBannerStates) && Intrinsics.areEqual(this.halfStack, tipBoardContent.halfStack) && Intrinsics.areEqual(this.lightningLaneToggle, tipBoardContent.lightningLaneToggle) && Intrinsics.areEqual(this.pamPurchasedHalfStack, tipBoardContent.pamPurchasedHalfStack) && Intrinsics.areEqual(this.screenTitle, tipBoardContent.screenTitle) && Intrinsics.areEqual(this.screenTitleAccessibility, tipBoardContent.screenTitleAccessibility);
    }

    @Nullable
    public final BackToTopCta getBackToTopCta() {
        return this.backToTopCta;
    }

    @Nullable
    public final StaticGeniePlusPurchaseBanner getBannerGeniePlusNotPurchased() {
        return this.bannerGeniePlusNotPurchased;
    }

    @Nullable
    public final StaticGeniePlusPurchaseBanner getBannerGeniePlusNotPurchasedUnavailable() {
        return this.bannerGeniePlusNotPurchasedUnavailable;
    }

    @Nullable
    public final StaticGeniePlusPurchaseBanner getBannerGeniePlusNotPurchasedWithPrice() {
        return this.bannerGeniePlusNotPurchasedWithPrice;
    }

    @Nullable
    public final String getChangeLocationCta() {
        return this.changeLocationCta;
    }

    @Nullable
    public final String getChangeLocationCtaAccessibility() {
        return this.changeLocationCtaAccessibility;
    }

    @Nullable
    public final String getChangeLocationModalTitle() {
        return this.changeLocationModalTitle;
    }

    @Nullable
    public final String getChangeLocationModalTitleAccessibility() {
        return this.changeLocationModalTitleAccessibility;
    }

    @Nullable
    public final Map<String, OrionCmsTextWithIcon> getClosedExperienceStates() {
        return this.closedExperienceStates;
    }

    @Nullable
    public final Offer getEaOffer() {
        return this.eaOffer;
    }

    @Nullable
    public final String getEditSelections() {
        return this.editSelections;
    }

    @Nullable
    public final String getEditSelectionsAccessibility() {
        return this.editSelectionsAccessibility;
    }

    @Nullable
    public final Map<String, EntitlementOfferGroup> getEntitlementOfferGroups() {
        return this.entitlementOfferGroups;
    }

    @Nullable
    public final Map<String, OrionCmsTextWithIcon> getEntitlements() {
        return this.entitlements;
    }

    @Nullable
    public final ExperienceLoadingError getExperienceLoadingFailedError() {
        return this.experienceLoadingFailedError;
    }

    @Nullable
    public final Offer getFlexOffer() {
        return this.flexOffer;
    }

    @Nullable
    public final TipBoardHalfStackContentRaw getHalfStack() {
        return this.halfStack;
    }

    @Nullable
    public final String getItemAccessibility() {
        return this.itemAccessibility;
    }

    @Nullable
    public final String getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    @Nullable
    public final String getLegalDisclaimerAccessibility() {
        return this.legalDisclaimerAccessibility;
    }

    @Nullable
    public final LightningLaneToggle getLightningLaneToggle() {
        return this.lightningLaneToggle;
    }

    @Nullable
    public final String getLoaderAccessibility() {
        return this.loaderAccessibility;
    }

    @Nullable
    public final String getLoaderDescription() {
        return this.loaderDescription;
    }

    @Nullable
    public final String getLoaderDescriptionAccessibility() {
        return this.loaderDescriptionAccessibility;
    }

    @Nullable
    public final Map<String, AccessibleCopy> getLocationStates() {
        return this.locationStates;
    }

    @Nullable
    public final Offer getMobileOrderOffer() {
        return this.mobileOrderOffer;
    }

    @Nullable
    public final String getMoreExperiencesSection() {
        return this.moreExperiencesSection;
    }

    @Nullable
    public final String getMoreExperiencesSectionAccessibility() {
        return this.moreExperiencesSectionAccessibility;
    }

    @Nullable
    public final NextShowOffer getNextShowOffer() {
        return this.nextShowOffer;
    }

    @Nullable
    public final String getNoExperiencesAvailableAtLocation() {
        return this.noExperiencesAvailableAtLocation;
    }

    @Nullable
    public final String getNoExperiencesAvailableAtLocationAccessibility() {
        return this.noExperiencesAvailableAtLocationAccessibility;
    }

    @Nullable
    public final String getNoPreferredExperiences() {
        return this.noPreferredExperiences;
    }

    @Nullable
    public final String getNoPreferredExperiencesAccessibility() {
        return this.noPreferredExperiencesAccessibility;
    }

    @Nullable
    public final OnboardingSuggestionBox getOnboardingSuggestionBox() {
        return this.onboardingSuggestionBox;
    }

    @Nullable
    public final PamPurchasedHalfStackRaw getPamPurchasedHalfStack() {
        return this.pamPurchasedHalfStack;
    }

    @Nullable
    public final Map<String, AccessibleCopy> getPullToRefreshStates() {
        return this.pullToRefreshStates;
    }

    @Nullable
    public final Offer getReservationOffer() {
        return this.reservationOffer;
    }

    @Nullable
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    public final String getScreenTitleAccessibility() {
        return this.screenTitleAccessibility;
    }

    @Nullable
    public final Offer getStandByOffer() {
        return this.standByOffer;
    }

    @Nullable
    public final StaticGeniePlusPurchaseBanner getStaticGeniePlusPurchaseBanner() {
        return this.staticGeniePlusPurchaseBanner;
    }

    @Nullable
    public final Map<String, Map<String, TipBoardBannerStateContentRaw>> getTipBoardGeniePlusBannerStates() {
        return this.tipBoardGeniePlusBannerStates;
    }

    @Nullable
    public final String getUnavailableExperiencesSection() {
        return this.unavailableExperiencesSection;
    }

    @Nullable
    public final String getUnavailableExperiencesSectionAccessibility() {
        return this.unavailableExperiencesSectionAccessibility;
    }

    @Nullable
    public final Offer getVirtualQueueOffer() {
        return this.virtualQueueOffer;
    }

    @Nullable
    public final Offer getWalkUpOffer() {
        return this.walkUpOffer;
    }

    public int hashCode() {
        Map<String, AccessibleCopy> map = this.pullToRefreshStates;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, AccessibleCopy> map2 = this.locationStates;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, EntitlementOfferGroup> map3 = this.entitlementOfferGroups;
        int iHashCode3 = (iHashCode2 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str = this.changeLocationCta;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.changeLocationCtaAccessibility;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.editSelections;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.editSelectionsAccessibility;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.noPreferredExperiences;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.noPreferredExperiencesAccessibility;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.itemAccessibility;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.loaderAccessibility;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.loaderDescription;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.loaderDescriptionAccessibility;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        OnboardingSuggestionBox onboardingSuggestionBox = this.onboardingSuggestionBox;
        int iHashCode14 = (iHashCode13 + (onboardingSuggestionBox == null ? 0 : onboardingSuggestionBox.hashCode())) * 31;
        Offer offer = this.standByOffer;
        int iHashCode15 = (iHashCode14 + (offer == null ? 0 : offer.hashCode())) * 31;
        NextShowOffer nextShowOffer = this.nextShowOffer;
        int iHashCode16 = (iHashCode15 + (nextShowOffer == null ? 0 : nextShowOffer.hashCode())) * 31;
        Offer offer2 = this.virtualQueueOffer;
        int iHashCode17 = (iHashCode16 + (offer2 == null ? 0 : offer2.hashCode())) * 31;
        Offer offer3 = this.eaOffer;
        int iHashCode18 = (iHashCode17 + (offer3 == null ? 0 : offer3.hashCode())) * 31;
        Offer offer4 = this.flexOffer;
        int iHashCode19 = (iHashCode18 + (offer4 == null ? 0 : offer4.hashCode())) * 31;
        Offer offer5 = this.mobileOrderOffer;
        int iHashCode20 = (iHashCode19 + (offer5 == null ? 0 : offer5.hashCode())) * 31;
        Offer offer6 = this.walkUpOffer;
        int iHashCode21 = (iHashCode20 + (offer6 == null ? 0 : offer6.hashCode())) * 31;
        Offer offer7 = this.reservationOffer;
        int iHashCode22 = (iHashCode21 + (offer7 == null ? 0 : offer7.hashCode())) * 31;
        Map<String, OrionCmsTextWithIcon> map4 = this.closedExperienceStates;
        int iHashCode23 = (iHashCode22 + (map4 == null ? 0 : map4.hashCode())) * 31;
        Map<String, OrionCmsTextWithIcon> map5 = this.entitlements;
        int iHashCode24 = (iHashCode23 + (map5 == null ? 0 : map5.hashCode())) * 31;
        String str11 = this.moreExperiencesSection;
        int iHashCode25 = (iHashCode24 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.moreExperiencesSectionAccessibility;
        int iHashCode26 = (iHashCode25 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.unavailableExperiencesSection;
        int iHashCode27 = (iHashCode26 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.unavailableExperiencesSectionAccessibility;
        int iHashCode28 = (iHashCode27 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.noExperiencesAvailableAtLocation;
        int iHashCode29 = (iHashCode28 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.noExperiencesAvailableAtLocationAccessibility;
        int iHashCode30 = (iHashCode29 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.legalDisclaimer;
        int iHashCode31 = (iHashCode30 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.legalDisclaimerAccessibility;
        int iHashCode32 = (iHashCode31 + (str18 == null ? 0 : str18.hashCode())) * 31;
        ExperienceLoadingError experienceLoadingError = this.experienceLoadingFailedError;
        int iHashCode33 = (iHashCode32 + (experienceLoadingError == null ? 0 : experienceLoadingError.hashCode())) * 31;
        BackToTopCta backToTopCta = this.backToTopCta;
        int iHashCode34 = (iHashCode33 + (backToTopCta == null ? 0 : backToTopCta.hashCode())) * 31;
        String str19 = this.changeLocationModalTitle;
        int iHashCode35 = (iHashCode34 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.changeLocationModalTitleAccessibility;
        int iHashCode36 = (iHashCode35 + (str20 == null ? 0 : str20.hashCode())) * 31;
        StaticGeniePlusPurchaseBanner staticGeniePlusPurchaseBanner = this.staticGeniePlusPurchaseBanner;
        int iHashCode37 = (iHashCode36 + (staticGeniePlusPurchaseBanner == null ? 0 : staticGeniePlusPurchaseBanner.hashCode())) * 31;
        StaticGeniePlusPurchaseBanner staticGeniePlusPurchaseBanner2 = this.bannerGeniePlusNotPurchased;
        int iHashCode38 = (iHashCode37 + (staticGeniePlusPurchaseBanner2 == null ? 0 : staticGeniePlusPurchaseBanner2.hashCode())) * 31;
        StaticGeniePlusPurchaseBanner staticGeniePlusPurchaseBanner3 = this.bannerGeniePlusNotPurchasedWithPrice;
        int iHashCode39 = (iHashCode38 + (staticGeniePlusPurchaseBanner3 == null ? 0 : staticGeniePlusPurchaseBanner3.hashCode())) * 31;
        StaticGeniePlusPurchaseBanner staticGeniePlusPurchaseBanner4 = this.bannerGeniePlusNotPurchasedUnavailable;
        int iHashCode40 = (iHashCode39 + (staticGeniePlusPurchaseBanner4 == null ? 0 : staticGeniePlusPurchaseBanner4.hashCode())) * 31;
        Map<String, Map<String, TipBoardBannerStateContentRaw>> map6 = this.tipBoardGeniePlusBannerStates;
        int iHashCode41 = (iHashCode40 + (map6 == null ? 0 : map6.hashCode())) * 31;
        TipBoardHalfStackContentRaw tipBoardHalfStackContentRaw = this.halfStack;
        int iHashCode42 = (iHashCode41 + (tipBoardHalfStackContentRaw == null ? 0 : tipBoardHalfStackContentRaw.hashCode())) * 31;
        LightningLaneToggle lightningLaneToggle = this.lightningLaneToggle;
        int iHashCode43 = (iHashCode42 + (lightningLaneToggle == null ? 0 : lightningLaneToggle.hashCode())) * 31;
        PamPurchasedHalfStackRaw pamPurchasedHalfStackRaw = this.pamPurchasedHalfStack;
        int iHashCode44 = (iHashCode43 + (pamPurchasedHalfStackRaw == null ? 0 : pamPurchasedHalfStackRaw.hashCode())) * 31;
        String str21 = this.screenTitle;
        int iHashCode45 = (iHashCode44 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.screenTitleAccessibility;
        return iHashCode45 + (str22 != null ? str22.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        return this.legalDisclaimer != null ? MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE : new MagicAccessDocumentValidation.ValidationResult.Failed("legalDisclaimer");
    }

    @NotNull
    public String toString() {
        return "TipBoardContent(pullToRefreshStates=" + this.pullToRefreshStates + ", locationStates=" + this.locationStates + ", entitlementOfferGroups=" + this.entitlementOfferGroups + ", changeLocationCta=" + this.changeLocationCta + ", changeLocationCtaAccessibility=" + this.changeLocationCtaAccessibility + ", editSelections=" + this.editSelections + ", editSelectionsAccessibility=" + this.editSelectionsAccessibility + ", noPreferredExperiences=" + this.noPreferredExperiences + ", noPreferredExperiencesAccessibility=" + this.noPreferredExperiencesAccessibility + ", itemAccessibility=" + this.itemAccessibility + ", loaderAccessibility=" + this.loaderAccessibility + ", loaderDescription=" + this.loaderDescription + ", loaderDescriptionAccessibility=" + this.loaderDescriptionAccessibility + ", onboardingSuggestionBox=" + this.onboardingSuggestionBox + ", standByOffer=" + this.standByOffer + ", nextShowOffer=" + this.nextShowOffer + ", virtualQueueOffer=" + this.virtualQueueOffer + ", eaOffer=" + this.eaOffer + ", flexOffer=" + this.flexOffer + ", mobileOrderOffer=" + this.mobileOrderOffer + ", walkUpOffer=" + this.walkUpOffer + ", reservationOffer=" + this.reservationOffer + ", closedExperienceStates=" + this.closedExperienceStates + ", entitlements=" + this.entitlements + ", moreExperiencesSection=" + this.moreExperiencesSection + ", moreExperiencesSectionAccessibility=" + this.moreExperiencesSectionAccessibility + ", unavailableExperiencesSection=" + this.unavailableExperiencesSection + ", unavailableExperiencesSectionAccessibility=" + this.unavailableExperiencesSectionAccessibility + ", noExperiencesAvailableAtLocation=" + this.noExperiencesAvailableAtLocation + ", noExperiencesAvailableAtLocationAccessibility=" + this.noExperiencesAvailableAtLocationAccessibility + ", legalDisclaimer=" + this.legalDisclaimer + ", legalDisclaimerAccessibility=" + this.legalDisclaimerAccessibility + ", experienceLoadingFailedError=" + this.experienceLoadingFailedError + ", backToTopCta=" + this.backToTopCta + ", changeLocationModalTitle=" + this.changeLocationModalTitle + ", changeLocationModalTitleAccessibility=" + this.changeLocationModalTitleAccessibility + ", staticGeniePlusPurchaseBanner=" + this.staticGeniePlusPurchaseBanner + ", bannerGeniePlusNotPurchased=" + this.bannerGeniePlusNotPurchased + ", bannerGeniePlusNotPurchasedWithPrice=" + this.bannerGeniePlusNotPurchasedWithPrice + ", bannerGeniePlusNotPurchasedUnavailable=" + this.bannerGeniePlusNotPurchasedUnavailable + ", tipBoardGeniePlusBannerStates=" + this.tipBoardGeniePlusBannerStates + ", halfStack=" + this.halfStack + ", lightningLaneToggle=" + this.lightningLaneToggle + ", pamPurchasedHalfStack=" + this.pamPurchasedHalfStack + ", screenTitle=" + this.screenTitle + ", screenTitleAccessibility=" + this.screenTitleAccessibility + ")";
    }
}
