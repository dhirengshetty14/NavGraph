package com.projs.navgraph_demo

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.navigation.fragment.findNavController

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [OneFrag.newInstance] factory method to
 * create an instance of this fragment.
 */
class OneFrag : Fragment() {


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_one, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val navbtn1_2=view.findViewById<Button>(R.id.btn_next_frag1)
//        navbtn1_2.setOnClickListener {
//            findNavController().navigate(R.id.action_oneFrag_to_twoFrag)
//        }
        val etUname=view.findViewById<EditText>(R.id.et_username)

        val navbtn_d1=view.findViewById<Button>(R.id.btn_send)
        navbtn_d1.setOnClickListener {
            val uname = etUname.text.toString()
            val action = OneFragDirections.actionOneFragToTwoFrag(uname)
            findNavController().navigate(action)
        }


    }
}