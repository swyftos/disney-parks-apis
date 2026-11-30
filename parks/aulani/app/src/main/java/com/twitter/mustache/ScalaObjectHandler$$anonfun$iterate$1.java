package com.twitter.mustache;

import com.github.mustachejava.Iteration;
import java.io.Serializable;
import java.io.Writer;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.ObjectRef;

/* JADX INFO: compiled from: ScalaObjectHandler.scala */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class ScalaObjectHandler$$anonfun$iterate$1 extends AbstractFunction1 implements Serializable {
    public static final long serialVersionUID = 0;
    private final /* synthetic */ ScalaObjectHandler $outer;
    private final /* synthetic */ Iteration iteration$1;
    private final /* synthetic */ ObjectRef newWriter$1;
    private final /* synthetic */ Object[] scopes$1;

    public ScalaObjectHandler$$anonfun$iterate$1(ScalaObjectHandler scalaObjectHandler, Iteration iteration, Object[] objArr, ObjectRef objectRef) {
        scalaObjectHandler.getClass();
        this.$outer = scalaObjectHandler;
        this.iteration$1 = iteration;
        this.scopes$1 = objArr;
        this.newWriter$1 = objectRef;
    }

    public final /* bridge */ /* synthetic */ Object apply(Object obj) {
        m367apply(obj);
        return BoxedUnit.UNIT;
    }

    /* JADX INFO: renamed from: apply, reason: collision with other method in class */
    public final void m367apply(Object obj) {
        ObjectRef objectRef = this.newWriter$1;
        objectRef.elem = this.iteration$1.next((Writer) objectRef.elem, this.$outer.coerce(obj), this.scopes$1);
    }
}
