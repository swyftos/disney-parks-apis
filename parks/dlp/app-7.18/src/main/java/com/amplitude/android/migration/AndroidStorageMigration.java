package com.amplitude.android.migration;

import com.amplitude.android.storage.AndroidStorageV2;
import com.amplitude.common.Logger;
import com.amplitude.core.Storage;
import com.amplitude.core.events.Plan;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\b\u001a\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u0011\u0010\u000b\u001a\u00020\tH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u0019\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u0011\u0010\u0010\u001a\u00020\tH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/amplitude/android/migration/AndroidStorageMigration;", "", Plan.AMP_PLAN_SOURCE, "Lcom/amplitude/android/storage/AndroidStorageV2;", "destination", "logger", "Lcom/amplitude/common/Logger;", "(Lcom/amplitude/android/storage/AndroidStorageV2;Lcom/amplitude/android/storage/AndroidStorageV2;Lcom/amplitude/common/Logger;)V", "execute", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "moveEventsToDestination", "moveSimpleValue", "key", "Lcom/amplitude/core/Storage$Constants;", "(Lcom/amplitude/core/Storage$Constants;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "moveSimpleValues", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidStorageMigration {
    private final AndroidStorageV2 destination;
    private final Logger logger;
    private final AndroidStorageV2 source;

    /* JADX INFO: renamed from: com.amplitude.android.migration.AndroidStorageMigration$execute$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidStorageMigration.this.execute(this);
        }
    }

    /* JADX INFO: renamed from: com.amplitude.android.migration.AndroidStorageMigration$moveEventsToDestination$1, reason: invalid class name and case insensitive filesystem */
    static final class C00931 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C00931(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidStorageMigration.this.moveEventsToDestination(this);
        }
    }

    /* JADX INFO: renamed from: com.amplitude.android.migration.AndroidStorageMigration$moveSimpleValue$1, reason: invalid class name and case insensitive filesystem */
    static final class C00941 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00941(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidStorageMigration.this.moveSimpleValue(null, this);
        }
    }

    /* JADX INFO: renamed from: com.amplitude.android.migration.AndroidStorageMigration$moveSimpleValues$1, reason: invalid class name and case insensitive filesystem */
    static final class C00951 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00951(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidStorageMigration.this.moveSimpleValues(this);
        }
    }

    public AndroidStorageMigration(@NotNull AndroidStorageV2 androidStorageV2, @NotNull AndroidStorageV2 androidStorageV3, @NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(androidStorageV2, Plan.AMP_PLAN_SOURCE);
        Intrinsics.checkNotNullParameter(androidStorageV3, "destination");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.source = androidStorageV2;
        this.destination = androidStorageV3;
        this.logger = logger;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object execute(@NotNull Continuation<? super Unit> continuation) {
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            if (moveEventsToDestination(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 == 1) {
                this = (AndroidStorageMigration) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
        if (this.moveSimpleValues(anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x00cb A[Catch: Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:15:0x0036, B:51:0x0102, B:53:0x0108, B:60:0x0132, B:61:0x015f, B:44:0x00c4, B:46:0x00cb, B:50:0x00ed, B:62:0x0190, B:33:0x0092, B:39:0x00a6, B:41:0x00b7, B:43:0x00bf, B:36:0x0099), top: B:68:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:53:0x0108 A[Catch: Exception -> 0x003b, TRY_LEAVE, TryCatch #0 {Exception -> 0x003b, blocks: (B:15:0x0036, B:51:0x0102, B:53:0x0108, B:60:0x0132, B:61:0x015f, B:44:0x00c4, B:46:0x00cb, B:50:0x00ed, B:62:0x0190, B:33:0x0092, B:39:0x00a6, B:41:0x00b7, B:43:0x00bf, B:36:0x0099), top: B:68:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00ed -> B:51:0x0102). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object moveEventsToDestination(kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instruction units count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amplitude.android.migration.AndroidStorageMigration.moveEventsToDestination(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x008d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x009b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object moveSimpleValues(Continuation continuation) {
        C00951 c00951;
        Storage.Constants constants;
        Storage.Constants constants2;
        Storage.Constants constants3;
        Storage.Constants constants4;
        Storage.Constants constants5;
        Storage.Constants constants6;
        if (continuation instanceof C00951) {
            c00951 = (C00951) continuation;
            int i = c00951.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00951.label = i - Integer.MIN_VALUE;
            } else {
                c00951 = new C00951(continuation);
            }
        } else {
            c00951 = new C00951(continuation);
        }
        Object obj = c00951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00951.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Storage.Constants constants7 = Storage.Constants.PREVIOUS_SESSION_ID;
                c00951.L$0 = this;
                c00951.label = 1;
                if (moveSimpleValue(constants7, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants = Storage.Constants.LAST_EVENT_TIME;
                c00951.L$0 = this;
                c00951.label = 2;
                if (this.moveSimpleValue(constants, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants2 = Storage.Constants.LAST_EVENT_ID;
                c00951.L$0 = this;
                c00951.label = 3;
                if (this.moveSimpleValue(constants2, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants3 = Storage.Constants.OPT_OUT;
                c00951.L$0 = this;
                c00951.label = 4;
                if (this.moveSimpleValue(constants3, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants4 = Storage.Constants.Events;
                c00951.L$0 = this;
                c00951.label = 5;
                if (this.moveSimpleValue(constants4, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants5 = Storage.Constants.APP_VERSION;
                c00951.L$0 = this;
                c00951.label = 6;
                if (this.moveSimpleValue(constants5, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants6 = Storage.Constants.APP_BUILD;
                c00951.L$0 = null;
                c00951.label = 7;
                if (this.moveSimpleValue(constants6, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                this = (AndroidStorageMigration) c00951.L$0;
                ResultKt.throwOnFailure(obj);
                constants = Storage.Constants.LAST_EVENT_TIME;
                c00951.L$0 = this;
                c00951.label = 2;
                if (this.moveSimpleValue(constants, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants2 = Storage.Constants.LAST_EVENT_ID;
                c00951.L$0 = this;
                c00951.label = 3;
                if (this.moveSimpleValue(constants2, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants3 = Storage.Constants.OPT_OUT;
                c00951.L$0 = this;
                c00951.label = 4;
                if (this.moveSimpleValue(constants3, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants4 = Storage.Constants.Events;
                c00951.L$0 = this;
                c00951.label = 5;
                if (this.moveSimpleValue(constants4, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants5 = Storage.Constants.APP_VERSION;
                c00951.L$0 = this;
                c00951.label = 6;
                if (this.moveSimpleValue(constants5, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants6 = Storage.Constants.APP_BUILD;
                c00951.L$0 = null;
                c00951.label = 7;
                if (this.moveSimpleValue(constants6, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                this = (AndroidStorageMigration) c00951.L$0;
                ResultKt.throwOnFailure(obj);
                constants2 = Storage.Constants.LAST_EVENT_ID;
                c00951.L$0 = this;
                c00951.label = 3;
                if (this.moveSimpleValue(constants2, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants3 = Storage.Constants.OPT_OUT;
                c00951.L$0 = this;
                c00951.label = 4;
                if (this.moveSimpleValue(constants3, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants4 = Storage.Constants.Events;
                c00951.L$0 = this;
                c00951.label = 5;
                if (this.moveSimpleValue(constants4, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants5 = Storage.Constants.APP_VERSION;
                c00951.L$0 = this;
                c00951.label = 6;
                if (this.moveSimpleValue(constants5, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants6 = Storage.Constants.APP_BUILD;
                c00951.L$0 = null;
                c00951.label = 7;
                if (this.moveSimpleValue(constants6, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 3:
                this = (AndroidStorageMigration) c00951.L$0;
                ResultKt.throwOnFailure(obj);
                constants3 = Storage.Constants.OPT_OUT;
                c00951.L$0 = this;
                c00951.label = 4;
                if (this.moveSimpleValue(constants3, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants4 = Storage.Constants.Events;
                c00951.L$0 = this;
                c00951.label = 5;
                if (this.moveSimpleValue(constants4, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants5 = Storage.Constants.APP_VERSION;
                c00951.L$0 = this;
                c00951.label = 6;
                if (this.moveSimpleValue(constants5, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants6 = Storage.Constants.APP_BUILD;
                c00951.L$0 = null;
                c00951.label = 7;
                if (this.moveSimpleValue(constants6, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 4:
                this = (AndroidStorageMigration) c00951.L$0;
                ResultKt.throwOnFailure(obj);
                constants4 = Storage.Constants.Events;
                c00951.L$0 = this;
                c00951.label = 5;
                if (this.moveSimpleValue(constants4, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants5 = Storage.Constants.APP_VERSION;
                c00951.L$0 = this;
                c00951.label = 6;
                if (this.moveSimpleValue(constants5, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants6 = Storage.Constants.APP_BUILD;
                c00951.L$0 = null;
                c00951.label = 7;
                if (this.moveSimpleValue(constants6, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 5:
                this = (AndroidStorageMigration) c00951.L$0;
                ResultKt.throwOnFailure(obj);
                constants5 = Storage.Constants.APP_VERSION;
                c00951.L$0 = this;
                c00951.label = 6;
                if (this.moveSimpleValue(constants5, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                constants6 = Storage.Constants.APP_BUILD;
                c00951.L$0 = null;
                c00951.label = 7;
                if (this.moveSimpleValue(constants6, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 6:
                this = (AndroidStorageMigration) c00951.L$0;
                ResultKt.throwOnFailure(obj);
                constants6 = Storage.Constants.APP_BUILD;
                c00951.L$0 = null;
                c00951.label = 7;
                if (this.moveSimpleValue(constants6, c00951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 7:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x00c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object moveSimpleValue(Storage.Constants constants, Continuation continuation) {
        C00941 c00941;
        AndroidStorageV2 androidStorageV2;
        if (continuation instanceof C00941) {
            c00941 = (C00941) continuation;
            int i = c00941.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00941.label = i - Integer.MIN_VALUE;
            } else {
                c00941 = new C00941(continuation);
            }
        } else {
            c00941 = new C00941(continuation);
        }
        Object obj = c00941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00941.label;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = this.source.read(constants);
                    if (str == null) {
                        return Unit.INSTANCE;
                    }
                    if (this.destination.read(constants) == null) {
                        this.logger.debug("Migrating " + constants + " with value " + str);
                        AndroidStorageV2 androidStorageV3 = this.destination;
                        c00941.L$0 = this;
                        c00941.L$1 = constants;
                        c00941.label = 1;
                        if (androidStorageV3.write(constants, str, c00941) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    androidStorageV2 = this.source;
                    c00941.L$0 = this;
                    c00941.L$1 = constants;
                    c00941.label = 2;
                    if (androidStorageV2.remove(constants, c00941) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                if (i2 == 1) {
                    constants = (Storage.Constants) c00941.L$1;
                    this = (AndroidStorageMigration) c00941.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                androidStorageV2 = this.source;
                c00941.L$0 = this;
                c00941.L$1 = constants;
                c00941.label = 2;
                if (androidStorageV2.remove(constants, c00941) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception e) {
                this.logger.error("can't write destination " + constants + ": " + e.getMessage());
                return Unit.INSTANCE;
            }
        } catch (Exception e2) {
            this.logger.error("can't move " + constants + ": " + e2.getMessage());
        }
        return Unit.INSTANCE;
    }
}
