# 🇨🇳 Shanghai Disney Resort — API Specification (`v14.1`)

> **Package ID :** `com.disney.shanghaidisneyresort_goo`  
> **Version analysée :** `14.1`  
> **Architecture :** Native Android + Cocos/AR (`zootopia-ar`), infrastructure cloud régionale dédiée (`*.shanghaidisneyresort.com`).

---

## 1. Domaines & Infrastructure de Production

| Rôle | Domaine / Base URL |
| :--- | :--- |
| **API Gateway Principale** | `https://app.apigw.shanghaidisneyresort.com` (`/shdr-acp-java/api/`) |
| **OAuth / Authentification** | `https://authorization.shanghaidisneyresort.com/curoauth/v1` |
| **Commerce / DPA / Ticketing** | `https://central.shanghaidisneyresort.com` |
| **Destinations Disney** | `https://api.wdpro.disney.go.com/mobile-service/public/destinations` |
| **Zootopia AR** | `https://prod.api.zootopia-ar.shanghaidisneyresort.com` |
| **Cartes & Médias** | `https://wdpromedia.shanghaidisneyresort.com/media/maps/prod/` · `https://static.shanghaidisneyresort.com` |

---

## 2. Endpoints Extraits

* **Authentification :** `https://authorization.shanghaidisneyresort.com/curoauth/v1`
* **Backend Java SHDR :** `/shdr-acp-java/`, `/shdr-acp-java/api/`
* **Billetterie, Pass Annuel & DPA (Disney Premier Access / Standby Pass) :**
  * `/api/v1/tickets/dcs`, `/api/v4/index`
  * `/commerce/dpa/dsp-schedules` *(horaires Disney Standby Pass / Premier Access)*
  * `/commerce/epep/shdr-early-park-entry-pass/linkTicket?module=standby_pass`
  * `/commerce/ticketing-v2/tickets/`
  * `/commerce/ticketing-v2/tickets/products/shdr-theme-park-renewal?categoryId=AnnualPass`
  * `/commerce/ticketing-v2/tickets/products/shdr-theme-park-upgrade?categoryId=AnnualPass`
  * `/commerce/ecoupon/products/redemption?ecouponVisualId=`
  * `/commerce/binding?action=%s&vid=%s` · `/commerce/binding/profile/link/detail`
* **Panier & Commandes :** `/shdr-cart-core-service`, `/shdr-cart-order-service`
* **Reconnaissance Faciale (Entrée / Pass) :** `https://static.shanghaidisneyresort.com/facial-recognition-view-assembler-service`
