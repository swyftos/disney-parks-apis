package com.snap.camerakit.lenses;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.internal.n36;
import com.snap.camerakit.internal.vc0;
import com.snap.camerakit.internal.wy4;
import com.venuenext.vncoredata.utils.Utils;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\b\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00070\u0001¢\u0006\u0004\b\b\u0010\u0006\u001a\u001f\u0010\u000b\u001a\u00020\u0004*\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\n0\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000e\u001a\u00020\u0004*\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\r0\u0001¢\u0006\u0004\b\u000e\u0010\f\u001a\u001f\u0010\u0010\u001a\u00020\u0004*\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0001¢\u0006\u0004\b\u0010\u0010\f\u001a\u001f\u0010\u0013\u001a\u00020\u0004*\u00020\u00112\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00120\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0016\u001a\u00020\u0004*\u00020\u00112\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00150\u0001¢\u0006\u0004\b\u0016\u0010\u0014\u001a\u001f\u0010\u0018\u001a\u00020\u0004*\u00020\u00112\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00170\u0001¢\u0006\u0004\b\u0018\u0010\u0014\u001a\u001f\u0010\u001a\u001a\u00020\u0004*\u00020\u00112\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00190\u0001¢\u0006\u0004\b\u001a\u0010\u0014\"\u0014\u0010\u001c\u001a\u00020\u001b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/snap/camerakit/lenses/LensesComponent$Repository$Result;", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "callback", "Lcom/snap/camerakit/internal/u92;", "whenHasFirst", "(Lcom/snap/camerakit/lenses/LensesComponent$Repository$Result;Lcom/snap/camerakit/common/Consumer;)V", Utils.Str.EMPTY_STRING, "whenHasSome", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$Event;", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$Event$Applied;", "whenApplied", "(Lcom/snap/camerakit/lenses/LensesComponent$Processor$Event;Lcom/snap/camerakit/common/Consumer;)V", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$Event$FirstFrameProcessed;", "whenFirstFrameProcessed", "Lcom/snap/camerakit/lenses/LensesComponent$Processor$Event$Idle;", "whenIdle", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event;", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event$Activated;", "whenActivated", "(Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event;Lcom/snap/camerakit/common/Consumer;)V", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event$Activated$Idle;", "whenActivatedIdle", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event$Activated$WithLens;", "whenActivatedWithLens", "Lcom/snap/camerakit/lenses/LensesComponent$Carousel$Event$Deactivated;", "whenDeactivated", Utils.Str.EMPTY_STRING, "LENS_GROUP_ID_BUNDLED", "Ljava/lang/String;", "camera-kit-core_release"}, k = 2, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class Lenses {
    public static final String LENS_GROUP_ID_BUNDLED = "com.snap.camerakit.lenses.bundled";

    public static final void whenActivated(LensesComponent.Carousel.Event event, Consumer<LensesComponent.Carousel.Event.Activated> consumer) {
        vc0.j(event, "<this>");
        vc0.j(consumer, "callback");
        if (event instanceof LensesComponent.Carousel.Event.Activated) {
            consumer.accept(event);
        }
    }

    public static final void whenActivatedIdle(LensesComponent.Carousel.Event event, Consumer<LensesComponent.Carousel.Event.Activated.Idle> consumer) {
        vc0.j(event, "<this>");
        vc0.j(consumer, "callback");
        if (event instanceof LensesComponent.Carousel.Event.Activated.Idle) {
            consumer.accept(event);
        }
    }

    public static final void whenActivatedWithLens(LensesComponent.Carousel.Event event, Consumer<LensesComponent.Carousel.Event.Activated.WithLens> consumer) {
        vc0.j(event, "<this>");
        vc0.j(consumer, "callback");
        if (event instanceof LensesComponent.Carousel.Event.Activated.WithLens) {
            consumer.accept(event);
        }
    }

    public static final void whenApplied(LensesComponent.Processor.Event event, Consumer<LensesComponent.Processor.Event.Applied> consumer) {
        vc0.j(event, "<this>");
        vc0.j(consumer, "callback");
        if (event instanceof LensesComponent.Processor.Event.Applied) {
            consumer.accept(event);
        }
    }

    public static final void whenDeactivated(LensesComponent.Carousel.Event event, Consumer<LensesComponent.Carousel.Event.Deactivated> consumer) {
        vc0.j(event, "<this>");
        vc0.j(consumer, "callback");
        if (event instanceof LensesComponent.Carousel.Event.Deactivated) {
            consumer.accept(event);
        }
    }

    public static final void whenFirstFrameProcessed(LensesComponent.Processor.Event event, Consumer<LensesComponent.Processor.Event.FirstFrameProcessed> consumer) {
        vc0.j(event, "<this>");
        vc0.j(consumer, "callback");
        if (event instanceof LensesComponent.Processor.Event.FirstFrameProcessed) {
            consumer.accept(event);
        }
    }

    public static final void whenHasFirst(LensesComponent.Repository.Result result, final Consumer<LensesComponent.Lens> consumer) {
        vc0.j(result, "<this>");
        vc0.j(consumer, "callback");
        whenHasSome(result, new Consumer() { // from class: com.snap.camerakit.lenses.a
            public final void accept(Object obj) {
                Lenses.whenHasFirst$lambda$0(consumer, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void whenHasFirst$lambda$0(Consumer consumer, List list) {
        vc0.j(consumer, "$callback");
        vc0.i(list, "lenses");
        consumer.accept(wy4.o(list));
    }

    public static final void whenHasSome(LensesComponent.Repository.Result result, Consumer<List<LensesComponent.Lens>> consumer) {
        vc0.j(result, "<this>");
        vc0.j(consumer, "callback");
        if (result instanceof LensesComponent.Repository.Result.Some) {
            consumer.accept(((LensesComponent.Repository.Result.Some) result).getLenses());
        }
    }

    public static final void whenIdle(LensesComponent.Processor.Event event, Consumer<LensesComponent.Processor.Event.Idle> consumer) {
        vc0.j(event, "<this>");
        vc0.j(consumer, "callback");
        if (event instanceof LensesComponent.Processor.Event.Idle) {
            consumer.accept(event);
        }
    }
}
