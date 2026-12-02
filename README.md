# ghostknow myTV SUPER patches for Morphe

Unofficial patch bundle for the **myTV SUPER** (`com.tvb.mytvsuper`) Android app, built on the
[Morphe](https://morphe.software) patcher. Not affiliated with Morphe or with TVB.

## ❓ About

One patch: remove all client-side ads by reporting the account as a subscriber.

### How to use these patches

Add this repo URL to Morphe Manager:
`https://github.com/ghostknow/morphe-mytvsuper-patches`

<a href="https://morphe.software/add-source?github=ghostknow/morphe-mytvsuper-patches&name=myTV%20SUPER%20patches">
  <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48">
</a>

<!-- PATCHES_START EXPANDED -->
> **[v1.0.0](https://github.com/ghostknow/morphe-mytvsuper-patches/releases/tag/v1.0.0)**&nbsp;&nbsp;•&nbsp;&nbsp;`main`&nbsp;&nbsp;•&nbsp;&nbsp;1 patch total

<details open>
<summary>📦 myTV SUPER&nbsp;&nbsp;•&nbsp;&nbsp;1 patch</summary>
<br>

**Package name:** `com.tvb.mytvsuper`

**🎯 Supported versions:**

| 8.3.1 |
| :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙&nbsp;Options |
|----------|----------------|-----------|
| [Disable ads](#disable-ads) | Removes all client-side ads by reporting the account as a subscriber everywhere the app checks. | |

</details>
<!-- PATCHES_END -->

## 📝 Notes

- Target: `com.tvb.mytvsuper`, tested against **8.3.1** (versionCode 606, minSdk 24).
- The app gates every ad decision through `UserSubscriptionManager.isFreeAdUser()`,
  which returns `BossUserAccount.getAdFree()` from the Boss API.
  Forcing it to `true` skips all ad types: preroll, midroll, postroll, liveroll, L-shape, GIS, keyup.
- **Paid content (channels, VOD) requires a valid subscription token.** This patch removes ads only.

## 🛠 Files

```
patches/src/main/kotlin/app/ghostknow/patches/
  shared/Constants.kt                  Compatibility + app targets for com.tvb.mytvsuper
  mytvsuper/DisableAdsPatch.kt         forces isFreeAdUser() to return true
  mytvsuper/Fingerprints.kt            fingerprint for UserSubscriptionManager.isFreeAdUser
```

## 📄 License

GPLv3, with the additional conditions in [NOTICE](NOTICE).
