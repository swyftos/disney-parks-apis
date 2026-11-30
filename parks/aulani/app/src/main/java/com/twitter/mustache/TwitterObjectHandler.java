package com.twitter.mustache;

import com.twitter.util.Future;
import java.util.concurrent.Callable;
import scala.ScalaObject;
import scala.reflect.ScalaSignature;

/* JADX INFO: compiled from: TwitterObjectHandler.scala */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@ScalaSignature(bytes = "\u0006\u0001\u00152\u0001\"\u0001\u0002\u0005\u0002\u0003\u0005\t!\u0003\u0002\u0015)^LG\u000f^3s\u001f\nTWm\u0019;IC:$G.\u001a:\u000b\u0005\r!\u0011\u0001C7vgR\f7\r[3\u000b\u0005\u00151\u0011a\u0002;xSR$XM\u001d\u0006\u0002\u000f\u0005\u00191m\\7\u0004\u0001M\u0019\u0001A\u0003\b\u0011\u0005-aQ\"\u0001\u0002\n\u00055\u0011!AE*dC2\fwJ\u00196fGRD\u0015M\u001c3mKJ\u0004\"a\u0004\n\u000e\u0003AQ\u0011!E\u0001\u0006g\u000e\fG.Y\u0005\u0003'A\u00111bU2bY\u0006|%M[3di\")Q\u0003\u0001C\u0001-\u00051A(\u001b8jiz\"\u0012a\u0006\t\u0003\u0017\u0001AQ!\u0007\u0001\u0005Bi\taaY8fe\u000e,GCA\u000e$!\ta\u0012%D\u0001\u001e\u0015\tqr$\u0001\u0003mC:<'\"\u0001\u0011\u0002\t)\fg/Y\u0005\u0003Eu\u0011aa\u00142kK\u000e$\b\"\u0002\u0013\u0019\u0001\u0004Y\u0012!\u0002<bYV,\u0007")
public class TwitterObjectHandler extends ScalaObjectHandler implements ScalaObject {
    @Override // com.twitter.mustache.ScalaObjectHandler, com.github.mustachejava.reflect.BaseObjectHandler, com.github.mustachejava.ObjectHandler
    public Object coerce(Object obj) {
        if (obj instanceof Future) {
            final Future future = (Future) obj;
            return new Callable<Object>(this) { // from class: com.twitter.mustache.TwitterObjectHandler$$anon$1
                private final /* synthetic */ TwitterObjectHandler $outer;

                {
                    this.getClass();
                    this.$outer = this;
                }

                @Override // java.util.concurrent.Callable
                public Object call() {
                    return this.$outer.coerce(future.get());
                }
            };
        }
        return super.coerce(obj);
    }
}
