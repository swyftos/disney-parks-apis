package com.disney.wdpro.photopasslib.analytics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0003\b«\u0001\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008b\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008c\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008e\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0092\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0093\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0094\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0095\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0096\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0097\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0098\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0099\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009a\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009b\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009c\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009d\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009e\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009f\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010 \u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¡\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¢\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010£\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¤\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¥\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¦\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010§\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¨\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010©\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ª\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010«\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¬\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u00ad\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010®\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¯\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006°\u0001"}, d2 = {"Lcom/disney/wdpro/photopasslib/analytics/AnalyticsTrackActions;", "", "<init>", "()V", "LINK_CATEGORY", "", "ENTRY_METHOD", "VIEW_TYPE", "PHOTOPASS_CATEGORY", "PHOTOPASS_GALLERY", "PHOTOPASS_LINK_CATEGORY", "LINKING", "LINKING_ENTRY_METHOD_SCAN", "LINKING_ENTRY_METHOD_MANUAL", "TRACK_GALLERY_2UP", "PHOTO_PASS_PHOTO_DETAIL", "PHOTO_PASS_LEGACY_CONFIRMATION", "PHOTOPASS_AR_PLUS", "PHOTOPASS_AR_PLUS_CAMERA", "ACTION_BACK", "ACTION_CONTINUE", "ACTION_LEAVE_MEMORY", "ACTION_AR_PLUS_SHARE_PHOTO", "ACTION_AR_PLUS_SAVE_PHOTO", "ACTION_AR_PLUS_BACK", "STATE_AR_PLUS_LAL_PREVIEW", "PHOTO_PASS_LEGACY_GALLERY", "PHOTO_PASS_SHARE_LEGACY", "STATE_PHOTO_PASS_LEGACY_NOT_IN_MK", "STATE_AR_PLUS_LAL_LINK_PHOTOS", "STATE_AR_PLUS_LAL_EXPLORE", "STATE_AR_PLUS_LAL_CAMERA_LENS", "STATE_AR_PLUS_LAL_CAMERA", "STATE_AR_PLUS_CAMERA_EXPLORE_LENSES", "STATE_AR_PLUS_CAMERA_GENIE", "STATE_AR_PLUS_CAMERA_GENIE_LEARN_MORE", "STATE_AR_PLUS_CAMERA_SINGLE_LENS", "AR_PLUS_LENS_USAGE_SEPARATOR", "AR_PLUS_LENS_ANALYTICS_GATED", "AR_PLUS_LENS_ANALYTICS_UNGATED", "AR_PLUS_LENS_ANALYTICS_GENIE", "AR_PLUS_LENS_ANALYTICS_LOCATION", "AR_PLUS_LENS_ANALYTICS_BIPA", "AR_PLUS_LENS_ANALYTICS_CONSENT", "AR_PLUS_LENS_MORE_INFO", "AR_PLUS_CLOSE", "AR_PLUS_FLASH", "AR_PLUS_CHANGE_CAMERA", "AR_PLUS_GRID", "AR_PLUS_GET_GENIE", "AR_PLUS_PREVIEW_LENS_ID", "AR_PLUS_GET_GENIE_RESTRICTIONS", "AR_PLUS_GENIE_CLOSE", "PHOTO_PASS_LEGACY_GALLERY_LOCATION", "PHOTO_PASS_LEGACY_GALLERY_LINK", "PHOTO_PASS_LEGACY_GALLERY_DISNEY", "PHOTO_PASS_LEGACY_NO_PHOTOS", "PHOTO_PASS_LEGACY_PHOTOS_UNAVAILABLE", "PHOTO_PASS_MY_PHOTOS", "PHOTO_PASS_DISNEY_PHOTOS", "ACTION_PHOTOPASS_EDU_MODAL_DISMISS", "ACTION_PHOTOPASS_EDU_MODAL_OPEN", "ACTION_PHOTOPASS_LEGACY_LINK_COMPLETE", "ACTION_PHOTOPASS_LEGACY_LINK_CLOSE", "ACTION_PHOTOPASS_LEGACY_DISNEY", "ACTION_PHOTOPASS_LEGACY_MY_PHOTOS", "SELECTED_PANEL_ACTION_ANALYTICS", "TRACK_VIDEO_PLAYBACK_START", "TRACK_VIDEO_PLAYBACK_COMPLETE", "TRACK_PHOTO_ORIENTATION", "TRACK_PHOTO_METADATA_HIDE", "TRACK_SAVE_PHOTO", "TRACK_BUY_MEMORY_MAKER", "TRACK_WATERMARK_DETAIL_PAYWAL_ENTRY", "PAGE_DETAIL_NAME", "ASSET_ID", "EXPERIENCE_ID", "LOCATION", "SEARCH_DATE", "SEARCH_TIME", "SEARCH_WINDOW", "PHOTO_TYPE", "SUBJECTS", "PHOTO_LOADTIME", "EVENTS", "TRACK_PUSH_MESSAGE", "FEATURE", "PHOTO_PASS_FEATURE_NAME", "TRACK_MANUAL_PHOTO_PASS_CARD_WDW", "TRACK_SHOW_PP_CODE", "TRACK_SCAN_PHOTO_PASS_CARD", "TRACK_TICKETS_PHOTO_PASS_WDW", "TRACK_MANUAL_PHOTO_PASS_CARD_DLR", "TRACK_TICKETS_PHOTO_PASS_DLR", "TRACK_MEMORY_MAKER_PHOTO_PASS", "LINK_PHOTOS_ENTER_PHOTO_PASS_CARD", "LINK_PHOTOS_SCAN_PHOTO_PASS_CARD", "LINK_PHOTOS_SHOW_PHOTO_PASS_CODE", "LINK_PHOTOS_LINK_TICKET", "LINK_PHOTOS_LINK_MEMORY_MAKER", "EZPRINTS_CATEGORY", "TRACK_EZPRINTS_CTA", "TRACK_EZPRINTS_CONTINUE_CTA", "TRACK_EZPRINTS_CANCEL_CTA", "TRACK_DISMISS_CTA_BACK_DEVICE", "TRACK_DOWNLOAD_MED_RES_VID", "TRACK_DOWNLOAD_HIGH_RES_VID", "TRACK_DOWNLOAD_MED_RES_PIC", "TRACK_DOWNLOAD_HIGH_RES_PIC", "TRACK_DOWNLOAD_CANCEL_VID", "TRACK_DOWNLOAD_CANCEL_PIC", "LINK_DOWNLOAD_PHOTOPASS_VIDEO", "LINK_DOWNLOAD_PHOTOPASS_PICTURE", "TRACK_VPW_NO_SELECTIONS", "TRACK_VPW_ADD_TO_GALLERY", "TRACK_VPW_DIALOG_DISCARD_ALL_PHOTOS", "TRACK_VPW_DIALOG_CANCEL", "PHOTO_PASS_INDEX_LINK_CATEGORY", "PHOTO_PASS_SCREEN_VARIANT", "PHOTO_PASS_VPW_NOTIFICATION", "PHOTO_PASS_NO_VPW_NOTIFICATION", "TRACK_PHOTO_PASS_VPW_CLAIM", "TRACK_PHOTO_PASS_VPW_EXIT_CLAIM", "TRACK_PHOTO_PASS_VPW_EXPAND_CLAIM", "TRACK_PHOTO_PASS_VPW_COLLAPSE_CLAIM", "PHOTO_PASS_INDIVIDUAL_PHOTO", "PHOTO_PASS_ENTITY_TYPE", "TRACK_PHOTO_PASS_EXIT_ACTION", "TRACK_STATE_PREVIEW_WALL", "PHOTO_PASS_SELF_SERVICE_INITIATED", "PHOTO_PASS_SELF_SERVICE_COMPLETED", "PHOTO_PASS_SELF_SERVICE_TYPE", "PHOTO_PASS_PHOTO_NUMBER", "PHOTO_PASS_VPW", "TRACK_PHOTO_PASS_ERROR_DIALOG", "PHOTO_PASS_ERROR_DIALOG_ALERT_TITLE", "PHOTO_PASS_ERROR_DIALOG_ALERT_MESSAGE", "TRACK_LOAD_TIME_ACTIVATE_ENTITLEMENT", "TRACK_TUTORIAL_LOAD", "TRACK_TUTORIAL_CAMERA_TOGGLE", "TRACK_TUTORIAL_MORE_INFO", "TRACK_TUTORIAL_MYGALLERY", "TRACK_TUTORIAL_SHUTTER", "TRACK_TUTORIAL_LOAD_CAROUSEL", "TRACK_STATE_TUTORIAL", "TRACK_STATE_SPOT", "TRACK_SPOT_UNAVAILABLE", "TRACK_SPOT_PICK_NEW", "TRACK_SPOT_BACK", "TRACK_SPOT_SELECT_ZONE", "TRACK_SPOT_MORE_INFO", "TRACK_SPOT_MORE_INFO_CLOSE", "TRACK_STATE_CASTLE", "TRACK_CASTLE_SELECT_LEGACY", "TRACK_CASTLE_BACK", "TRACK_CASTLE_MORE_INFO", "TRACK_CASTLE_MORE_INFO_CLOSE", "TRACK_CASTLE_SELECT_ZONE", "TRACK_STATE_MONTAGE", "TRACK_MONTAGE_SHARE", "TRACK_STATE_INFO_SCREEN", "STATE_AR_PLUS_LENS_INFO_DRAWER_CONSENT", "STATE_AR_PLUS_LENS_INFO_DRAWER_UNDER_AGE", "STATE_AR_PLUS_LENS_INFO_DRAWER_BIPA_LOCATION", "TRACK_STATE_AR_PLUS_LENS_INFO_DRAWER_GEO_GATED", "TRACK_STATE_AR_PLUS_LENS_INFO_DRAWER_ID", "TRACK_STATE_AR_PLUS_LENS_SELECT_SINGLE_LENS", "TRACK_STATE_EMPTY_GALLERY", "TRACK_STATE_MISSING_PHOTOS_HELP", "TRACK_STATE_PHOTO_PASS_GALLERY", "TRACK_STATE_PHOTO_PASS_HOME", "TRACK_STATE_EXPIRATION_EXTENSION", "TRACK_ACTION_HIDE_FAMILY_FRIENDS", "TRACK_ACTION_INCLUDE_FAMILY_FRIENDS", "TRACK_ACTION_MISSING_PHOTOS", "TRACK_LINK_CATEGORY_GALLERY", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnalyticsTrackActions {
    public static final int $stable = 0;

    @NotNull
    public static final String ACTION_AR_PLUS_BACK = "AR+_Back";

    @NotNull
    public static final String ACTION_AR_PLUS_SAVE_PHOTO = "AR+_LensSave";

    @NotNull
    public static final String ACTION_AR_PLUS_SHARE_PHOTO = "AR+_LensShare";

    @NotNull
    public static final String ACTION_BACK = "Back";

    @NotNull
    public static final String ACTION_CONTINUE = "Continue";

    @NotNull
    public static final String ACTION_LEAVE_MEMORY = "LeaveMemory";

    @NotNull
    public static final String ACTION_PHOTOPASS_EDU_MODAL_DISMISS = "MoreInformationClose";

    @NotNull
    public static final String ACTION_PHOTOPASS_EDU_MODAL_OPEN = "MoreInformation";

    @NotNull
    public static final String ACTION_PHOTOPASS_LEGACY_DISNEY = "DisneyPhotos";

    @NotNull
    public static final String ACTION_PHOTOPASS_LEGACY_LINK_CLOSE = "LinkPhotosClose";

    @NotNull
    public static final String ACTION_PHOTOPASS_LEGACY_LINK_COMPLETE = "LinkPhotosComplete";

    @NotNull
    public static final String ACTION_PHOTOPASS_LEGACY_MY_PHOTOS = "MyPhotopassPhotos";

    @NotNull
    public static final String AR_PLUS_CHANGE_CAMERA = "AR+_ChangeCamera";

    @NotNull
    public static final String AR_PLUS_CLOSE = "AR+_Close";

    @NotNull
    public static final String AR_PLUS_FLASH = "AR+_Flash";

    @NotNull
    public static final String AR_PLUS_GENIE_CLOSE = "AR+_GenieClose";

    @NotNull
    public static final String AR_PLUS_GET_GENIE = "AR+_GetGenie+";

    @NotNull
    public static final String AR_PLUS_GET_GENIE_RESTRICTIONS = "AR+_RestrictionsApply";

    @NotNull
    public static final String AR_PLUS_GRID = "AR+_Grid";

    @NotNull
    public static final String AR_PLUS_LENS_ANALYTICS_BIPA = "BIPA";

    @NotNull
    public static final String AR_PLUS_LENS_ANALYTICS_CONSENT = "Consent";

    @NotNull
    public static final String AR_PLUS_LENS_ANALYTICS_GATED = "Gated";

    @NotNull
    public static final String AR_PLUS_LENS_ANALYTICS_GENIE = "Genie";

    @NotNull
    public static final String AR_PLUS_LENS_ANALYTICS_LOCATION = "Location";

    @NotNull
    public static final String AR_PLUS_LENS_ANALYTICS_UNGATED = "Ungated";

    @NotNull
    public static final String AR_PLUS_LENS_MORE_INFO = "AR+_LensMoreInfo";

    @NotNull
    public static final String AR_PLUS_LENS_USAGE_SEPARATOR = ";";

    @NotNull
    public static final String AR_PLUS_PREVIEW_LENS_ID = "AR+_Preview_LensID";

    @NotNull
    public static final String ASSET_ID = "assetid";

    @NotNull
    public static final String ENTRY_METHOD = "entry.method";

    @NotNull
    public static final String EVENTS = "&&events";

    @NotNull
    public static final String EXPERIENCE_ID = "experienceid";

    @NotNull
    public static final String EZPRINTS_CATEGORY = "PhotoProducts";

    @NotNull
    public static final String FEATURE = "feature";

    @NotNull
    public static final AnalyticsTrackActions INSTANCE = new AnalyticsTrackActions();

    @NotNull
    public static final String LINKING = "tools/photopass/link";

    @NotNull
    public static final String LINKING_ENTRY_METHOD_MANUAL = "manual";

    @NotNull
    public static final String LINKING_ENTRY_METHOD_SCAN = "scan";

    @NotNull
    public static final String LINK_CATEGORY = "link.category";

    @NotNull
    public static final String LINK_DOWNLOAD_PHOTOPASS_PICTURE = "PhotoPassPicDownload";

    @NotNull
    public static final String LINK_DOWNLOAD_PHOTOPASS_VIDEO = "PhotoPassVidDownload";

    @NotNull
    public static final String LINK_PHOTOS_ENTER_PHOTO_PASS_CARD = "EnterPhotoPassCard";

    @NotNull
    public static final String LINK_PHOTOS_LINK_MEMORY_MAKER = "LinkMemoryMaker";

    @NotNull
    public static final String LINK_PHOTOS_LINK_TICKET = "LinkTicket";

    @NotNull
    public static final String LINK_PHOTOS_SCAN_PHOTO_PASS_CARD = "ScanPhotoPassCard";

    @NotNull
    public static final String LINK_PHOTOS_SHOW_PHOTO_PASS_CODE = "ShowPhotoPassCode";

    @NotNull
    public static final String LOCATION = "location";

    @NotNull
    public static final String PAGE_DETAIL_NAME = "page.detailname";

    @NotNull
    public static final String PHOTOPASS_AR_PLUS = "PhotoPassARplus";

    @NotNull
    public static final String PHOTOPASS_AR_PLUS_CAMERA = "PhotoPassARplusCamera";

    @NotNull
    public static final String PHOTOPASS_CATEGORY = "Photopass";

    @NotNull
    public static final String PHOTOPASS_GALLERY = "PhotoPassGallery";

    @NotNull
    public static final String PHOTOPASS_LINK_CATEGORY = "PhotoPass_Link";

    @NotNull
    public static final String PHOTO_LOADTIME = "photo.loadtime";

    @NotNull
    public static final String PHOTO_PASS_DISNEY_PHOTOS = "ImageSelected_DisneyPhotos";

    @NotNull
    public static final String PHOTO_PASS_ENTITY_TYPE = "entity.type";

    @NotNull
    public static final String PHOTO_PASS_ERROR_DIALOG_ALERT_MESSAGE = "alert.message";

    @NotNull
    public static final String PHOTO_PASS_ERROR_DIALOG_ALERT_TITLE = "alert.title";

    @NotNull
    public static final String PHOTO_PASS_FEATURE_NAME = "PhotoPass";

    @NotNull
    public static final String PHOTO_PASS_INDEX_LINK_CATEGORY = "PhotoPassIndex";

    @NotNull
    public static final String PHOTO_PASS_INDIVIDUAL_PHOTO = "PhotoPassIndividualPhoto";

    @NotNull
    public static final String PHOTO_PASS_LEGACY_CONFIRMATION = "content/photopass/ARplus/Legacy/Confirmation";

    @NotNull
    public static final String PHOTO_PASS_LEGACY_GALLERY = "content/photopass/ARplus/Legacy/SelectPhotos";

    @NotNull
    public static final String PHOTO_PASS_LEGACY_GALLERY_DISNEY = "Disney Photo Library";

    @NotNull
    public static final String PHOTO_PASS_LEGACY_GALLERY_LINK = "LinkPhotos";

    @NotNull
    public static final String PHOTO_PASS_LEGACY_GALLERY_LOCATION = "PhotoPass Location";

    @NotNull
    public static final String PHOTO_PASS_LEGACY_NO_PHOTOS = "[No Photos]";

    @NotNull
    public static final String PHOTO_PASS_LEGACY_PHOTOS_UNAVAILABLE = "[Photos Not Available]";

    @NotNull
    public static final String PHOTO_PASS_MY_PHOTOS = "ImageSelected_PhotoPassPhotos";

    @NotNull
    public static final String PHOTO_PASS_NO_VPW_NOTIFICATION = "NoVPWNotification";

    @NotNull
    public static final String PHOTO_PASS_PHOTO_DETAIL = "content/photopass/photodetail";

    @NotNull
    public static final String PHOTO_PASS_PHOTO_NUMBER = "photo.number";

    @NotNull
    public static final String PHOTO_PASS_SCREEN_VARIANT = "screen.variant";

    @NotNull
    public static final String PHOTO_PASS_SELF_SERVICE_COMPLETED = "selfservice.completed";

    @NotNull
    public static final String PHOTO_PASS_SELF_SERVICE_INITIATED = "selfservice.initiated";

    @NotNull
    public static final String PHOTO_PASS_SELF_SERVICE_TYPE = "selfservice.type";

    @NotNull
    public static final String PHOTO_PASS_SHARE_LEGACY = "content/photopass/ARplus/Legacy/MemoryShare";

    @NotNull
    public static final String PHOTO_PASS_VPW = "PhotoPassVPW";

    @NotNull
    public static final String PHOTO_PASS_VPW_NOTIFICATION = "VPWNotification";

    @NotNull
    public static final String PHOTO_TYPE = "photo.type";

    @NotNull
    public static final String SEARCH_DATE = "search.date";

    @NotNull
    public static final String SEARCH_TIME = "search.time";

    @NotNull
    public static final String SEARCH_WINDOW = "search.window";

    @NotNull
    public static final String SELECTED_PANEL_ACTION_ANALYTICS = "Select_";

    @NotNull
    public static final String STATE_AR_PLUS_CAMERA_EXPLORE_LENSES = "content/photopass/ARplus/Camera/ExploreLenses";

    @NotNull
    public static final String STATE_AR_PLUS_CAMERA_GENIE = "content/photopass/ARplus/Camera/Genie";

    @NotNull
    public static final String STATE_AR_PLUS_CAMERA_GENIE_LEARN_MORE = "content/photopass/ARplus/Camera/Genie/LearnMore";

    @NotNull
    public static final String STATE_AR_PLUS_CAMERA_SINGLE_LENS = "content/photopass/ARplus/Camera/SingleLens";

    @NotNull
    public static final String STATE_AR_PLUS_LAL_CAMERA = "content/photopass/ARplus/Camera";

    @NotNull
    public static final String STATE_AR_PLUS_LAL_CAMERA_LENS = "content/photopass/ARplus/Camera/Lens";

    @NotNull
    public static final String STATE_AR_PLUS_LAL_EXPLORE = "content/photopass/ARplus/Legacy/ExploreLegacies";

    @NotNull
    public static final String STATE_AR_PLUS_LAL_LINK_PHOTOS = "content/photopass/ARplus/Legacy/LinkPhotos";

    @NotNull
    public static final String STATE_AR_PLUS_LAL_PREVIEW = "content/photopass/ARplus/Legacy/Preview";

    @NotNull
    public static final String STATE_AR_PLUS_LENS_INFO_DRAWER_BIPA_LOCATION = "Gated_BIPALocation";

    @NotNull
    public static final String STATE_AR_PLUS_LENS_INFO_DRAWER_CONSENT = "Gated_ConsentRequired";

    @NotNull
    public static final String STATE_AR_PLUS_LENS_INFO_DRAWER_UNDER_AGE = "Gated_Minor";

    @NotNull
    public static final String STATE_PHOTO_PASS_LEGACY_NOT_IN_MK = "content/photopass/ARplus/Legacy/NotInMagicKingdom";

    @NotNull
    public static final String SUBJECTS = "subjects";

    @NotNull
    public static final String TRACK_ACTION_HIDE_FAMILY_FRIENDS = "PhotoPass_HideFamily&Friends";

    @NotNull
    public static final String TRACK_ACTION_INCLUDE_FAMILY_FRIENDS = "PhotoPass_IncludeFamily&Friends";

    @NotNull
    public static final String TRACK_ACTION_MISSING_PHOTOS = "Missing_PhotoPass";

    @NotNull
    public static final String TRACK_BUY_MEMORY_MAKER = "BuyMemoryMakerNow";

    @NotNull
    public static final String TRACK_CASTLE_BACK = "Back";

    @NotNull
    public static final String TRACK_CASTLE_MORE_INFO = "MoreInformation";

    @NotNull
    public static final String TRACK_CASTLE_MORE_INFO_CLOSE = "MoreInformationClose";

    @NotNull
    public static final String TRACK_CASTLE_SELECT_LEGACY = "Select_LegacyID";

    @NotNull
    public static final String TRACK_CASTLE_SELECT_ZONE = "Select_Zone ID";

    @NotNull
    public static final String TRACK_DISMISS_CTA_BACK_DEVICE = "Back";

    @NotNull
    public static final String TRACK_DOWNLOAD_CANCEL_PIC = "CancelPicDownload";

    @NotNull
    public static final String TRACK_DOWNLOAD_CANCEL_VID = "CancelVidDownload";

    @NotNull
    public static final String TRACK_DOWNLOAD_HIGH_RES_PIC = "HighResPicDownload";

    @NotNull
    public static final String TRACK_DOWNLOAD_HIGH_RES_VID = "HighResVidDownload";

    @NotNull
    public static final String TRACK_DOWNLOAD_MED_RES_PIC = "MedResPicDownload";

    @NotNull
    public static final String TRACK_DOWNLOAD_MED_RES_VID = "MedResVidDownload";

    @NotNull
    public static final String TRACK_EZPRINTS_CANCEL_CTA = "GoBack";

    @NotNull
    public static final String TRACK_EZPRINTS_CONTINUE_CTA = "continuetosite";

    @NotNull
    public static final String TRACK_EZPRINTS_CTA = "PhotoDetailBuyGifts";

    @NotNull
    public static final String TRACK_GALLERY_2UP = "2up";

    @NotNull
    public static final String TRACK_LINK_CATEGORY_GALLERY = "gallery";

    @NotNull
    public static final String TRACK_LOAD_TIME_ACTIVATE_ENTITLEMENT = "ActivatePhotoPassEntitlement";

    @NotNull
    public static final String TRACK_MANUAL_PHOTO_PASS_CARD_DLR = "EnterAttractionId";

    @NotNull
    public static final String TRACK_MANUAL_PHOTO_PASS_CARD_WDW = "EnterPhotoPassCard";

    @NotNull
    public static final String TRACK_MEMORY_MAKER_PHOTO_PASS = "LinkMemoryMaker";

    @NotNull
    public static final String TRACK_MONTAGE_SHARE = "ShareLegacy";

    @NotNull
    public static final String TRACK_PHOTO_METADATA_HIDE = "HideMetadata";

    @NotNull
    public static final String TRACK_PHOTO_ORIENTATION = "PhotoOrientation";

    @NotNull
    public static final String TRACK_PHOTO_PASS_ERROR_DIALOG = "User Alert";

    @NotNull
    public static final String TRACK_PHOTO_PASS_EXIT_ACTION = "Exit";

    @NotNull
    public static final String TRACK_PHOTO_PASS_VPW_CLAIM = "VPWClaim";

    @NotNull
    public static final String TRACK_PHOTO_PASS_VPW_COLLAPSE_CLAIM = "CollapseVPWClaim";

    @NotNull
    public static final String TRACK_PHOTO_PASS_VPW_EXIT_CLAIM = "ExitVPWClaim";

    @NotNull
    public static final String TRACK_PHOTO_PASS_VPW_EXPAND_CLAIM = "ExpandVPWClaim";

    @NotNull
    public static final String TRACK_PUSH_MESSAGE = "PushMessage";

    @NotNull
    public static final String TRACK_SAVE_PHOTO = "SavePhoto";

    @NotNull
    public static final String TRACK_SCAN_PHOTO_PASS_CARD = "ScanAPhotoPassCode";

    @NotNull
    public static final String TRACK_SHOW_PP_CODE = "ShowPhotoPassCode";

    @NotNull
    public static final String TRACK_SPOT_BACK = "Back";

    @NotNull
    public static final String TRACK_SPOT_MORE_INFO = "MoreInformation";

    @NotNull
    public static final String TRACK_SPOT_MORE_INFO_CLOSE = "MoreInformationClose";

    @NotNull
    public static final String TRACK_SPOT_PICK_NEW = "PickNewSpot";

    @NotNull
    public static final String TRACK_SPOT_SELECT_ZONE = "Select_Zone-ID";

    @NotNull
    public static final String TRACK_SPOT_UNAVAILABLE = "Spot_Unavailable";

    @NotNull
    public static final String TRACK_STATE_AR_PLUS_LENS_INFO_DRAWER_GEO_GATED = "AR+_GeoGatedLens";

    @NotNull
    public static final String TRACK_STATE_AR_PLUS_LENS_INFO_DRAWER_ID = "AR+_SelectLensID";

    @NotNull
    public static final String TRACK_STATE_AR_PLUS_LENS_SELECT_SINGLE_LENS = "AR+_SingleSelectLensID";

    @NotNull
    public static final String TRACK_STATE_CASTLE = "content/photopass/ARplus/Legacy/ExploreMosaic";

    @NotNull
    public static final String TRACK_STATE_EMPTY_GALLERY = "content/photopass/missingphotosgallery";

    @NotNull
    public static final String TRACK_STATE_EXPIRATION_EXTENSION = "content/photopass/expirationextension";

    @NotNull
    public static final String TRACK_STATE_INFO_SCREEN = "content/photopass/ARplus/Legacy/InfoScreen";

    @NotNull
    public static final String TRACK_STATE_MISSING_PHOTOS_HELP = "content/photopass/missingphotoshelp";

    @NotNull
    public static final String TRACK_STATE_MONTAGE = "content/photopass/ARplus/Legacy/LegacyMontage";

    @NotNull
    public static final String TRACK_STATE_PHOTO_PASS_GALLERY = "content/photopass/gallery";

    @NotNull
    public static final String TRACK_STATE_PHOTO_PASS_HOME = "content/photopass/home";

    @NotNull
    public static final String TRACK_STATE_PREVIEW_WALL = "content/photopass/index";

    @NotNull
    public static final String TRACK_STATE_SPOT = "content/photopass/ARplus/Legacy/SelectSpot";

    @NotNull
    public static final String TRACK_STATE_TUTORIAL = "content/photopass/ARplus/camera";

    @NotNull
    public static final String TRACK_TICKETS_PHOTO_PASS_DLR = "LinkAnnualPassport";

    @NotNull
    public static final String TRACK_TICKETS_PHOTO_PASS_WDW = "LinkTicketOrMagicBand";

    @NotNull
    public static final String TRACK_TUTORIAL_CAMERA_TOGGLE = "AR+_CameraToggle";

    @NotNull
    public static final String TRACK_TUTORIAL_LOAD = "PhotoPassARplusCamera";

    @NotNull
    public static final String TRACK_TUTORIAL_LOAD_CAROUSEL = "AR+_LoadCarousel";

    @NotNull
    public static final String TRACK_TUTORIAL_MORE_INFO = "AR+_MoreInfo";

    @NotNull
    public static final String TRACK_TUTORIAL_MYGALLERY = "AR+_MyGallery";

    @NotNull
    public static final String TRACK_TUTORIAL_SHUTTER = "AR+_Shutter";

    @NotNull
    public static final String TRACK_VIDEO_PLAYBACK_COMPLETE = "PhotoPassVideoComplete";

    @NotNull
    public static final String TRACK_VIDEO_PLAYBACK_START = "PhotoPassVideoPlay";

    @NotNull
    public static final String TRACK_VPW_ADD_TO_GALLERY = "VPWAddToGallery";

    @NotNull
    public static final String TRACK_VPW_DIALOG_CANCEL = "Cancel";

    @NotNull
    public static final String TRACK_VPW_DIALOG_DISCARD_ALL_PHOTOS = "DiscardAllPhotos";

    @NotNull
    public static final String TRACK_VPW_NO_SELECTIONS = "VPWNoSelections";

    @NotNull
    public static final String TRACK_WATERMARK_DETAIL_PAYWAL_ENTRY = "BuyMyPhotos";

    @NotNull
    public static final String VIEW_TYPE = "view.type";

    private AnalyticsTrackActions() {
    }
}
