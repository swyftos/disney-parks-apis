package org.jivesoftware.smack.filter;

import org.jivesoftware.smack.packet.Stanza;
import org.jivesoftware.smack.util.Predicate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public interface StanzaFilter extends Predicate<Stanza> {
    boolean accept(Stanza stanza);

    @Override // org.jivesoftware.smack.util.Predicate
    default boolean test(Stanza stanza) {
        return accept(stanza);
    }

    default <S extends Stanza> Predicate<S> asPredicate(final Class<?> cls) {
        return new Predicate() { // from class: org.jivesoftware.smack.filter.StanzaFilter$$ExternalSyntheticLambda0
            @Override // org.jivesoftware.smack.util.Predicate
            public final boolean test(Object obj) {
                return StanzaFilter.$r8$lambda$FefdNNRbJv_l2vEJzKI_vlIwJQU(this.f$0, cls, (Stanza) obj);
            }
        };
    }

    static /* synthetic */ boolean $r8$lambda$FefdNNRbJv_l2vEJzKI_vlIwJQU(StanzaFilter stanzaFilter, Class cls, Stanza stanza) {
        stanzaFilter.getClass();
        if (cls.isAssignableFrom(stanza.getClass())) {
            return stanzaFilter.accept(stanza);
        }
        return false;
    }
}
