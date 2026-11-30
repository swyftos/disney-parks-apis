package com.disney.wdpro.facilityui.analytics;

import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0003\bµ\u0001\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010¯\u0001\u001a\u00020\u00052\u0007\u0010°\u0001\u001a\u00020\u0005J\u0007\u0010±\u0001\u001a\u00020\u0005J\u0012\u0010²\u0001\u001a\u00020\u00052\t\u0010³\u0001\u001a\u0004\u0018\u00010\u0005J\u0019\u0010´\u0001\u001a\u00020\u00052\u0007\u0010°\u0001\u001a\u00020\u00052\u0007\u0010µ\u0001\u001a\u00020\u0005J\u0019\u0010¶\u0001\u001a\u00020\u00052\u0007\u0010°\u0001\u001a\u00020\u00052\u0007\u0010µ\u0001\u001a\u00020\u0005J\u0019\u0010·\u0001\u001a\u00020\u00052\u0007\u0010°\u0001\u001a\u00020\u00052\u0007\u0010µ\u0001\u001a\u00020\u0005J\u001d\u0010¸\u0001\u001a\u00020\u00052\t\u0010°\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010µ\u0001\u001a\u0004\u0018\u00010\u0005J\u001b\u0010¹\u0001\u001a\u00020\u00052\b\u0010º\u0001\u001a\u00030»\u00012\b\u0010¼\u0001\u001a\u00030»\u0001J\u0011\u0010½\u0001\u001a\u00020\u00052\b\u0010¼\u0001\u001a\u00030»\u0001J\u0012\u0010¾\u0001\u001a\u00020\u00052\t\u0010°\u0001\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008b\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008c\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008e\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0092\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0093\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0094\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0095\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0096\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0097\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0098\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0099\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009a\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009b\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009c\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009d\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009e\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009f\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010 \u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¡\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¢\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010£\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¤\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¥\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¦\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010§\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¨\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010©\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010ª\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010«\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010¬\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u00ad\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010®\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006¿\u0001"}, d2 = {"Lcom/disney/wdpro/facilityui/analytics/FinderAnalyticsConstants;", "", "<init>", "()V", "FINDER_MAP_OPEN_PIN_STACK_TRACK_ACTION", "", "FINDER_PROPERTY_SCREEN_TYPE", "FINDER_PROPERTY_PAGE_NAME", "FINDER_PROPERTY_CTA_NAME", "FINDER_PROPERTY_VALUE_MAP", "FINDER_PROPERTY_FACILITY_ID_CLICKED", "FINDER_PROPERTY_ENTITY_TYPE_CLICKED", "FINDER_PROPERTY_VALUE_PAGE", "FINDER_DETAIL_ENTRY_MAP", "FINDER_DETAIL_ENTRY_SEARCH_RESULT", "SEARCH_ICON_CLICK_ACTION", "SEARCH_APPLY_CLICK_ACTION", "SEARCH_RESULT_ACTION", "SEARCH_RESULT_CLICK_ACTION", "FINDER_PROPERTY_VALUE_SEARCH", "FINDER_PROPERTY_VALUE_SEARCH_RESULT_LIST", "FINDER_PROPERTY_SEARCH_KEYWORD", "FINDER_PROPERTY_SEARCH_RESULTS_NUMBER", "FINDER_PROPERTY_SEARCH_RESULTS_TIME", "FINDER_PROPERTY_SEARCH_RESULTS_ORDER", "FINDER_HOT_KEYWORD_CLICK_ACTION", "FINDER_SEARCH_KEYWORD", "FINDER_SEARCH_KEYWORD_RANKING", "FINDER_MAP_SEARCH_INPUT", "FINDER_MAP_SEARCH_INPUT_SCREEN_TYPE", "FINDER_MAP_SEARCH_INSERTION_NAME", "FINDER_MAP_SEARCH_BACKFILL_NAME", "FINDER_MAP_SEARCH_BACKFILL_LIST_RANKING", "SEARCH_RESULTS_NUMBER_ZERO", "SEARCH_RESULTS_ORDER_ZERO", "FINDER_DETAIL_MODULE_VIEW_EVENT", "FINDER_MODULE_MORE_VIEW", "FINDER_DETAIL_MODULE_CLICK_EVENT", "FINDER_MODULE_HOT_FOOD_VIEW", "FINDER_MODULE_HOT_FOOD_CLICK", "FINDER_DETAIL_MODULE_NAME", "FINDER_DETAIL_MODULE_NAME_VALUE_MORE", "FINDER_DETAIL_ALL_LOCATION_VALUE_MORE", "FINDER_DETAIL_MODULE_NAME_VALUE_HOT_FOOD", "FINDER_DETAIL_PAGE_VIEW_EVENT", "FINDER_DETAIL_TO_STANDBYPASS_EVENT", "FINDER_DETAIL_MAP_NAVIGATION_EVENT", "FINDER_DETAIL_NEARBY_FACILITY_EVENT", "FINDER_DETAIL_GALLERY_EVENT", "FINDER_DETAIL_RESERVATION_EVENT", "FINDER_DETAIL_COUPON_EVENT", "FINDER_DETAIL_PREVIOUS_SCREEN_TYPE", "FINDER_DETAIL_ENTRY_POINT", "FINDER_DETAIL_PRODUCT_CODE", "FINDER_DETAIL_PRODUCT_CATEGORY", "FINDER_DETAIL_PRODUCT_NAME", "FINDER_DETAIL_CLICKED_FACILITY_ID", "FINDER_DETAIL_GET_DPA_CLICK_EVENT", "FINDER_DETAIL_FIND_IT_HERE_CLICK_EVENT", "FINDER_DETAIL_FAVORITE_CLICK_EVENT_NAME", "FINDER_DETAIL_FAVORITE_TYPE_EVENT", "FINDER_DETAIL_FAVORITE_TYPE_ADD_FAVORITES_EVENT", "FINDER_DETAIL_FAVORITE_TYPE_CANCEL_FAVORITES_EVENT", "FINDER_DETAIL_FAVORITE_USER_ALERT_VIEW_EVENT", "FINDER_DETAIL_FAVORITE_USER_ALERT_CLICK_EVENT", "FINDER_DETAIL_FAVORITE_ALERT_TEXT_EVENT", "FINDER_DETAIL_VIEW_MENU_CLICK_EVENT", "FINDER_DETAIL_VIEW_MENU_CTA_NAME_KEY", "FINDER_DETAIL_VIEW_MENU_CTA_NAME_VALUE", "FINDER_DETAIL_PAGE_TYPE", "FINDER_DETAIL_TYPE", "ACTIVITY_ENTRY_ACTIVITY_ID", "ACTIVITY_ENTRY_ACTIVITY_CATEGORY", "ACTIVITY_ENTRY_ACTIVITY_NAME", "FINDER_DETAIL_VIEW_NEARBY_FACILITY_ID", "FINDER_DETAIL_CTA_NAME_OPEN_LOCATION", "FINDER_DETAIL_CTA_NAME_LOCATION", "NAVIGATION_HOMEPAGE_TO_FINDER_DETAIL", "NAVIGATION_NEARBY_TO_FINDER_DETAIL", "NAVIGATION_PROMO_TO_FINDER_DETAIL", "NAVIGATION_OTHER_TO_FINDER_DETAIL", "ENTRY_POINT_FIND_IT_HERE", "FINDER_DETAIL_REMINDER_CLICK", "FINDER_REMINDER_SAVE_CLICK", "FINDER_REMINDER_REMINDER_TIME", "FINDER_REMINDER_TIME_QUANTITY", "FINDER_REMINDER_USER_ALERT_VIEW", "FINDER_REMINDER_NOTIFICATION_PERMISSION_REQUIRED", "NOTIFICATION_PERMISSION_POPUP_WINDOW_GO_TO_SETTING", "NOTIFICATION_PERMISSION_POPUP_WINDOW_NOT_FOR_NOW", "FINDER_ENTITY_TRACK_ACTION", "FINDER_LIST_LOAD_TRACK", "FINDER_LIST_ITEM_CLICK_TRACK", "FINDER_SCREEN_TYPE_PREFIX", "FINDER_CATEGORY_CLICK_STATE", "FINDER_POP_UP", "FINDER_POP_NAME_TEXT", "FINDER_POP_NAME_KEY", "FINDER_POP_CLICK", "FINDER_ALERT", "FINDER_POP_TEXT", "FINDER_POP_TEXT_KEY", "FINDER_ALERT_TEXT", "FINDER_ALERT_KEY", "FINDER_ALERT_CTA_KEY", "FINDER_ALERT_GO_SETTING", "FINDER_ALERT_LATER", "FINDER_MAP_ENTRY_TRACK_ACTION", "FINDER_MAP_ENTRY_POINT", "FINDER_MAP_PIN_TRACK_ACTION", "FINDER_MAP_CARD_TRACK_ACTION", "FINDER_MAP_ENTRY_BOTTOM_NAVIGATION", "FINDER_MAP_ENTRY_DETAIL_BUTTON", "FINDER_MAP_USER_ALERT_TEXT", "FINDER_MAP_TRY_SWIPING_UP_VALUE", "DSP_MAP_EVENT_PAGE_VIEW", "DSP_MAP_EVENT_MAP_VIEW", "DSP_MAP_KEY_SCREEN_TYPE", "DSP_MAP_KEY_PAGE_NAME", "DSP_MAP_KEY_ENTRY_POINT", "DSP_MAP_VALUE_FIND_ON_MAP", "DSP_MAP_VALUE_STANDBYPASS_DETAIL", "DSP_DETAIL_EVENT_MAP_NAVIGATION_CLICK", "DSP_DETAIL_KEY_SCREEN_TYPE", "DSP_DETAIL_KEY_PAGE_NAME", "DSP_DETAIL_KEY_ENTITY_TYPE", "DSP_DETAIL_KEY_FACILITY_ID", "DSP_DETAIL_VALUE_STANDBY_PASS", "FINDER_FILTER_CLICK_TRACK_ACTION", "FINDER_FILTER_RESULT_TRACK_ACTION", "FINDER_FILTER_NUMBER_TRACK_ACTION", "FINDER_SORT_BAR_TRACK_ACTION", "FINDER_SORT_BAR_NAME_TRACK_ACTION", "FINDER_SORT_BAR_ORDER_TRACK_ACTION", "FINDER_RECOMMENDATION_SORT", "FINDER_WAIT_TIME_SORT", "FINDER_WAIT_TIME_REVERSAL_SORT", "FINDER_DISTANCE_SORT", "FINDER_NAVI_EVENT_MAP_ROUTE_CLICK", "FINDER_NAVI_EVENT_MAP_ROUTE_VIEW", "FINDER_NAVI_EVENT_MAP_ROUTE_EDIT_VIEW", "FINDER_NAVI_EVENT_MAP_ROUTE_SEARCH_CLICK", "FINDER_NAVI_EVENT_MAP_ROUTE_SEARCH_RESULT", "FINDER_NAVI_EVENT_USER_ALERT_VIEW", "FINDER_NAVI_EVENT_MAP_ROUTE_EXIT_CLICK", "FINDER_NAVI_KEY_ROUTE_STATUS", "FINDER_NAVI_KEY_ROUTE_START_POINT", "FINDER_NAVI_KEY_ROUTE_END_POINT", "FINDER_NAVI_KEY_MAP_ROUTE_EDIT_TYPE", "FINDER_NAVI_KEY_SEARCH_KEYWORD", "FINDER_NAVI_KEY_SEARCH_RESULTS_NUMBER", "FINDER_NAVI_VALUE_FIND_ON_MAP", "FINDER_NAVI_VALUE_MAP_ROUTE", "FINDER_NAVI_VALUE_MY_POSITION", "FINDER_NAVI_VALUE_SELECT_START_POINT", "FINDER_NAVI_VALUE_OUTSIDE_PARK", "FINDER_NAVI_VALUE_START_POINT", "FINDER_NAVI_VALUE_END_POINT", "FINDER_NAVI_VALUE_ALERT_SELECT_START_FIRST", "FINDER_NAVI_VALUE_ALERT_SELECT_DESTINATION_FIRST", "FINDER_NAVI_VALUE_ALERT_GENERATE_ROUTE_ERROR", "FINDER_NAVI_VALUE_ALERT_PARADE_GOING", "FINDER_NAVI_CONTENT_MAP", "FINDER_NAVI_CONTENT_MAP_FRAGMENT", "FINDER_NAVI_CONTENT_SELECT_FRAGMENT", "FINDER_NAVI_CONTENT_SELECT_LIST_FRAGMENT", "FINDER_NAVI_CONTENT_FINDER_SEARCH_RESULT", "FINDER_BEST_SELLER_SCREEN_TYPE", "FINDER_BEST_SELLER_PAGE_NAME", "FINDER_BEST_SELLER_EVENT_CLICK", "FINDER_BEST_SELLER_KEY_CATEGORY", "MAIN_MAP_SCREEN_TYPE", "MAIN_MAP_LIST_SCREEN_TYPE", "MAIN_MAP_PAGE_NAME", "DETAIL_MAP_SCREEN_TYPE", "buildFinderDetailScreenType", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_ENTITY_TYPE, "buildFinderDetailMapScreenType", "buildFinderCategory", "finderCategory", "buildFinderDetailPageName", "facilityId", "buildFinderDetailMapPageName", "buildDSPDetailPageName", "buildDSPDetailMapPageName", "getDetailPageType", "isDinning", "", FinderDetailsActivity.IS_BEST_SELLERS_ENTER, "getFinderDetailPageType", "getTrackingEntityType", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderAnalyticsConstants {
    public static final String ACTIVITY_ENTRY_ACTIVITY_CATEGORY = "activity_category";
    public static final String ACTIVITY_ENTRY_ACTIVITY_ID = "activity_id";
    public static final String ACTIVITY_ENTRY_ACTIVITY_NAME = "activity_name";
    public static final String DETAIL_MAP_SCREEN_TYPE = "find_on_map";
    public static final String DSP_DETAIL_EVENT_MAP_NAVIGATION_CLICK = "map_navigation_click";
    public static final String DSP_DETAIL_KEY_ENTITY_TYPE = "entity_type";
    public static final String DSP_DETAIL_KEY_FACILITY_ID = "facility_id";
    public static final String DSP_DETAIL_KEY_PAGE_NAME = "page_name";
    public static final String DSP_DETAIL_KEY_SCREEN_TYPE = "screen_type";
    public static final String DSP_DETAIL_VALUE_STANDBY_PASS = "standby_pass";
    public static final String DSP_MAP_EVENT_MAP_VIEW = "map_view";
    public static final String DSP_MAP_EVENT_PAGE_VIEW = "page_view";
    public static final String DSP_MAP_KEY_ENTRY_POINT = "entry_point";
    public static final String DSP_MAP_KEY_PAGE_NAME = "page_name";
    public static final String DSP_MAP_KEY_SCREEN_TYPE = "screen_type";
    public static final String DSP_MAP_VALUE_FIND_ON_MAP = "find_on_map";
    public static final String DSP_MAP_VALUE_STANDBYPASS_DETAIL = "standbypass_detail";
    public static final String ENTRY_POINT_FIND_IT_HERE = "find_it_here";
    public static final String FINDER_ALERT = "user_alert_view";
    public static final String FINDER_ALERT_CTA_KEY = "cta_name";
    public static final String FINDER_ALERT_GO_SETTING = "go_to_setting";
    public static final String FINDER_ALERT_KEY = "alert_text";
    public static final String FINDER_ALERT_LATER = "later";
    public static final String FINDER_ALERT_TEXT = "Please ensure you are in the park before using this function";
    public static final String FINDER_BEST_SELLER_EVENT_CLICK = "best_seller_click";
    public static final String FINDER_BEST_SELLER_KEY_CATEGORY = "bestseller_category";
    public static final String FINDER_BEST_SELLER_PAGE_NAME = "content/best_seller";
    public static final String FINDER_BEST_SELLER_SCREEN_TYPE = "best_seller";
    public static final String FINDER_CATEGORY_CLICK_STATE = "map_list_view";
    public static final String FINDER_DETAIL_ALL_LOCATION_VALUE_MORE = "all_location";
    public static final String FINDER_DETAIL_CLICKED_FACILITY_ID = "clicked_facility_id";
    public static final String FINDER_DETAIL_COUPON_EVENT = "fb_coupon_click";
    public static final String FINDER_DETAIL_CTA_NAME_LOCATION = "location";
    public static final String FINDER_DETAIL_CTA_NAME_OPEN_LOCATION = "open_location";
    public static final String FINDER_DETAIL_ENTRY_MAP = "map";
    public static final String FINDER_DETAIL_ENTRY_POINT = "entry_point";
    public static final String FINDER_DETAIL_ENTRY_SEARCH_RESULT = "search_result";
    public static final String FINDER_DETAIL_FAVORITE_ALERT_TEXT_EVENT = "alert_text";
    public static final String FINDER_DETAIL_FAVORITE_CLICK_EVENT_NAME = "favorite_click";
    public static final String FINDER_DETAIL_FAVORITE_TYPE_ADD_FAVORITES_EVENT = "add_to_favorites";
    public static final String FINDER_DETAIL_FAVORITE_TYPE_CANCEL_FAVORITES_EVENT = "cancel_favorite";
    public static final String FINDER_DETAIL_FAVORITE_TYPE_EVENT = "favorite_type";
    public static final String FINDER_DETAIL_FAVORITE_USER_ALERT_CLICK_EVENT = "user_alert_click";
    public static final String FINDER_DETAIL_FAVORITE_USER_ALERT_VIEW_EVENT = "user_alert_view";
    public static final String FINDER_DETAIL_FIND_IT_HERE_CLICK_EVENT = "find_it_here_click";
    public static final String FINDER_DETAIL_GALLERY_EVENT = "gallery_click";
    public static final String FINDER_DETAIL_GET_DPA_CLICK_EVENT = "get_dpa_click";
    public static final String FINDER_DETAIL_MAP_NAVIGATION_EVENT = "map_navigation_click";
    public static final String FINDER_DETAIL_MODULE_CLICK_EVENT = "finder_module_more_click";
    public static final String FINDER_DETAIL_MODULE_NAME = "module_name";
    public static final String FINDER_DETAIL_MODULE_NAME_VALUE_HOT_FOOD = "hot_food";
    public static final String FINDER_DETAIL_MODULE_NAME_VALUE_MORE = "more";
    public static final String FINDER_DETAIL_MODULE_VIEW_EVENT = "module_view";
    public static final String FINDER_DETAIL_NEARBY_FACILITY_EVENT = "nearby_facility_click";
    public static final String FINDER_DETAIL_PAGE_TYPE = "finder_detail_page_type";
    public static final String FINDER_DETAIL_PAGE_VIEW_EVENT = "detail_facility_view";
    public static final String FINDER_DETAIL_PREVIOUS_SCREEN_TYPE = "previous_screen_type";
    public static final String FINDER_DETAIL_PRODUCT_CATEGORY = "product_category";
    public static final String FINDER_DETAIL_PRODUCT_CODE = "product_code";
    public static final String FINDER_DETAIL_PRODUCT_NAME = "product_name";
    public static final String FINDER_DETAIL_REMINDER_CLICK = "finder_detail_reminder_click";
    public static final String FINDER_DETAIL_RESERVATION_EVENT = "reservation_click";
    public static final String FINDER_DETAIL_TO_STANDBYPASS_EVENT = "get_standbypass_click";
    public static final String FINDER_DETAIL_TYPE = "detail_type";
    public static final String FINDER_DETAIL_VIEW_MENU_CLICK_EVENT = "cta_click";
    public static final String FINDER_DETAIL_VIEW_MENU_CTA_NAME_KEY = "cta_name";
    public static final String FINDER_DETAIL_VIEW_MENU_CTA_NAME_VALUE = "view_menu";
    public static final String FINDER_DETAIL_VIEW_NEARBY_FACILITY_ID = "nearby_facility_id";
    public static final String FINDER_DISTANCE_SORT = "nearToFar";
    public static final String FINDER_ENTITY_TRACK_ACTION = "finder_entity_click";
    public static final String FINDER_FILTER_CLICK_TRACK_ACTION = "filter_click";
    public static final String FINDER_FILTER_NUMBER_TRACK_ACTION = "filter_result_number";
    public static final String FINDER_FILTER_RESULT_TRACK_ACTION = "filter_result";
    public static final String FINDER_HOT_KEYWORD_CLICK_ACTION = "hot_keyword_click";
    public static final String FINDER_LIST_ITEM_CLICK_TRACK = "finder_facility_click";
    public static final String FINDER_LIST_LOAD_TRACK = "finder_list_view";
    public static final String FINDER_MAP_CARD_TRACK_ACTION = "map_facility_click";
    public static final String FINDER_MAP_ENTRY_BOTTOM_NAVIGATION = "bottom navigation";
    public static final String FINDER_MAP_ENTRY_DETAIL_BUTTON = "facility detail page map btn";
    public static final String FINDER_MAP_ENTRY_POINT = "entry_point";
    public static final String FINDER_MAP_ENTRY_TRACK_ACTION = "map_view";
    public static final String FINDER_MAP_OPEN_PIN_STACK_TRACK_ACTION = "OpenPinStackDetail";
    public static final String FINDER_MAP_PIN_TRACK_ACTION = "pin_click";
    public static final String FINDER_MAP_SEARCH_BACKFILL_LIST_RANKING = "backfill_list_ranking";
    public static final String FINDER_MAP_SEARCH_BACKFILL_NAME = "backfill_name";
    public static final String FINDER_MAP_SEARCH_INPUT = "content/finder/searchinput";
    public static final String FINDER_MAP_SEARCH_INPUT_SCREEN_TYPE = "search_input";
    public static final String FINDER_MAP_SEARCH_INSERTION_NAME = "insertion_name";
    public static final String FINDER_MAP_TRY_SWIPING_UP_VALUE = "try_swiping_up";
    public static final String FINDER_MAP_USER_ALERT_TEXT = "user_alert_text";
    public static final String FINDER_MODULE_HOT_FOOD_CLICK = "finder_module_hot_food_click";
    public static final String FINDER_MODULE_HOT_FOOD_VIEW = "finder_module_hot_food_view";
    public static final String FINDER_MODULE_MORE_VIEW = "finder_module_more_view";
    public static final String FINDER_NAVI_CONTENT_FINDER_SEARCH_RESULT = "content/finder/searchresult";
    public static final String FINDER_NAVI_CONTENT_MAP = "content/map";
    public static final String FINDER_NAVI_CONTENT_MAP_FRAGMENT = "content/map/route";
    public static final String FINDER_NAVI_CONTENT_SELECT_FRAGMENT = "content/map/route/editlocation";
    public static final String FINDER_NAVI_CONTENT_SELECT_LIST_FRAGMENT = "content/map/route/editlocation/searchresult";
    public static final String FINDER_NAVI_EVENT_MAP_ROUTE_CLICK = "map_route_click";
    public static final String FINDER_NAVI_EVENT_MAP_ROUTE_EDIT_VIEW = "map_route_edit_view";
    public static final String FINDER_NAVI_EVENT_MAP_ROUTE_EXIT_CLICK = "map_route_exit_click";
    public static final String FINDER_NAVI_EVENT_MAP_ROUTE_SEARCH_CLICK = "map_route_search_click";
    public static final String FINDER_NAVI_EVENT_MAP_ROUTE_SEARCH_RESULT = "map_route_search_result";
    public static final String FINDER_NAVI_EVENT_MAP_ROUTE_VIEW = "map_route_view";
    public static final String FINDER_NAVI_EVENT_USER_ALERT_VIEW = "user_alert_view";
    public static final String FINDER_NAVI_KEY_MAP_ROUTE_EDIT_TYPE = "map_route_edit_type";
    public static final String FINDER_NAVI_KEY_ROUTE_END_POINT = "route_end_point";
    public static final String FINDER_NAVI_KEY_ROUTE_START_POINT = "route_start_point";
    public static final String FINDER_NAVI_KEY_ROUTE_STATUS = "route_status";
    public static final String FINDER_NAVI_KEY_SEARCH_KEYWORD = "search_keyword";
    public static final String FINDER_NAVI_KEY_SEARCH_RESULTS_NUMBER = "search_results_number";
    public static final String FINDER_NAVI_VALUE_ALERT_GENERATE_ROUTE_ERROR = "Failed to generate route, please change start point or destination to retry.";
    public static final String FINDER_NAVI_VALUE_ALERT_PARADE_GOING = "Currently there might be blocking areas due to ongoing shows in the park, please follow the instruction of Cast Members on scene. ";
    public static final String FINDER_NAVI_VALUE_ALERT_SELECT_DESTINATION_FIRST = "Please select a destination";
    public static final String FINDER_NAVI_VALUE_ALERT_SELECT_START_FIRST = "Please select a start point";
    public static final String FINDER_NAVI_VALUE_END_POINT = "end_point";
    public static final String FINDER_NAVI_VALUE_FIND_ON_MAP = "find_on_map";
    public static final String FINDER_NAVI_VALUE_MAP_ROUTE = "map_route";
    public static final String FINDER_NAVI_VALUE_MY_POSITION = "my_position";
    public static final String FINDER_NAVI_VALUE_OUTSIDE_PARK = "outside_park";
    public static final String FINDER_NAVI_VALUE_SELECT_START_POINT = "select_start_point";
    public static final String FINDER_NAVI_VALUE_START_POINT = "start_point";
    public static final String FINDER_POP_CLICK = "popup_click";
    public static final String FINDER_POP_NAME_KEY = "popup_name";
    public static final String FINDER_POP_NAME_TEXT = "access_your_location";
    public static final String FINDER_POP_TEXT = "Please enable location access so that we may provide you with accurate positioning and other services";
    public static final String FINDER_POP_TEXT_KEY = "popup_text";
    public static final String FINDER_POP_UP = "popup_view";
    public static final String FINDER_PROPERTY_CTA_NAME = "cta_name";
    public static final String FINDER_PROPERTY_ENTITY_TYPE_CLICKED = "entity_type";
    public static final String FINDER_PROPERTY_FACILITY_ID_CLICKED = "facility_id";
    public static final String FINDER_PROPERTY_PAGE_NAME = "page_name";
    public static final String FINDER_PROPERTY_SCREEN_TYPE = "screen_type";
    public static final String FINDER_PROPERTY_SEARCH_KEYWORD = "search_keyword";
    public static final String FINDER_PROPERTY_SEARCH_RESULTS_NUMBER = "search_results_number";
    public static final String FINDER_PROPERTY_SEARCH_RESULTS_ORDER = "search_results_order";
    public static final String FINDER_PROPERTY_SEARCH_RESULTS_TIME = "search_results_time";
    public static final String FINDER_PROPERTY_VALUE_MAP = "map";
    public static final String FINDER_PROPERTY_VALUE_PAGE = "content/map";
    public static final String FINDER_PROPERTY_VALUE_SEARCH = "search";
    public static final String FINDER_PROPERTY_VALUE_SEARCH_RESULT_LIST = "search_result_list";
    public static final String FINDER_RECOMMENDATION_SORT = "recommend";
    public static final String FINDER_REMINDER_NOTIFICATION_PERMISSION_REQUIRED = "notification_permission_required";
    public static final String FINDER_REMINDER_REMINDER_TIME = "reminder_time";
    public static final String FINDER_REMINDER_SAVE_CLICK = "reminder_save_click";
    public static final String FINDER_REMINDER_TIME_QUANTITY = "reminder_time_quantity";
    public static final String FINDER_REMINDER_USER_ALERT_VIEW = "user_alert_view";
    public static final String FINDER_SCREEN_TYPE_PREFIX = "finder_";
    public static final String FINDER_SEARCH_KEYWORD = "search_keyword";
    public static final String FINDER_SEARCH_KEYWORD_RANKING = "search_keyword_ranking";
    public static final String FINDER_SORT_BAR_NAME_TRACK_ACTION = "tab_name";
    public static final String FINDER_SORT_BAR_ORDER_TRACK_ACTION = "tab_order";
    public static final String FINDER_SORT_BAR_TRACK_ACTION = "sort_tab_click";
    public static final String FINDER_WAIT_TIME_REVERSAL_SORT = "waitTimeDescending";
    public static final String FINDER_WAIT_TIME_SORT = "waitTimeAscending";
    public static final FinderAnalyticsConstants INSTANCE = new FinderAnalyticsConstants();
    public static final String MAIN_MAP_LIST_SCREEN_TYPE = "list";
    public static final String MAIN_MAP_PAGE_NAME = "content/map";
    public static final String MAIN_MAP_SCREEN_TYPE = "map";
    public static final String NAVIGATION_HOMEPAGE_TO_FINDER_DETAIL = "homepage";
    public static final String NAVIGATION_NEARBY_TO_FINDER_DETAIL = "nearby_facility";
    public static final String NAVIGATION_OTHER_TO_FINDER_DETAIL = "other";
    public static final String NAVIGATION_PROMO_TO_FINDER_DETAIL = "best_sellers";
    public static final String NOTIFICATION_PERMISSION_POPUP_WINDOW_GO_TO_SETTING = "go_to_setting";
    public static final String NOTIFICATION_PERMISSION_POPUP_WINDOW_NOT_FOR_NOW = "not_for_now";
    public static final String SEARCH_APPLY_CLICK_ACTION = "search_apply_click";
    public static final String SEARCH_ICON_CLICK_ACTION = "search_icon_click";
    public static final String SEARCH_RESULTS_NUMBER_ZERO = "0";
    public static final String SEARCH_RESULTS_ORDER_ZERO = "0/0";
    public static final String SEARCH_RESULT_ACTION = "search_result";
    public static final String SEARCH_RESULT_CLICK_ACTION = "search_result_click";

    private FinderAnalyticsConstants() {
    }

    public final String buildDSPDetailMapPageName(String entityType, String facilityId) {
        if (entityType == null) {
            entityType = "";
        }
        return "content/findonmap/" + FacilityAnalyticsHelperUtilsKt.formatEntityType(entityType) + "/" + facilityId;
    }

    public final String buildDSPDetailPageName(String entityType, String facilityId) {
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        return "tools/standbypass/detail/" + FacilityAnalyticsHelperUtilsKt.formatEntityType(entityType) + "/" + facilityId;
    }

    public final String buildFinderCategory(String finderCategory) {
        return FINDER_SCREEN_TYPE_PREFIX + FacilityAnalyticsHelperUtilsKt.formatEntityType(finderCategory);
    }

    public final String buildFinderDetailMapPageName(String entityType, String facilityId) {
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        return "content/findonmap/" + FacilityAnalyticsHelperUtilsKt.formatEntityType(entityType) + "/" + facilityId;
    }

    public final String buildFinderDetailMapScreenType() {
        return "find_on_map";
    }

    public final String buildFinderDetailPageName(String entityType, String facilityId) {
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        return "content/finder/" + FacilityAnalyticsHelperUtilsKt.formatEntityType(entityType) + "/" + facilityId;
    }

    public final String buildFinderDetailScreenType(String entityType) {
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        return "detail_" + FacilityAnalyticsHelperUtilsKt.formatEntityType(entityType);
    }

    public final String getDetailPageType(boolean isDinning, boolean isBestSellersEnter) {
        if (isBestSellersEnter) {
            return "fnb_detail";
        }
        return isDinning ? "dining_detail" : "";
    }

    public final String getFinderDetailPageType(boolean isBestSellersEnter) {
        return isBestSellersEnter ? "special_detail" : "default_detail";
    }

    public final String getTrackingEntityType(String entityType) {
        return (entityType == null || entityType.length() == 0) ? "" : FacilityAnalyticsHelperUtilsKt.formatEntityType(entityType);
    }
}
