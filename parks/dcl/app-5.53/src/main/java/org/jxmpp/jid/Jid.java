package org.jxmpp.jid;

import java.io.Serializable;
import org.jxmpp.jid.parts.Domainpart;
import org.jxmpp.jid.parts.Localpart;
import org.jxmpp.jid.parts.Resourcepart;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public interface Jid extends Comparable<Jid>, CharSequence, Serializable {
    BareJid asBareJid();

    DomainBareJid asDomainBareJid();

    DomainFullJid asDomainFullJidIfPossible();

    EntityBareJid asEntityBareJidIfPossible();

    EntityBareJid asEntityBareJidOrThrow();

    EntityFullJid asEntityFullJidIfPossible();

    EntityFullJid asEntityFullJidOrThrow();

    EntityJid asEntityJidIfPossible();

    FullJid asFullJidIfPossible();

    EntityFullJid asFullJidOrThrow();

    String asUrlEncodedString();

    boolean equals(CharSequence charSequence);

    Domainpart getDomain();

    Localpart getLocalpartOrNull();

    Localpart getLocalpartOrThrow();

    Resourcepart getResourceOrEmpty();

    Resourcepart getResourceOrNull();

    Resourcepart getResourceOrThrow();

    boolean hasLocalpart();

    boolean hasNoResource();

    boolean hasResource();

    boolean isDomainBareJid();

    boolean isDomainFullJid();

    boolean isEntityBareJid();

    boolean isEntityFullJid();

    boolean isEntityJid();

    @Override // java.lang.CharSequence
    String toString();
}
