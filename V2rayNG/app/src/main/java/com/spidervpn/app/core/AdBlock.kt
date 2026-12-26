package com.spidervpn.app.core

/** Bundled ad/tracker blocking (v2.4.0). geosite:category-ads-all from bundled geosite.dat
 *  plus a curated top-domain list as DNS hosts + routing blackhole. First-party domains
 *  (google.com, youtube.com, facebook.com, gstatic.com) are never listed. */
object AdBlock {
    val domains = listOf(
        "doubleclick.net","googlesyndication.com","googleadservices.com","googletagmanager.com",
        "google-analytics.com","adservice.google.com","pagead2.googlesyndication.com",
        "connect.facebook.net","graph.facebook.com","ads.facebook.com",
        "ads.yahoo.com","ad.doubleclick.net","amazon-adsystem.com","scorecardresearch.com",
        "quantserve.com","outbrain.com","taboola.com","criteo.com","criteo.net","adnxs.com",
        "rubiconproject.com","pubmatic.com","openx.net","smartadserver.com","adform.net",
        "adsrvr.org","moatads.com","zedo.com","advertising.com","adroll.com","bidswitch.net",
        "casalemedia.com","contextweb.com","yieldmanager.com","exelator.com","demdex.net",
        "everesttech.net","mathtag.com","bluekai.com","krxd.net","agkn.com","rlcdn.com",
        "tapad.com","sharethis.com","addthis.com","hotjar.com","mixpanel.com","segment.io",
        "amplitude.com","fullstory.com","loggly.com","bugsnag.com","sentry.io",
        "appsflyer.com","adjust.com","branch.io","kochava.com","singular.net",
        "unityads.unity3d.com","applovin.com","vungle.com","chartboost.com","inmobi.com",
        "mopub.com","adcolony.com","ironsrc.com","supersonicads.com","tapjoy.com",
        "startappservice.com","airpush.com","leadbolt.net","propellerads.com","popads.net",
        "popcash.net","adsterra.com","exoclick.com","juicyads.com","trafficjunky.net",
        "mgid.com","revcontent.com","content.ad","zergnet.com","adblade.com",
        "coinhive.com","coinimp.com","cryptoloot.pro","minero.cc","webminepool.com",
        "urlhaus.abuse.ch","phishing.army","malware-filter.gitlab.io"
    )
}
