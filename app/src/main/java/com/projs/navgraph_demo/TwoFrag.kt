package com.projs.navgraph_demo

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.navigation.fragment.findNavController


class TwoFrag : Fragment() {


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_two, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val navbtn2_3 = view.findViewById<Button>(R.id.btn_next_frag2)
        navbtn2_3.setOnClickListener {
            findNavController().navigate(R.id.action_twoFrag_to_threeFrag)
        }
        val show_uname = view?.findViewById<TextView>(R.id.tv_showusername)

        val args= TwoFragArgs.fromBundle(requireArguments())
        show_uname?.text=args.username
    }


}