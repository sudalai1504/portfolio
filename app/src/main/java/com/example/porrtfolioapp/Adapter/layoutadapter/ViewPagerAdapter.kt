package com.example.porrtfolioapp.Adapter.layoutadapter


import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.porrtfolioapp.FRAGMENT.FlutterFragment
import com.example.porrtfolioapp.FRAGMENT.KotlinFragment

class ViewPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 2

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> KotlinFragment()
            else -> FlutterFragment()
        }
    }
}
