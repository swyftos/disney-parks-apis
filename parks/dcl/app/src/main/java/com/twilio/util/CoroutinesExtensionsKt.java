package com.twilio.util;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: CoroutinesExtensions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032#\b\u0002\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00060\u0005H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, d2 = {"newChildCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "context", "Lkotlin/coroutines/CoroutineContext;", "jobFactory", "Lkotlin/Function1;", "Lkotlinx/coroutines/Job;", "Lkotlin/ParameterName;", "name", Message.Thread.PARENT_ATTRIBUTE_NAME, "shared-internal_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class CoroutinesExtensionsKt {

    /* JADX INFO: renamed from: com.twilio.util.CoroutinesExtensionsKt$newChildCoroutineScope$1, reason: invalid class name */
    /* JADX INFO: compiled from: CoroutinesExtensions.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nCoroutinesExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutinesExtensions.kt\ncom/twilio/util/CoroutinesExtensionsKt$newChildCoroutineScope$1\n*L\n1#1,25:1\n*E\n"})
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Job, CompletableJob> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1, SupervisorKt.class, "SupervisorJob", "SupervisorJob(Lkotlinx/coroutines/Job;)Lkotlinx/coroutines/CompletableJob;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CompletableJob invoke(Job job) {
            return SupervisorKt.SupervisorJob(job);
        }
    }

    public static /* synthetic */ CoroutineScope newChildCoroutineScope$default(CoroutineScope coroutineScope, CoroutineContext context, Function1 jobFactory, int i, Object obj) {
        if ((i & 1) != 0) {
            context = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            jobFactory = AnonymousClass1.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jobFactory, "jobFactory");
        return CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.CoroutineContextKt.newCoroutineContext(coroutineScope, context.plus((Job) jobFactory.invoke(JobKt.getJob(coroutineScope.getCoroutineContext())))));
    }

    public static final CoroutineScope newChildCoroutineScope(CoroutineScope coroutineScope, CoroutineContext context, Function1<? super Job, ? extends Job> jobFactory) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jobFactory, "jobFactory");
        return CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.CoroutineContextKt.newCoroutineContext(coroutineScope, context.plus(jobFactory.invoke(JobKt.getJob(coroutineScope.getCoroutineContext())))));
    }
}
