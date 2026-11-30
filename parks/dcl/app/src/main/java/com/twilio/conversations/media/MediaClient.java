package com.twilio.conversations.media;

import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.twilio.conversations.MediaUploadListener;
import com.twilio.util.ErrorReason;
import com.twilio.util.ExpirableCache;
import com.twilio.util.InternalUtilsKt;
import com.twilio.util.ListenableInputKt;
import com.twilio.util.TwilioException;
import com.twilio.util.TwilioLogger;
import com.twilio.util.TwilioLoggerKt;
import io.ktor.utils.io.core.Input;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.asn1.eac.EACTags;
import org.jivesoftware.smackx.jingle.element.JingleContentTransport;

/* JADX INFO: compiled from: MediaClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0010H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0012H\u0082@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0019J(\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010H\u0086@¢\u0006\u0002\u0010\u0013J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000eJ\u0006\u0010!\u001a\u00020\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/twilio/conversations/media/MediaClient;", "", JingleContentTransport.ELEMENT, "Lcom/twilio/conversations/media/MediaTransport;", "maxActiveUploads", "", "downloadUrlsCacheFlushInterval", "", "<init>", "(Lcom/twilio/conversations/media/MediaTransport;IJ)V", "semaphore", "Lkotlinx/coroutines/sync/Semaphore;", "temporaryDownloadUrlsCache", "Lcom/twilio/util/ExpirableCache;", "", "upload", "", OnBoardMetricsAnalyticsConstants.ITEMS, "Lcom/twilio/conversations/media/MediaUploadItem;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadItem", "item", "(Lcom/twilio/conversations/media/MediaUploadItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadJsonMediaAsText", "mediaSid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTemporaryContentUrl", "getTemporaryContentUrlList", "", "mediaSids", "updateToken", "", "token", "shutdown", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaClient.kt\ncom/twilio/conversations/media/MediaClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ExpirableCache.kt\ncom/twilio/util/ExpirableCache\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,101:1\n1#2:102\n1#2:104\n46#3:103\n47#3,3:105\n1863#4,2:108\n*S KotlinDebug\n*F\n+ 1 MediaClient.kt\ncom/twilio/conversations/media/MediaClient\n*L\n68#1:104\n68#1:103\n68#1:105,3\n77#1:108,2\n*E\n"})
public class MediaClient {
    private final Semaphore semaphore;
    private final ExpirableCache<String, String> temporaryDownloadUrlsCache;
    private final MediaTransport transport;

    /* JADX INFO: renamed from: com.twilio.conversations.media.MediaClient$downloadJsonMediaAsText$1, reason: invalid class name */
    /* JADX INFO: compiled from: MediaClient.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.conversations.media.MediaClient", f = "MediaClient.kt", i = {0}, l = {64, EACTags.ELEMENT_LIST}, m = "downloadJsonMediaAsText", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaClient.this.downloadJsonMediaAsText(null, this);
        }
    }

    /* JADX INFO: renamed from: com.twilio.conversations.media.MediaClient$getTemporaryContentUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaClient.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.conversations.media.MediaClient", f = "MediaClient.kt", i = {0, 0}, l = {70}, m = "getTemporaryContentUrl", n = {"mediaSid", "this_$iv"}, s = {"L$0", "L$1"})
    static final class C14861 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14861(Continuation<? super C14861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaClient.this.getTemporaryContentUrl(null, this);
        }
    }

    /* JADX INFO: renamed from: com.twilio.conversations.media.MediaClient$getTemporaryContentUrlList$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaClient.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.conversations.media.MediaClient", f = "MediaClient.kt", i = {0, 0}, l = {89}, m = "getTemporaryContentUrlList", n = {"this", "cachedUrls"}, s = {"L$0", "L$1"})
    static final class C14871 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14871(Continuation<? super C14871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaClient.this.getTemporaryContentUrlList(null, this);
        }
    }

    /* JADX INFO: renamed from: com.twilio.conversations.media.MediaClient$uploadItem$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaClient.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.conversations.media.MediaClient", f = "MediaClient.kt", i = {0, 0, 1, 1}, l = {48, 51}, m = "uploadItem", n = {"this", "item", "this", "item"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C14881 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14881(Continuation<? super C14881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaClient.this.uploadItem(null, this);
        }
    }

    public MediaClient(MediaTransport transport, int i, long j) {
        Intrinsics.checkNotNullParameter(transport, "transport");
        this.transport = transport;
        this.semaphore = SemaphoreKt.Semaphore$default(i, 0, 2, null);
        this.temporaryDownloadUrlsCache = new ExpirableCache<>(j);
    }

    public /* synthetic */ MediaClient(MediaTransport mediaTransport, int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(mediaTransport, i, (i2 & 4) != 0 ? 180000L : j);
    }

    /* JADX INFO: renamed from: com.twilio.conversations.media.MediaClient$upload$2, reason: invalid class name */
    /* JADX INFO: compiled from: MediaClient.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.conversations.media.MediaClient$upload$2", f = "MediaClient.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMediaClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaClient.kt\ncom/twilio/conversations/media/MediaClient$upload$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,101:1\n1557#2:102\n1628#2,3:103\n*S KotlinDebug\n*F\n+ 1 MediaClient.kt\ncom/twilio/conversations/media/MediaClient$upload$2\n*L\n29#1:102\n29#1:103,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        final /* synthetic */ List<MediaUploadItem> $items;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MediaClient this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<MediaUploadItem> list, MediaClient mediaClient, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$items = list;
            this.this$0 = mediaClient;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$items, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            List<MediaUploadItem> list = this.$items;
            MediaClient mediaClient = this.this$0;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new MediaClient$upload$2$jobs$1$1(mediaClient, (MediaUploadItem) it.next(), null), 3, null));
            }
            this.label = 1;
            Object objAwaitAll = AwaitKt.awaitAll(arrayList, this);
            return objAwaitAll == coroutine_suspended ? coroutine_suspended : objAwaitAll;
        }
    }

    public final Object upload(List<MediaUploadItem> list, Continuation<? super List<String>> continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(list, this, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00da, code lost:
    
        if (r12 == r7) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object uploadItem(final MediaUploadItem mediaUploadItem, Continuation<? super String> continuation) throws TwilioException {
        C14881 c14881;
        Object objM7411constructorimpl;
        MediaClient mediaClient;
        MediaUploadItem mediaUploadItem2;
        if (continuation instanceof C14881) {
            c14881 = (C14881) continuation;
            int i = c14881.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c14881.label = i - Integer.MIN_VALUE;
            } else {
                c14881 = new C14881(continuation);
            }
        } else {
            c14881 = new C14881(continuation);
        }
        C14881 c14882 = c14881;
        Object twilioException = c14882.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c14882.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    mediaUploadItem = (MediaUploadItem) c14882.L$1;
                    this = (MediaClient) c14882.L$0;
                    ResultKt.throwOnFailure(twilioException);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mediaUploadItem2 = (MediaUploadItem) c14882.L$1;
                    mediaClient = (MediaClient) c14882.L$0;
                    ResultKt.throwOnFailure(twilioException);
                }
                TwilioException twilioException2 = (TwilioException) twilioException;
                TwilioLoggerKt.getLogger(mediaClient).e("Error uploading file:", twilioException2);
                MediaUploadListener listener = mediaUploadItem2.getListener();
                if (listener != null) {
                    listener.onFailed(twilioException2.getErrorInfo());
                    throw twilioException2;
                }
                throw twilioException2;
            }
            ResultKt.throwOnFailure(twilioException);
            MediaUploadListener listener2 = mediaUploadItem.getListener();
            if (listener2 != null) {
                listener2.onStarted();
            }
            Input listenableInput = ListenableInputKt.toListenableInput(mediaUploadItem.getInput(), new Function1() { // from class: com.twilio.conversations.media.MediaClient$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MediaClient.uploadItem$lambda$0(mediaUploadItem, ((Long) obj).longValue());
                }
            });
            Result.Companion companion = Result.INSTANCE;
            MediaTransport mediaTransport = this.transport;
            String filename = mediaUploadItem.getFilename();
            String contentType = mediaUploadItem.getContentType();
            String value = mediaUploadItem.getCategory().getValue();
            c14882.L$0 = this;
            c14882.L$1 = mediaUploadItem;
            c14882.label = 1;
            twilioException = mediaTransport.uploadFile(filename, contentType, value, listenableInput, c14882);
            if (twilioException == coroutine_suspended) {
            }
            return coroutine_suspended;
            objM7411constructorimpl = Result.m7411constructorimpl((String) twilioException);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
        }
        MediaUploadItem mediaUploadItem3 = mediaUploadItem;
        mediaClient = this;
        mediaUploadItem2 = mediaUploadItem3;
        Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
        if (thM7414exceptionOrNullimpl != null) {
            ErrorReason errorReason = ErrorReason.MediaUploadError;
            c14882.L$0 = mediaClient;
            c14882.L$1 = mediaUploadItem2;
            c14882.label = 2;
            twilioException = InternalUtilsKt.toTwilioException(thM7414exceptionOrNullimpl, errorReason, c14882);
        } else {
            String str = (String) objM7411constructorimpl;
            TwilioLogger.d$default(TwilioLoggerKt.getLogger(mediaClient), "File uploaded successfully: " + mediaUploadItem2.getFilename(), (Throwable) null, 2, (Object) null);
            MediaUploadListener listener3 = mediaUploadItem2.getListener();
            if (listener3 != null) {
                listener3.onCompleted(str);
            }
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit uploadItem$lambda$0(MediaUploadItem item, long j) {
        Intrinsics.checkNotNullParameter(item, "$item");
        MediaUploadListener listener = item.getListener();
        if (listener != null) {
            listener.onProgress(j);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object downloadJsonMediaAsText(String str, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object temporaryContentUrl = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(temporaryContentUrl);
            TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "downloadJsonMedia: " + str, (Throwable) null, 2, (Object) null);
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            temporaryContentUrl = getTemporaryContentUrl(str, anonymousClass1);
            if (temporaryContentUrl != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(temporaryContentUrl);
            return temporaryContentUrl;
        }
        this = (MediaClient) anonymousClass1.L$0;
        ResultKt.throwOnFailure(temporaryContentUrl);
        MediaTransport mediaTransport = this.transport;
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
        Object objDownloadFileAsText = mediaTransport.downloadFileAsText((String) temporaryContentUrl, anonymousClass1);
        return objDownloadFileAsText == coroutine_suspended ? coroutine_suspended : objDownloadFileAsText;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getTemporaryContentUrl(String str, Continuation<? super String> continuation) {
        C14861 c14861;
        ExpirableCache<String, String> expirableCache;
        if (continuation instanceof C14861) {
            c14861 = (C14861) continuation;
            int i = c14861.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c14861.label = i - Integer.MIN_VALUE;
            } else {
                c14861 = new C14861(continuation);
            }
        } else {
            c14861 = new C14861(continuation);
        }
        Object obj = c14861.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c14861.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ExpirableCache<String, String> expirableCache2 = this.temporaryDownloadUrlsCache;
            String str2 = expirableCache2.get(str);
            if (str2 != null) {
                return str2;
            }
            TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "getTemporaryContentUrl: " + str, (Throwable) null, 2, (Object) null);
            MediaTransport mediaTransport = this.transport;
            c14861.L$0 = str;
            c14861.L$1 = expirableCache2;
            c14861.label = 1;
            Object temporaryContentUrl = mediaTransport.getTemporaryContentUrl(str, c14861);
            if (temporaryContentUrl == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = temporaryContentUrl;
            expirableCache = expirableCache2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            expirableCache = (ExpirableCache) c14861.L$1;
            str = (String) c14861.L$0;
            ResultKt.throwOnFailure(obj);
        }
        String str3 = (String) obj;
        ((ExpirableCache) expirableCache).map.put(str, str3);
        return str3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getTemporaryContentUrlList(List<String> list, Continuation<? super Map<String, String>> continuation) {
        C14871 c14871;
        Map linkedHashMap;
        Object temporaryContentUrlList;
        if (continuation instanceof C14871) {
            c14871 = (C14871) continuation;
            int i = c14871.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c14871.label = i - Integer.MIN_VALUE;
            } else {
                c14871 = new C14871(continuation);
            }
        } else {
            c14871 = new C14871(continuation);
        }
        Object obj = c14871.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c14871.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            linkedHashMap = new LinkedHashMap();
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                String str2 = this.temporaryDownloadUrlsCache.get(str);
                if (str2 != null) {
                    linkedHashMap.put(str, str2);
                } else {
                    Boxing.boxBoolean(arrayList.add(str));
                }
            }
            if (arrayList.isEmpty()) {
                TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "getTemporaryContentUrlList: All urls are cached: " + linkedHashMap.keySet(), (Throwable) null, 2, (Object) null);
                return linkedHashMap;
            }
            TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "getTemporaryContentUrlList: cached sids: " + linkedHashMap.keySet() + AbstractJsonLexerKt.END_OBJ, (Throwable) null, 2, (Object) null);
            TwilioLogger.d$default(TwilioLoggerKt.getLogger(this), "getTemporaryContentUrlList: sidsForRequest: " + arrayList, (Throwable) null, 2, (Object) null);
            MediaTransport mediaTransport = this.transport;
            c14871.L$0 = this;
            c14871.L$1 = linkedHashMap;
            c14871.label = 1;
            temporaryContentUrlList = mediaTransport.getTemporaryContentUrlList(arrayList, c14871);
            if (temporaryContentUrlList == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Map map = (Map) c14871.L$1;
            MediaClient mediaClient = (MediaClient) c14871.L$0;
            ResultKt.throwOnFailure(obj);
            linkedHashMap = map;
            this = mediaClient;
            temporaryContentUrlList = obj;
        }
        Map<String, ? extends String> map2 = (Map) temporaryContentUrlList;
        this.temporaryDownloadUrlsCache.putAll(map2);
        return MapsKt.plus(linkedHashMap, map2);
    }

    public final void updateToken(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.transport.setToken(token);
    }

    public final void shutdown() {
        this.transport.shutdown();
    }
}
